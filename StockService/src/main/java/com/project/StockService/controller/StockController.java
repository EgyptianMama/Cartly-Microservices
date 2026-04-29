package com.project.StockService.controller;

import com.project.StockService.model.dto.StockData;
import com.project.StockService.model.dto.StockRequest;
import com.project.StockService.model.dto.StockResponse;
import com.project.StockService.service.StockService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/stocks")
@RequiredArgsConstructor
public class StockController {

    private final StockService stockService;

    @PostMapping("/add")
    public ResponseEntity<StockResponse> add(@Valid @RequestBody StockRequest stockRequest) {
        return new ResponseEntity<>(stockService.addStock(stockRequest), HttpStatus.OK);
    }

    @PutMapping("/reduce")
    public ResponseEntity<StockResponse> reduce(
            @RequestParam("id") Long stockId,
            @RequestParam("quantity") Long stockQuantity) {
        return new ResponseEntity<>(stockService.reduceStock(stockId, stockQuantity), HttpStatus.OK);
    }

    @GetMapping("/show/{id}")
    public ResponseEntity<StockResponse> show(@PathVariable("id") Long stockId) {
        return new ResponseEntity<>(stockService.showStock(stockId), HttpStatus.OK);
    }

    @GetMapping("/showData")
    public ResponseEntity<List<StockData>> showData() {
        return new ResponseEntity<>(stockService.showData(), HttpStatus.OK);
    }
}
