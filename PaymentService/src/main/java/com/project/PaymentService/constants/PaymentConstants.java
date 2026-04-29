package com.project.PaymentService.constants;

public final class PaymentConstants {

    private PaymentConstants() {}

    public static final String BASE_PATH = "/payments";
    public static final String KAFKA_TOPIC_PAYMENT_SUCCESS = "payment-success";
    public static final String KAFKA_TOPIC_PAYMENT_FAILED = "payment-failed";
}
