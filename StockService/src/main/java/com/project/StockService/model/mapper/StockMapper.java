package com.project.StockService.model.mapper;

import com.project.StockService.model.dto.StockData;
import com.project.StockService.model.dto.StockRequest;
import com.project.StockService.model.dto.StockResponse;
import com.project.StockService.model.entity.Stock;

public class StockMapper {

    private StockMapper() {
        // Utility class
    }

    public static Stock toEntity(StockRequest request) {
        return Stock.builder()
                .stockName(request.getStockName())
                .stockPrice(request.getStockPrice())
                .stockQuantity(request.getStockQuantity())
                .build();
    }

    public static StockResponse toResponse(Stock stock, String message) {
        return StockResponse.builder()
                .message(message)
                .stockId(stock.getStockId())
                .stockName(stock.getStockName())
                .stockPrice(stock.getStockPrice())
                .stockQuantity(stock.getStockQuantity())
                .stockTime(stock.getStockTime())
                .build();
    }

    public static StockData toStockData(Stock stock) {
        return StockData.builder()
                .stockId(stock.getStockId())
                .stockName(stock.getStockName())
                .build();
    }
}
