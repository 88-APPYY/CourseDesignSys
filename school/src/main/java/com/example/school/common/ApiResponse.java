package com.example.school.common;

import lombok.Data;

/**
 * 统一API响应格式
 * 
 * @author system
 */
@Data
public class ApiResponse<T> {
    private boolean success;
    private String message;
    private T data;
    
    private ApiResponse(boolean success, String message, T data) {
        this.success = success;
        this.message = message;
        this.data = data;
    }
    
    public static <T> ApiResponse<T> success() {
        return new ApiResponse<>(true, null, null);
    }
    
    public static <T> ApiResponse<T> success(T data) {
        return new ApiResponse<>(true, null, data);
    }
    
    public static <T> ApiResponse<T> success(String message) {
        return new ApiResponse<>(true, message, null);
    }
    
    public static <T> ApiResponse<T> success(String message, T data) {
        return new ApiResponse<>(true, message, data);
    }
    
    public static <T> ApiResponse<T> error(String message) {
        return new ApiResponse<>(false, message, null);
    }
    
    public static <T> ApiResponse<T> error(String message, T data) {
        return new ApiResponse<>(false, message, data);
    }
    
    // 常用的错误响应
    public static <T> ApiResponse<T> unauthorized() {
        return error("未登录或会话已过期");
    }
    
    public static <T> ApiResponse<T> forbidden() {
        return error("权限不足");
    }
    
    public static <T> ApiResponse<T> notFound() {
        return error("资源不存在");
    }
}