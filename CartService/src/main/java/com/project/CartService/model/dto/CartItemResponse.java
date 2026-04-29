package com.project.CartService.model.dto;

import lombok.*; import java.io.Serializable; import java.time.Instant;

@Data @AllArgsConstructor @NoArgsConstructor @Builder
public class CartItemResponse implements Serializable { private Long id; private String userId; private Long stockId; private String stockName; private Long price; private Long quantity; private Long totalPrice; private Instant createdAt; }
