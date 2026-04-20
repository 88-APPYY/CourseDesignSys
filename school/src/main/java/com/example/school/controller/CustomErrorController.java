package com.example.school.controller;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.web.servlet.error.ErrorController;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * 错误处理控制器
 * 处理应用程序错误页面
 * 
 * @author system
 */
@Slf4j
@Controller
public class CustomErrorController implements ErrorController {
    
    @RequestMapping("/error")
    public String handleError(HttpServletRequest request, Model model) {
        Integer statusCode = (Integer) request.getAttribute("javax.servlet.error.status_code");
        Exception exception = (Exception) request.getAttribute("javax.servlet.error.exception");
        String errorMessage = (String) request.getAttribute("javax.servlet.error.message");
        String requestUri = (String) request.getAttribute("javax.servlet.error.request_uri");
        
        log.error("Error occurred: status={}, uri={}, message={}", statusCode, requestUri, errorMessage, exception);
        
        model.addAttribute("statusCode", statusCode);
        model.addAttribute("errorMessage", errorMessage);
        model.addAttribute("requestUri", requestUri);
        
        // 根据状态码返回不同的错误页面
        if (statusCode != null) {
            switch (statusCode) {
                case 404:
                    return "error/404";
                case 403:
                    return "error/403";
                case 500:
                    return "error/500";
                default:
                    return "error/error";
            }
        }
        
        return "error/error";
    }
}