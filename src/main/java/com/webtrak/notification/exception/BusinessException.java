package com.webtrak.notification.exception;

/**
 * TODO: throw from business logic (e.g. invalid email request).
 */
public class BusinessException extends RuntimeException {

    public BusinessException(String message) {
        super(message);
    }

    public BusinessException(String message, Throwable cause) {
        super(message, cause);
    }
}
