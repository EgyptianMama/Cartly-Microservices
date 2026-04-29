package com.project.CartService.model.dto;

import lombok.*; import java.io.Serializable; import java.util.List;

@Data @AllArgsConstructor @NoArgsConstructor @Builder
public class CartResponse implements Serializable { private String userId; private List<CartItemResponse> items; private Long totalAmount; private int totalItems; }
