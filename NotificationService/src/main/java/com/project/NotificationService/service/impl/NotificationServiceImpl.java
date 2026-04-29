package com.project.NotificationService.service.impl;

import com.project.NotificationService.model.dto.NotificationResponse;
import com.project.NotificationService.model.entity.Notification;
import com.project.NotificationService.repository.NotificationRepository;
import com.project.NotificationService.service.NotificationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Log4j2
@RequiredArgsConstructor
public class NotificationServiceImpl implements NotificationService {

    private final JavaMailSender mailSender;
    private final NotificationRepository notificationRepository;

    @Override
    public void sendNotification(String to, String subject, String body, String eventType) {
        String status;
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(to);
            message.setSubject("[Ekart] " + subject);
            message.setText(body);
            message.setFrom("ekart.notifications@gmail.com");
            mailSender.send(message);
            status = "SENT";
            log.info("Email sent to {} for event {}", to, eventType);
        } catch (Exception e) {
            status = "FAILED";
            log.error("Failed to send email to {}: {}", to, e.getMessage());
        }

        Notification notification = Notification.builder()
                .recipientEmail(to)
                .subject(subject)
                .body(body)
                .status(status)
                .eventType(eventType)
                .build();
        notificationRepository.save(notification);
    }

    @Override
    public List<NotificationResponse> getAllNotifications() {
        return notificationRepository.findAllByOrderByCreatedAtDesc().stream()
                .map(this::toResponse).collect(Collectors.toList());
    }

    @Override
    public List<NotificationResponse> getNotificationsByEmail(String email) {
        return notificationRepository.findByRecipientEmailOrderByCreatedAtDesc(email).stream()
                .map(this::toResponse).collect(Collectors.toList());
    }

    private NotificationResponse toResponse(Notification n) {
        return NotificationResponse.builder()
                .id(n.getId()).recipientEmail(n.getRecipientEmail())
                .subject(n.getSubject()).status(n.getStatus())
                .eventType(n.getEventType()).createdAt(n.getCreatedAt()).build();
    }
}
