package com.project.StockService.constants;

public final class StockConstants {

    private StockConstants() {
        // Prevent instantiation
    }

    // API Paths
    public static final String BASE_PATH = "/stocks";
    public static final String ADD_PATH = "/add";
    public static final String REDUCE_PATH = "/reduce";
    public static final String SHOW_PATH = "/show/{id}";
    public static final String SHOW_DATA_PATH = "/showData";

    // Messages
    public static final String STOCK_ADDED = "YOUR STOCK HAS BEEN ADDED.";
    public static final String STOCK_REDUCED = "YOUR STOCK HAS BEEN REDUCED IN QUANTITY.";
    public static final String STOCK_FOUND = "HERE'S YOUR REQUIRED STOCK.";
    public static final String STOCK_NOT_FOUND = "The Stock With Given ID Is Not Present: ";
    public static final String STOCK_INSUFFICIENT = "We Dont Have Enough Stock";

    // Cache
    public static final String CACHE_NAME = "stock";
}
