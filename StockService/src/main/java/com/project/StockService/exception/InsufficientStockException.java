package com.project.StockService.exception;

public class InsufficientStockException extends RuntimeException {

    public InsufficientStockException(String message) {
        super(message);
    }

    public InsufficientStockException(Long stockId) {
        super("Insufficient stock quantity for stock ID: " + stockId);
    }
}
