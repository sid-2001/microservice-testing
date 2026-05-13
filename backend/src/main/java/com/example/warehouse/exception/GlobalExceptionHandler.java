package com.example.warehouse.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Centralizes REST error handling so controllers can stay focused on business actions.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    /** Converts missing resources into HTTP 404 responses. */
    @ExceptionHandler(ResourceNotFoundException.class)
    ResponseEntity<ApiError> handleNotFound(ResourceNotFoundException exception) {
        ApiError error = ApiError.of(404, "Not Found", exception.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    /** Converts duplicate SKU attempts into HTTP 409 conflict responses. */
    @ExceptionHandler(DuplicateSkuException.class)
    ResponseEntity<ApiError> handleDuplicateSku(DuplicateSkuException exception) {
        ApiError error = ApiError.of(409, "Conflict", exception.getMessage());
        return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
    }

    /** Converts validation failures into HTTP 400 responses with field messages. */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    ResponseEntity<ApiError> handleValidation(MethodArgumentNotValidException exception) {
        Map<String, String> validationErrors = new LinkedHashMap<>();
        for (FieldError fieldError : exception.getBindingResult().getFieldErrors()) {
            validationErrors.put(fieldError.getField(), fieldError.getDefaultMessage());
        }
        ApiError error = ApiError.validation(400, "Bad Request", "Request validation failed", validationErrors);
        return ResponseEntity.badRequest().body(error);
    }
}
