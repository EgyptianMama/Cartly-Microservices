package com.project.PaymentService.model.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.validation.constraints.NotNull;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PaymentRequest {
    @NotNull(message = "Order ID is required")
    private Long orderId;
    @NotNull(message = "Payment mode is required")
    private PaymentMode paymentMode;
    @NotNull(message = "Payment amount is required")
    private Long paymentAmount;
    private String recipientEmail;
}
