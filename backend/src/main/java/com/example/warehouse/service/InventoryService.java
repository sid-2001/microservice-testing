package com.example.warehouse.service;

import com.example.warehouse.dto.InventoryItemRequest;
import com.example.warehouse.dto.InventoryItemResponse;
import com.example.warehouse.dto.WarehouseSummaryResponse;
import com.example.warehouse.exception.DuplicateSkuException;
import com.example.warehouse.exception.ResourceNotFoundException;
import com.example.warehouse.model.InventoryItem;
import com.example.warehouse.model.StockStatus;
import com.example.warehouse.repository.InventoryItemRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Comparator;
import java.util.List;

/**
 * Business service for warehouse inventory operations.
 *
 * The service layer protects business rules from being spread across controllers.
 */
@Service
public class InventoryService {

    private final InventoryItemRepository repository;

    /** Injects the repository used for persistence operations. */
    public InventoryService(InventoryItemRepository repository) {
        this.repository = repository;
    }

    /** Returns all items sorted by SKU for predictable frontend rendering. */
    @Transactional(readOnly = true)
    public List<InventoryItemResponse> findAll() {
        return repository.findAll().stream()
                .sorted(Comparator.comparing(InventoryItem::getSku, String.CASE_INSENSITIVE_ORDER))
                .map(InventoryItemResponse::fromEntity)
                .toList();
    }

    /** Returns one item by id or throws a clear API exception. */
    @Transactional(readOnly = true)
    public InventoryItemResponse findById(Long id) {
        return InventoryItemResponse.fromEntity(loadItem(id));
    }

    /** Creates a new inventory item after enforcing unique SKU rules. */
    @Transactional
    public InventoryItemResponse create(InventoryItemRequest request) {
        if (repository.existsBySkuIgnoreCase(request.sku())) {
            throw new DuplicateSkuException("SKU already exists: " + request.sku());
        }
        InventoryItem item = new InventoryItem(
                request.sku(),
                request.name(),
                request.category(),
                request.quantity(),
                request.reorderLevel(),
                request.location()
        );
        return InventoryItemResponse.fromEntity(repository.save(item));
    }

    /** Updates an existing item while preventing SKU collisions with other records. */
    @Transactional
    public InventoryItemResponse update(Long id, InventoryItemRequest request) {
        InventoryItem item = loadItem(id);
        repository.findBySkuIgnoreCase(request.sku())
                .filter(existing -> !existing.getId().equals(id))
                .ifPresent(existing -> {
                    throw new DuplicateSkuException("SKU already exists: " + request.sku());
                });

        item.setSku(request.sku());
        item.setName(request.name());
        item.setCategory(request.category());
        item.setQuantity(request.quantity());
        item.setReorderLevel(request.reorderLevel());
        item.setLocation(request.location());
        item.refreshStatus();
        return InventoryItemResponse.fromEntity(repository.save(item));
    }

    /** Deletes an item from the warehouse catalog. */
    @Transactional
    public void delete(Long id) {
        InventoryItem item = loadItem(id);
        repository.delete(item);
    }

    /** Builds a dashboard summary from persisted inventory data. */
    @Transactional(readOnly = true)
    public WarehouseSummaryResponse summarize() {
        return new WarehouseSummaryResponse(
                repository.count(),
                repository.findByStatus(StockStatus.IN_STOCK).size(),
                repository.findByStatus(StockStatus.LOW_STOCK).size(),
                repository.findByStatus(StockStatus.OUT_OF_STOCK).size(),
                repository.sumQuantity()
        );
    }

    /** Loads an entity or throws a reusable not-found exception. */
    private InventoryItem loadItem(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Inventory item not found: " + id));
    }
}
