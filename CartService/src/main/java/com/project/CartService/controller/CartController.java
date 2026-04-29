package com.project.CartService.controller;

import com.project.CartService.model.dto.CartItemRequest;
import com.project.CartService.model.dto.CartResponse;
import com.project.CartService.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/cart")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;

    @PostMapping("/add")
    public ResponseEntity<CartResponse> addItem(@Valid @RequestBody CartItemRequest request) {
        return new ResponseEntity<>(cartService.addItem(request), HttpStatus.OK);
    }

    @GetMapping("/{userId}")
    public ResponseEntity<CartResponse> getCart(@PathVariable String userId) {
        return new ResponseEntity<>(cartService.getCart(userId), HttpStatus.OK);
    }

    @PutMapping("/{userId}/item/{stockId}")
    public ResponseEntity<CartResponse> updateQuantity(@PathVariable String userId, @PathVariable Long stockId, @RequestParam Long quantity) {
        return new ResponseEntity<>(cartService.updateQuantity(userId, stockId, quantity), HttpStatus.OK);
    }

    @DeleteMapping("/{userId}/item/{stockId}")
    public ResponseEntity<Void> removeItem(@PathVariable String userId, @PathVariable Long stockId) {
        cartService.removeItem(userId, stockId);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{userId}")
    public ResponseEntity<Void> clearCart(@PathVariable String userId) {
        cartService.clearCart(userId);
        return ResponseEntity.noContent().build();
    }
}
