package com.example.warehouse.repository;

import com.example.warehouse.model.InventoryItem;
import com.example.warehouse.model.StockStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

/**
 * Database access layer for inventory items.
 *
 * Spring Data JPA implements this interface automatically at runtime.
 */
public interface InventoryItemRepository extends JpaRepository<InventoryItem, Long> {

    /** Finds an inventory item by its unique SKU. */
    Optional<InventoryItem> findBySkuIgnoreCase(String sku);

    /** Checks uniqueness before creating or updating an item. */
    boolean existsBySkuIgnoreCase(String sku);

    /** Finds all items that currently have the requested stock status. */
    List<InventoryItem> findByStatus(StockStatus status);

    /** Calculates the total unit count across all inventory items. */
    @Query("select coalesce(sum(item.quantity), 0) from InventoryItem item")
    long sumQuantity();
}
