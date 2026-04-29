package com.project.OrderService.model.dto;

import lombok.AllArgsConstructor; import lombok.Builder; import lombok.Data; import lombok.NoArgsConstructor;

@Data @AllArgsConstructor @NoArgsConstructor @Builder
public class OrderData { private Long orderId; private String stockName; private Long orderQuantity; private Long orderAmount; private String orderStatus; }
