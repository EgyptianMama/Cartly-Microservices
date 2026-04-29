package com.project.OrderService.external.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Map;

@FeignClient(name = "STOCK-SERVICE")
public interface StockServiceClient {

    @PutMapping("/stocks/reduce")
    ResponseEntity<Map<String, Object>> reduce(@RequestParam("id") Long stockId, @RequestParam("quantity") Long quantity);

    @GetMapping("/stocks/show/{id}")
    Map<String, Object> show(@PathVariable("id") Long stockId);
}
