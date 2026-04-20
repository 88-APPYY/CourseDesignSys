package com.example.school.common;

/**
 * 业务异常类
 * 用于抛出业务逻辑相关的异常
 * 
 * @author system
 */
public class BusinessException extends RuntimeException {
    
    public BusinessException(String message) {
        super(message);
    }
    
    public BusinessException(String message, Throwable cause) {
        super(message, cause);
    }
}