package com.example.openapi.client;

/**
 * HashEx API 异常类
 */
public class TebApiException extends Exception {
    
    public TebApiException(String message) {
        super(message);
    }
    
    public TebApiException(String message, Throwable cause) {
        super(message, cause);
    }
}
