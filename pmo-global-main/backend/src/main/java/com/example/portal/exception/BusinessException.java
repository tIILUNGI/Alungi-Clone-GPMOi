package com.example.portal.exception;

/**
 * Exceção para regras de negócio violadas
 */
public class BusinessException extends RuntimeException {
    
    private final String errorCode;
    private final java.util.Map<String, Object> details;
    
    public BusinessException(String errorCode, String message) {
        this(errorCode, message, null);
    }

    public BusinessException(String errorCode, String message, java.util.Map<String, Object> details) {
        super(message);
        this.errorCode = errorCode;
        this.details = details == null ? null : java.util.Collections.unmodifiableMap(new java.util.LinkedHashMap<>(details));
    }

    public BusinessException(String message) {
        this(null, message, null);
    }
    
    public String getErrorCode() {
        return errorCode;
    }

    public java.util.Map<String, Object> getDetails() {
        return details;
    }
}