package com.example.warehouse.dto;

/**
 * Dashboard summary that helps the frontend quickly show inventory health.
 */
public record WarehouseSummaryResponse(
        long totalItems,
        long inStockItems,
        long lowStockItems,
        long outOfStockItems,
        long totalUnits
) {
}
