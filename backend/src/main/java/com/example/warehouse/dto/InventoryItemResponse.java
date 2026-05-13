package com.example.warehouse.dto;

import com.example.warehouse.model.InventoryItem;
import com.example.warehouse.model.StockStatus;

import java.time.Instant;

/**
 * Response payload returned to frontend clients for inventory items.
 */
public record InventoryItemResponse(
        Long id,
        String sku,
        String name,
        String category,
        int quantity,
        int reorderLevel,
        String location,
        StockStatus status,
        Instant createdAt,
        Instant updatedAt
) {
    /** Converts a database entity into an API-safe response DTO. */
    public static InventoryItemResponse fromEntity(InventoryItem item) {
        return new InventoryItemResponse(
                item.getId(),
                item.getSku(),
                item.getName(),
                item.getCategory(),
                item.getQuantity(),
                item.getReorderLevel(),
                item.getLocation(),
                item.getStatus(),
                item.getCreatedAt(),
                item.getUpdatedAt()
        );
    }
}
