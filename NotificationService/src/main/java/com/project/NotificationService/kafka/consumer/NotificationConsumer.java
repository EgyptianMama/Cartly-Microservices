package com.project.NotificationService.kafka.consumer;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.project.NotificationService.constants.NotificationConstants;
import com.project.NotificationService.service.NotificationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@Log4j2
@RequiredArgsConstructor
public class NotificationConsumer {

    private final NotificationService notificationService;
    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper = new ObjectMapper();

    @KafkaListener(topics = NotificationConstants.TOPIC_ORDER_PLACED, groupId = NotificationConstants.GROUP_ID)
    public void handleOrderPlaced(String payload) {
        processEvent(payload, "ORDER_PLACED", "Order Placed Successfully!",
                "Your order #%s has been placed successfully. Total amount: ₹%s. Status: %s");
    }

    @KafkaListener(topics = NotificationConstants.TOPIC_ORDER_SHIPPED, groupId = NotificationConstants.GROUP_ID)
    public void handleOrderShipped(String payload) {
        processEvent(payload, "ORDER_SHIPPED", "Order Shipped!",
                "Your order #%s has been shipped. Amount: ₹%s. Status: %s");
    }

    @KafkaListener(topics = NotificationConstants.TOPIC_PAYMENT_SUCCESS, groupId = NotificationConstants.GROUP_ID)
    public void handlePaymentSuccess(String payload) {
        processEvent(payload, "PAYMENT_SUCCESS", "Payment Confirmed!",
                "Payment for order #%s has been confirmed. Amount: ₹%s. Status: %s");
    }

    @KafkaListener(topics = NotificationConstants.TOPIC_PAYMENT_FAILED, groupId = NotificationConstants.GROUP_ID)
    public void handlePaymentFailed(String payload) {
        processEvent(payload, "PAYMENT_FAILED", "Payment Failed!",
                "Payment for order #%s has failed. Amount: ₹%s. Status: %s. Please retry.");
    }

    private void processEvent(String payload, String eventType, String subject, String bodyTemplate) {
        try {
            JsonNode json = objectMapper.readTree(payload);
            String email = json.has("email") ? json.get("email").asText() : "customer@cartly.com";
            String orderId = json.has("orderId") ? json.get("orderId").asText() : "N/A";
            String amount = json.has("amount") ? json.get("amount").asText() :
                    (json.has("paymentId") ? json.get("paymentId").asText() : "N/A");
            String status = json.has("status") ? json.get("status").asText() : eventType;

            String body = String.format(bodyTemplate, orderId, amount, status);
            notificationService.sendNotification(email, subject, body, eventType);
        } catch (Exception e) {
            log.error("Failed to process {} event, sending to DLT: {}", eventType, e.getMessage());
            kafkaTemplate.send(NotificationConstants.TOPIC_DLT, payload);
        }
    }
}
