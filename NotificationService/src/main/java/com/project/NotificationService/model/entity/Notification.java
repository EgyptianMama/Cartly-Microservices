package com.project.NotificationService.model.entity;

import lombok.*; import jakarta.persistence.*; import org.springframework.data.annotation.CreatedDate; import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import java.time.Instant;

@Entity @Data @AllArgsConstructor @NoArgsConstructor @Builder @Table(name = "NOTIFICATIONS") @EntityListeners(AuditingEntityListener.class)
public class Notification {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(name = "RECIPIENT_EMAIL") private String recipientEmail;
    @Column(name = "SUBJECT") private String subject;
    @Column(name = "BODY", columnDefinition = "TEXT") private String body;
    @Column(name = "STATUS") private String status;
    @Column(name = "EVENT_TYPE") private String eventType;
    @CreatedDate @Column(name = "CREATED_AT", updatable = false) private Instant createdAt;
}
