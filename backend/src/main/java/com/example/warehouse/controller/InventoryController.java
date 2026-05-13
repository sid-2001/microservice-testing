package com.example.warehouse.controller;

import com.example.warehouse.dto.InventoryItemRequest;
import com.example.warehouse.dto.InventoryItemResponse;
import com.example.warehouse.dto.WarehouseSummaryResponse;
import com.example.warehouse.service.InventoryService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * REST controller exposing warehouse inventory operations to frontend clients.
 */
@RestController
@RequestMapping("/api/inventory")
public class InventoryController {

    private final InventoryService service;

    /** Injects the business service used by every endpoint. */
    public InventoryController(InventoryService service) {
        this.service = service;
    }

    /** Lists every inventory item. */
    @GetMapping
    public List<InventoryItemResponse> listItems() {
        return service.findAll();
    }

    /** Returns one inventory item by database id. */
    @GetMapping("/{id}")
    public InventoryItemResponse getItem(@PathVariable Long id) {
        return service.findById(id);
    }

    /** Creates a new inventory item from validated request data. */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public InventoryItemResponse createItem(@Valid @RequestBody InventoryItemRequest request) {
        return service.create(request);
    }

    /** Updates an existing inventory item from validated request data. */
    @PutMapping("/{id}")
    public InventoryItemResponse updateItem(@PathVariable Long id, @Valid @RequestBody InventoryItemRequest request) {
        return service.update(id, request);
    }

    /** Deletes an inventory item and returns HTTP 204 when successful. */
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteItem(@PathVariable Long id) {
        service.delete(id);
    }

    /** Returns dashboard counts used by the React overview cards. */
    @GetMapping("/summary")
    public WarehouseSummaryResponse summary() {
        return service.summarize();
    }
}
