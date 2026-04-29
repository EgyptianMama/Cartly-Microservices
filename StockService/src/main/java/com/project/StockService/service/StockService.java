package com.project.StockService.service;

import com.project.StockService.model.dto.StockData;
import com.project.StockService.model.dto.StockRequest;
import com.project.StockService.model.dto.StockResponse;

import java.util.List;

public interface StockService {

    StockResponse addStock(StockRequest stockRequest);

    StockResponse reduceStock(Long stockId, Long stockQuantity);

    StockResponse showStock(Long stockId);

    List<StockData> showData();
}
