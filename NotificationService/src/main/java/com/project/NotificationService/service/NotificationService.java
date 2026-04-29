package com.project.NotificationService.service;

import com.project.NotificationService.model.dto.NotificationResponse;
import java.util.List;

public interface NotificationService {
    void sendNotification(String to, String subject, String body, String eventType);
    List<NotificationResponse> getAllNotifications();
    List<NotificationResponse> getNotificationsByEmail(String email);
}
