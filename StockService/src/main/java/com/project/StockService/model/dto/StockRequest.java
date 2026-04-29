package com.project.StockService.model.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class StockRequest {

    @NotBlank(message = "Stock name is required")
    private String stockName;

    @NotNull(message = "Stock price is required")
    @Min(value = 1, message = "Stock price must be at least 1")
    private Long stockPrice;

    @NotNull(message = "Stock quantity is required")
    @Min(value = 1, message = "Stock quantity must be at least 1")
    private Long stockQuantity;
}
