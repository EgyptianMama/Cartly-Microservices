package com.project.CartService.service.impl;

import com.project.CartService.external.client.StockServiceClient;
import com.project.CartService.model.dto.*;
import com.project.CartService.model.entity.CartItem;
import com.project.CartService.repository.CartRepository;
import com.project.CartService.service.CartService;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Log4j2
@RequiredArgsConstructor
public class CartServiceImpl implements CartService {

    private final CartRepository cartRepository;
    private final StockServiceClient stockServiceClient;

    @Override
    @Transactional
    @CacheEvict(value = "cart", key = "#request.userId")
    public CartResponse addItem(CartItemRequest request) {
        log.info("Adding item to cart for user: {}", request.getUserId());
        Map<String, Object> stock = stockServiceClient.getStock(request.getStockId());
        String stockName = (String) stock.get("stockName");
        Long stockPrice = ((Number) stock.get("stockPrice")).longValue();
        Long stockQuantity = ((Number) stock.get("stockQuantity")).longValue();

        if (request.getQuantity() > stockQuantity) {
            throw new RuntimeException("Insufficient stock. Available: " + stockQuantity);
        }

        Optional<CartItem> existing = cartRepository.findByUserIdAndStockId(request.getUserId(), request.getStockId());
        if (existing.isPresent()) {
            CartItem item = existing.get();
            item.setQuantity(item.getQuantity() + request.getQuantity());
            cartRepository.save(item);
        } else {
            CartItem item = CartItem.builder()
                    .userId(request.getUserId())
                    .stockId(request.getStockId())
                    .stockName(stockName)
                    .price(stockPrice)
                    .quantity(request.getQuantity())
                    .build();
            cartRepository.save(item);
        }
        return getCartInternal(request.getUserId());
    }

    @Override
    @Cacheable(value = "cart", key = "#userId")
    public CartResponse getCart(String userId) {
        log.info("Fetching cart for user: {}", userId);
        return getCartInternal(userId);
    }

    @Override
    @Transactional
    @CacheEvict(value = "cart", key = "#userId")
    public CartResponse updateQuantity(String userId, Long stockId, Long quantity) {
        CartItem item = cartRepository.findByUserIdAndStockId(userId, stockId)
                .orElseThrow(() -> new RuntimeException("Item not found in cart"));
        item.setQuantity(quantity);
        cartRepository.save(item);
        return getCartInternal(userId);
    }

    @Override
    @Transactional
    @CacheEvict(value = "cart", key = "#userId")
    public void removeItem(String userId, Long stockId) {
        cartRepository.deleteByUserIdAndStockId(userId, stockId);
    }

    @Override
    @Transactional
    @CacheEvict(value = "cart", key = "#userId")
    public void clearCart(String userId) {
        cartRepository.deleteByUserId(userId);
    }

    private CartResponse getCartInternal(String userId) {
        List<CartItem> items = cartRepository.findByUserId(userId);
        List<CartItemResponse> itemResponses = items.stream().map(item ->
                CartItemResponse.builder()
                        .id(item.getId()).userId(item.getUserId()).stockId(item.getStockId())
                        .stockName(item.getStockName()).price(item.getPrice()).quantity(item.getQuantity())
                        .totalPrice(item.getPrice() * item.getQuantity()).createdAt(item.getCreatedAt())
                        .build()
        ).collect(Collectors.toList());
        Long totalAmount = itemResponses.stream().mapToLong(CartItemResponse::getTotalPrice).sum();

        return CartResponse.builder()
                .userId(userId).items(itemResponses).totalAmount(totalAmount).totalItems(itemResponses.size())
                .build();
    }
}
