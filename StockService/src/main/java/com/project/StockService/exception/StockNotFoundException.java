package com.project.StockService.exception;

public class StockNotFoundException extends RuntimeException {

    public StockNotFoundException(String message) {
        super(message);
    }

    public StockNotFoundException(Long stockId) {
        super("The Stock With Given ID Is Not Present: " + stockId);
    }
}
