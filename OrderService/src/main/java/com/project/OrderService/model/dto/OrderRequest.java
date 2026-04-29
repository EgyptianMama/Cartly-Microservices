package com.project.OrderService.model.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data @AllArgsConstructor @NoArgsConstructor @Builder
public class OrderRequest {
    @NotNull(message = "Order ID is required") private Long orderId;
    @NotNull(message = "Payment mode is required") private String paymentMode;
    private String recipientEmail;
}
