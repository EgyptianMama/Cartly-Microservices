package com.project.PaymentService.service.impl;

import com.project.PaymentService.constants.PaymentConstants;
import com.project.PaymentService.exception.PaymentNotFoundException;
import com.project.PaymentService.model.dto.PaymentRequest;
import com.project.PaymentService.model.dto.PaymentResponse;
import com.project.PaymentService.model.entity.Payment;
import com.project.PaymentService.model.mapper.PaymentMapper;
import com.project.PaymentService.repository.PaymentRepository;
import com.project.PaymentService.service.PaymentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Log4j2
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;
    private final KafkaTemplate<String, String> kafkaTemplate;

    @Override
    @Transactional
    public PaymentResponse makePayment(PaymentRequest paymentRequest) {
        log.info("Creating payment for order: {}", paymentRequest.getOrderId());
        Payment payment = PaymentMapper.toEntity(paymentRequest);
        paymentRepository.save(payment);

        // Publish Kafka event for notification service
        String email = paymentRequest.getRecipientEmail() != null ? paymentRequest.getRecipientEmail() : "customer@ekart.com";
        String payload = String.format("{\"orderId\":%d,\"paymentId\":%d,\"amount\":%d,\"status\":\"%s\",\"email\":\"%s\"}",
                payment.getOrderId(), payment.getPaymentId(), payment.getPaymentAmount(),
                payment.getPaymentStatus(), email);

        if ("SUCCESS".equals(payment.getPaymentStatus())) {
            kafkaTemplate.send(PaymentConstants.KAFKA_TOPIC_PAYMENT_SUCCESS, payload);
            log.info("Published payment-success event");
        } else {
            kafkaTemplate.send(PaymentConstants.KAFKA_TOPIC_PAYMENT_FAILED, payload);
            log.info("Published payment-failed event");
        }

        return PaymentMapper.toResponse(payment);
    }

    @Override
    public PaymentResponse show(Long paymentId) {
        log.info("Fetching payment: {}", paymentId);
        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() -> new PaymentNotFoundException(paymentId));
        return PaymentMapper.toResponse(payment);
    }
}
