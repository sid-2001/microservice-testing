package com.example.warehouse.model;

/**
 * Represents the inventory health of an item based on its quantity.
 */
public enum StockStatus {
    /** Item is unavailable and must be reordered before it can be shipped. */
    OUT_OF_STOCK,

    /** Item is available but below the configured reorder level. */
    LOW_STOCK,

    /** Item quantity is healthy and does not require immediate action. */
    IN_STOCK
}
