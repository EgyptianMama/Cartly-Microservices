package com.project.CartService.model.dto;

import jakarta.validation.constraints.Min; import jakarta.validation.constraints.NotNull; import jakarta.validation.constraints.NotBlank;
import lombok.*; import java.io.Serializable;

@Data @AllArgsConstructor @NoArgsConstructor @Builder
public class CartItemRequest implements Serializable {
    @NotBlank(message = "User ID is required") private String userId;
    @NotNull(message = "Stock ID is required") private Long stockId;
    @NotNull(message = "Quantity is required") @Min(value = 1, message = "Quantity must be at least 1") private Long quantity;
}
