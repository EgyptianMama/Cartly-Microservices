package com.project.OrderService.service.impl;

import com.project.OrderService.constants.OrderConstants;
import com.project.OrderService.exception.OrderNotFoundException;
import com.project.OrderService.external.client.PaymentServiceClient;
import com.project.OrderService.external.client.StockServiceClient;
import com.project.OrderService.model.dto.*;
import com.project.OrderService.model.entity.Order;
import com.project.OrderService.repository.OrderRepository;
import com.project.OrderService.service.OrderService;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.*;
import java.util.stream.Collectors;

@Service
@Log4j2
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final StockServiceClient stockServiceClient;
    private final PaymentServiceClient paymentServiceClient;
    private final KafkaTemplate<String, String> kafkaTemplate;

    @Override
    @Transactional
    public CartResponse addCart(OrderCartRequest orderCartRequest) {
        Map<String, Object> stock = stockServiceClient.show(orderCartRequest.getStockId());
        Long stockQuantity = ((Number) stock.get("stockQuantity")).longValue();
        Long stockPrice = ((Number) stock.get("stockPrice")).longValue();
        String stockName = (String) stock.get("stockName");

        if (orderCartRequest.getOrderQuantity() >= stockQuantity) {
            throw new RuntimeException("Insufficient stocks. Available: " + stockQuantity);
        }

        Order order = Order.builder()
                .stockId(orderCartRequest.getStockId())
                .orderQuantity(orderCartRequest.getOrderQuantity())
                .orderAmount(orderCartRequest.getOrderQuantity() * stockPrice)
                .orderStatus("CREATED")
                .build();
        orderRepository.save(order);

        return CartResponse.builder()
                .message("YOUR CART HAS BEEN UPDATED!")
                .orderId(order.getOrderId())
                .stockName(stockName)
                .orderTime(Instant.now())
                .orderStatus(order.getOrderStatus())
                .build();
    }

    @Override
    @Transactional
    public OrderResponse placeOrder(OrderRequest orderRequest) {
        Order order = orderRepository.findById(orderRequest.getOrderId())
                .orElseThrow(() -> new OrderNotFoundException(orderRequest.getOrderId()));

        log.info("Reducing stock for order: {}", order.getOrderId());
        stockServiceClient.reduce(order.getStockId(), order.getOrderQuantity());

        Map<String, Object> paymentReq = new HashMap<>();
        paymentReq.put("orderId", order.getOrderId());
        paymentReq.put("paymentMode", orderRequest.getPaymentMode());
        paymentReq.put("paymentAmount", order.getOrderAmount());
        paymentReq.put("recipientEmail", orderRequest.getRecipientEmail());

        try {
            paymentServiceClient.make(paymentReq);
            order.setOrderStatus("COMPLETE");
        } catch (Exception e) {
            order.setOrderStatus("FAIL");
            throw new RuntimeException("Payment was unsuccessful: " + e.getMessage());
        }
        orderRepository.save(order);

        // Publish order-placed event
        String email = orderRequest.getRecipientEmail() != null ? orderRequest.getRecipientEmail() : "customer@ekart.com";
        String payload = String.format("{\"orderId\":%d,\"amount\":%d,\"status\":\"%s\",\"email\":\"%s\"}",
                order.getOrderId(), order.getOrderAmount(), order.getOrderStatus(), email);
        kafkaTemplate.send(OrderConstants.KAFKA_TOPIC_ORDER_PLACED, payload);

        return OrderResponse.builder()
                .message("YOUR ORDER HAS BEEN PLACED!")
                .orderId(order.getOrderId())
                .orderTime(Instant.now())
                .orderAmount(order.getOrderAmount())
                .orderStatus(order.getOrderStatus())
                .build();
    }

    @Override
    public ResponseOrderDetails showOrder(Long orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new OrderNotFoundException(orderId));
        Map<String, Object> stock = stockServiceClient.show(order.getStockId());

        StockDetails stockDetails = StockDetails.builder()
                .stockMessage("Stock Information:")
                .stockId(((Number) stock.get("stockId")).longValue())
                .stockName((String) stock.get("stockName"))
                .stockPrice(((Number) stock.get("stockPrice")).longValue())
                .stockQuantity(((Number) stock.get("stockQuantity")).longValue())
                .build();
        OrderDetails orderDetails = OrderDetails.builder()
                .orderMessage("Order Information:")
                .orderId(order.getOrderId())
                .orderTime(order.getOrderTime())
                .orderStatus(order.getOrderStatus())
                .build();

        return ResponseOrderDetails.builder()
                .message("DETAILED ORDER INFORMATION:")
                .orderDetails(orderDetails)
                .stockDetails(stockDetails)
                .build();
    }

    @Override
    public List<OrderData> showData() {
        List<OrderData> list = orderRepository.findAll().stream().map(order -> {
            String stockName = "Unknown";
            try {
                Map<String, Object> stock = stockServiceClient.show(order.getStockId());
                stockName = (String) stock.get("stockName");
            } catch (Exception ignored) {}
            return new OrderData(order.getOrderId(), stockName, order.getOrderQuantity(), order.getOrderAmount(), order.getOrderStatus());
        }).collect(Collectors.toList());
        Collections.reverse(list);
        return list;
    }
}
