package com.project.StockService.model.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "STOCK_DETAILS")
@EntityListeners(AuditingEntityListener.class)
public class Stock {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "STOCK_ID")
    private Long stockId;

    @Column(name = "STOCK_NAME")
    private String stockName;

    @Column(name = "STOCK_PRICE")
    private Long stockPrice;

    @Column(name = "STOCK_QUANTITY")
    private Long stockQuantity;

    @CreatedDate
    @Column(name = "STOCK_TIME", updatable = false)
    private Instant stockTime;

    @LastModifiedDate
    @Column(name = "UPDATED_AT")
    private Instant updatedAt;
}
