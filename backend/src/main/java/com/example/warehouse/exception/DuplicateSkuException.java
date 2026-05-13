package com.example.warehouse.exception;

/**
 * Exception thrown when a client tries to create or update an item with a duplicate SKU.
 */
public class DuplicateSkuException extends RuntimeException {
    public DuplicateSkuException(String message) {
        super(message);
    }
}
