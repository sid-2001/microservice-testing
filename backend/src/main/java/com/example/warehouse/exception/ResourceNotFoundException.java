package com.example.warehouse.exception;

/**
 * Exception thrown when a requested warehouse resource does not exist.
 */
public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
