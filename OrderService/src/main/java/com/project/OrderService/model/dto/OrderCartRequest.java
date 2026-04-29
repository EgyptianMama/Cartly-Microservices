package com.project.OrderService.model.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data @AllArgsConstructor @NoArgsConstructor @Builder
public class OrderCartRequest {
    @NotNull(message = "Stock ID is required")
    private Long stockId;
    @NotNull(message = "Order quantity is required")
    @Min(value = 1, message = "Quantity must be at least 1")
    private Long orderQuantity;
}
