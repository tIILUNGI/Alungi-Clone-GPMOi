package com.example.portal.exception;

/**
 * Exception thrown when a resource is not found.
 * Used to trigger HTTP 404 responses.
 */
public class ResourceNotFoundException extends NotFoundException {
    
    public ResourceNotFoundException(String message) {
        super(message);
    }
    
    public ResourceNotFoundException(String message, Throwable cause) {
        super(message);
        initCause(cause);
    }
    
    public ResourceNotFoundException(String resourceName, String fieldName, Object fieldValue) {
        super(String.format("%s not found with %s: '%s'", resourceName, fieldName, fieldValue));
    }
}