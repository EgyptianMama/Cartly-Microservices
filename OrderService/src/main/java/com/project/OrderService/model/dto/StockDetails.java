package com.project.OrderService.model.dto;

import lombok.AllArgsConstructor; import lombok.Builder; import lombok.Data; import lombok.NoArgsConstructor;
import java.time.Instant;

@Data @AllArgsConstructor @NoArgsConstructor @Builder
public class StockDetails { private String stockMessage; private Long stockId; private String stockName; private Long stockPrice; private Long stockQuantity; private Instant stockTime; }
