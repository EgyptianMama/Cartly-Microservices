package com.project.UserService.model.entity;

import lombok.*; import jakarta.persistence.*; import org.springframework.data.annotation.CreatedDate; import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import java.time.Instant;

@Entity @Data @AllArgsConstructor @NoArgsConstructor @Builder @Table(name = "USERS") @EntityListeners(AuditingEntityListener.class)
public class User {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) @Column(name = "USER_ID") private Long userId;
    @Column(name = "USER_NAME") private String userName;
    @Column(name = "USER_EMAIL") private String userEmail;
    @CreatedDate @Column(name = "CREATED_AT", updatable = false) private Instant createdAt;
}
