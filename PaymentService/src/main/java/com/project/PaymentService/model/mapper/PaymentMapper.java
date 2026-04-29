package com.project.PaymentService.model.mapper;

import com.project.PaymentService.model.dto.PaymentRequest;
import com.project.PaymentService.model.dto.PaymentResponse;
import com.project.PaymentService.model.entity.Payment;

import java.util.UUID;

public class PaymentMapper {

    private PaymentMapper() {}

    public static Payment toEntity(PaymentRequest request) {
        return Payment.builder()
                .orderId(request.getOrderId())
                .paymentReferenceCode(UUID.randomUUID().toString())
                .paymentAmount(request.getPaymentAmount())
                .paymentMode(request.getPaymentMode().toString())
                .paymentStatus("SUCCESS")
                .build();
    }

    public static PaymentResponse toResponse(Payment payment) {
        return PaymentResponse.builder()
                .paymentId(payment.getPaymentId())
                .orderId(payment.getOrderId())
                .paymentReferenceCode(payment.getPaymentReferenceCode())
                .paymentAmount(payment.getPaymentAmount())
                .paymentMode(payment.getPaymentMode())
                .paymentTime(payment.getPaymentTime())
                .paymentStatus(payment.getPaymentStatus())
                .build();
    }
}
