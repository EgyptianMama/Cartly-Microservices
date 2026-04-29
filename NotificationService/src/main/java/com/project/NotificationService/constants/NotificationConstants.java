package com.project.NotificationService.constants;

public final class NotificationConstants {
    private NotificationConstants() {}
    public static final String TOPIC_ORDER_PLACED = "order-placed";
    public static final String TOPIC_ORDER_SHIPPED = "order-shipped";
    public static final String TOPIC_PAYMENT_SUCCESS = "payment-success";
    public static final String TOPIC_PAYMENT_FAILED = "payment-failed";
    public static final String TOPIC_DLT = "notification-dlt";
    public static final String GROUP_ID = "notification-group";
}
