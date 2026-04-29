package com.project.CartService.repository;

import com.project.CartService.model.entity.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface CartRepository extends JpaRepository<CartItem, Long> {
    List<CartItem> findByUserId(String userId);
    Optional<CartItem> findByUserIdAndStockId(String userId, Long stockId);
    void deleteByUserIdAndStockId(String userId, Long stockId);
    void deleteByUserId(String userId);
}
