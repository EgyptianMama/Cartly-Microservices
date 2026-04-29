package com.project.UserService.model.entity;

import lombok.*; import jakarta.persistence.*; import org.springframework.data.annotation.CreatedDate; import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import java.time.Instant;

@Entity @Data @AllArgsConstructor @NoArgsConstructor @Builder @Table(name = "SESSIONS") @EntityListeners(AuditingEntityListener.class)
public class Session {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) @Column(name = "USERS_ID") private Long usersId;
    @Column(name = "USER_NAME") private String userName;
    @Column(name = "USER_EMAIL") private String userEmail;
    @CreatedDate @Column(name = "START_TIME", updatable = false) private Instant startTime;
}
