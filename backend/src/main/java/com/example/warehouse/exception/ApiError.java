package com.example.warehouse.exception;

import java.time.Instant;
import java.util.Map;

/**
 * Standard error response shape used by every REST exception handler.
 */
public record ApiError(
        Instant timestamp,
        int status,
        String error,
        String message,
        Map<String, String> validationErrors
) {
    /** Creates an error response without field-level validation messages. */
    public static ApiError of(int status, String error, String message) {
        return new ApiError(Instant.now(), status, error, message, Map.of());
    }

    /** Creates an error response with field-level validation messages. */
    public static ApiError validation(int status, String error, String message, Map<String, String> validationErrors) {
        return new ApiError(Instant.now(), status, error, message, validationErrors);
    }
}
