package com.example.warehouse.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Request payload used when creating or updating an inventory item.
 *
 * Validation annotations protect the service layer from invalid client input.
 */
public record InventoryItemRequest(
        /** Unique stock keeping unit for the warehouse item. */
        @NotBlank(message = "SKU is required")
        @Size(max = 64, message = "SKU must be at most 64 characters")
        String sku,

        /** Human-readable product name. */
        @NotBlank(message = "Name is required")
        @Size(max = 150, message = "Name must be at most 150 characters")
        String name,

        /** Product group used to organize inventory. */
        @NotBlank(message = "Category is required")
        @Size(max = 100, message = "Category must be at most 100 characters")
        String category,

        /** Available units in stock; negative inventory is not allowed. */
        @Min(value = 0, message = "Quantity cannot be negative")
        int quantity,

        /** Threshold used to mark the item as low stock. */
        @Min(value = 0, message = "Reorder level cannot be negative")
        int reorderLevel,

        /** Physical storage location in the warehouse. */
        @NotBlank(message = "Location is required")
        @Size(max = 80, message = "Location must be at most 80 characters")
        String location
) {
}
