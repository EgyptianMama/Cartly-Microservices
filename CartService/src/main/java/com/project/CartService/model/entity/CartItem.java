package com.project.CartService.model.entity;

import lombok.*; import jakarta.persistence.*; import org.springframework.data.annotation.CreatedDate; import org.springframework.data.annotation.LastModifiedDate; import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import java.io.Serializable; import java.time.Instant;

@Entity @Data @AllArgsConstructor @NoArgsConstructor @Builder @Table(name = "CART_ITEMS") @EntityListeners(AuditingEntityListener.class)
public class CartItem implements Serializable {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(name = "USER_ID") private String userId;
    @Column(name = "STOCK_ID") private Long stockId;
    @Column(name = "STOCK_NAME") private String stockName;
    @Column(name = "PRICE") private Long price;
    @Column(name = "QUANTITY") private Long quantity;
    @CreatedDate @Column(name = "CREATED_AT", updatable = false) private Instant createdAt;
    @LastModifiedDate @Column(name = "UPDATED_AT") private Instant updatedAt;
}
