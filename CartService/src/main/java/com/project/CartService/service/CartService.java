package com.project.CartService.service;

import com.project.CartService.model.dto.CartItemRequest;
import com.project.CartService.model.dto.CartResponse;

public interface CartService {
    CartResponse addItem(CartItemRequest request);
    CartResponse getCart(String userId);
    CartResponse updateQuantity(String userId, Long stockId, Long quantity);
    void removeItem(String userId, Long stockId);
    void clearCart(String userId);
}
