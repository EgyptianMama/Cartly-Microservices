package com.project.NotificationService.model.dto;

import lombok.*; import java.time.Instant;

@Data @AllArgsConstructor @NoArgsConstructor @Builder
public class NotificationResponse { private Long id; private String recipientEmail; private String subject; private String status; private String eventType; private Instant createdAt; }
