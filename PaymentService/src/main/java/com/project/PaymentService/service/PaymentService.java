package com.project.PaymentService.service;

import com.project.PaymentService.model.dto.PaymentRequest;
import com.project.PaymentService.model.dto.PaymentResponse;

public interface PaymentService {
    PaymentResponse makePayment(PaymentRequest paymentRequest);
    PaymentResponse show(Long paymentId);
}
