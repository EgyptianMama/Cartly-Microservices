package com.project.StockService.service.impl;

import com.project.StockService.constants.StockConstants;
import com.project.StockService.exception.InsufficientStockException;
import com.project.StockService.exception.StockNotFoundException;
import com.project.StockService.model.dto.StockData;
import com.project.StockService.model.dto.StockRequest;
import com.project.StockService.model.dto.StockResponse;
import com.project.StockService.model.entity.Stock;
import com.project.StockService.model.mapper.StockMapper;
import com.project.StockService.repository.StockRepository;
import com.project.StockService.service.StockService;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Log4j2
@RequiredArgsConstructor
public class StockServiceImpl implements StockService {

    private final StockRepository stockRepository;

    @Override
    @Transactional
    @CacheEvict(value = "stock", allEntries = true)
    public StockResponse addStock(StockRequest stockRequest) {
        log.info("Creating stock: {}", stockRequest.getStockName());
        Stock stock = StockMapper.toEntity(stockRequest);
        stockRepository.save(stock);
        return StockMapper.toResponse(stock, StockConstants.STOCK_ADDED);
    }

    @Override
    @Transactional
    @CacheEvict(value = "stock", key = "#stockId")
    public StockResponse reduceStock(Long stockId, Long stockQuantity) {
        log.info("Reducing stock for ID: {}", stockId);
        Stock stock = stockRepository.findById(stockId)
                .orElseThrow(() -> new StockNotFoundException(stockId));

        if (stockQuantity >= stock.getStockQuantity()) {
            throw new InsufficientStockException(stockId);
        }

        stock.setStockQuantity(stock.getStockQuantity() - stockQuantity);
        stockRepository.save(stock);
        return StockMapper.toResponse(stock, StockConstants.STOCK_REDUCED);
    }

    @Override
    @Cacheable(value = "stock", key = "#stockId")
    public StockResponse showStock(Long stockId) {
        log.info("Fetching stock for ID: {}", stockId);
        Stock stock = stockRepository.findById(stockId)
                .orElseThrow(() -> new StockNotFoundException(stockId));
        return StockMapper.toResponse(stock, StockConstants.STOCK_FOUND);
    }

    @Override
    public List<StockData> showData() {
        return stockRepository.findAll().stream()
                .map(StockMapper::toStockData)
                .collect(Collectors.toList());
    }
}
