package com.project.PaymentService.model.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "PAYMENT_DETAILS")
@EntityListeners(AuditingEntityListener.class)
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "PAYMENT_ID")
    private Long paymentId;

    @Column(name = "ORDER_ID")
    private Long orderId;

    @Column(name = "PAYMENT_REFERENCE_CODE")
    private String paymentReferenceCode;

    @Column(name = "PAYMENT_AMOUNT")
    private Long paymentAmount;

    @Column(name = "PAYMENT_MODE")
    private String paymentMode;

    @CreatedDate
    @Column(name = "PAYMENT_TIME", updatable = false)
    private Instant paymentTime;

    @Column(name = "PAYMENT_STATUS")
    private String paymentStatus;
}
