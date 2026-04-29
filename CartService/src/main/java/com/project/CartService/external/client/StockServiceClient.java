package com.project.CartService.external.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import java.util.Map;

@FeignClient(name = "STOCK-SERVICE")
public interface StockServiceClient {
    @GetMapping("/stocks/show/{id}")
    Map<String, Object> getStock(@PathVariable("id") Long stockId);
}
