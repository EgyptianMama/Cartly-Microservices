package com.project.OrderService.model.entity;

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
@Table(name = "ORDER_DETAILS")
@EntityListeners(AuditingEntityListener.class)
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ORDER_ID")
    private Long orderId;

    @Column(name = "STOCK_ID")
    private Long stockId;

    @Column(name = "ORDER_QUANTITY")
    private Long orderQuantity;

    @Column(name = "ORDER_AMOUNT")
    private Long orderAmount;

    @CreatedDate
    @Column(name = "ORDER_TIME", updatable = false)
    private Instant orderTime;

    @Column(name = "ORDER_STATUS")
    private String orderStatus;
}
