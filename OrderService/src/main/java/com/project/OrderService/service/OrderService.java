package com.project.OrderService.service;

import com.project.OrderService.model.dto.*;
import java.util.List;

public interface OrderService {
    CartResponse addCart(OrderCartRequest orderCartRequest);
    OrderResponse placeOrder(OrderRequest orderRequest);
    ResponseOrderDetails showOrder(Long orderId);
    List<OrderData> showData();
}
