package com.example.warehouse.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;

import java.time.Instant;

/**
 * JPA entity that stores an item tracked by the warehouse inventory system.
 *
 * Keeping inventory data in a dedicated entity makes it easy to validate,
 * query, and expose the data through a REST API.
 */
@Entity
@Table(name = "inventory_items")
public class InventoryItem {

    /** Database-generated primary key for the item. */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Human-readable stock keeping unit that must be unique in the warehouse. */
    @Column(nullable = false, unique = true, length = 64)
    private String sku;

    /** Short product name displayed in dashboards and picking screens. */
    @Column(nullable = false, length = 150)
    private String name;

    /** Optional product category used for filtering and reporting. */
    @Column(nullable = false, length = 100)
    private String category;

    /** Current available quantity in the warehouse. */
    @Column(nullable = false)
    private int quantity;

    /** Quantity threshold below which the item should be reordered. */
    @Column(nullable = false)
    private int reorderLevel;

    /** Physical warehouse location, such as aisle/bin/rack. */
    @Column(nullable = false, length = 80)
    private String location;

    /** Calculated stock status stored for fast dashboard reads. */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private StockStatus status;

    /** Timestamp automatically set when the item is first created. */
    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    /** Timestamp automatically refreshed when the item is updated. */
    @Column(nullable = false)
    private Instant updatedAt;

    /** Required by JPA for entity construction. */
    protected InventoryItem() {
    }

    /**
     * Creates a new inventory item with the required business fields.
     */
    public InventoryItem(String sku, String name, String category, int quantity, int reorderLevel, String location) {
        this.sku = sku;
        this.name = name;
        this.category = category;
        this.quantity = quantity;
        this.reorderLevel = reorderLevel;
        this.location = location;
        refreshStatus();
    }

    /** Automatically initializes timestamps and status before first database insert. */
    @PrePersist
    void onCreate() {
        Instant now = Instant.now();
        createdAt = now;
        updatedAt = now;
        refreshStatus();
    }

    /** Automatically refreshes timestamp and status before every database update. */
    @PreUpdate
    void onUpdate() {
        updatedAt = Instant.now();
        refreshStatus();
    }

    /** Derives stock status from quantity and reorder level. */
    public void refreshStatus() {
        if (quantity <= 0) {
            status = StockStatus.OUT_OF_STOCK;
        } else if (quantity <= reorderLevel) {
            status = StockStatus.LOW_STOCK;
        } else {
            status = StockStatus.IN_STOCK;
        }
    }

    public Long getId() { return id; }

    public String getSku() { return sku; }

    public void setSku(String sku) { this.sku = sku; }

    public String getName() { return name; }

    public void setName(String name) { this.name = name; }

    public String getCategory() { return category; }

    public void setCategory(String category) { this.category = category; }

    public int getQuantity() { return quantity; }

    public void setQuantity(int quantity) { this.quantity = quantity; }

    public int getReorderLevel() { return reorderLevel; }

    public void setReorderLevel(int reorderLevel) { this.reorderLevel = reorderLevel; }

    public String getLocation() { return location; }

    public void setLocation(String location) { this.location = location; }

    public StockStatus getStatus() { return status; }

    public Instant getCreatedAt() { return createdAt; }

    public Instant getUpdatedAt() { return updatedAt; }
}
