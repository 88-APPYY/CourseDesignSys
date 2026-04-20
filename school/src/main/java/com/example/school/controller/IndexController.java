package com.example.school.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * 首页控制器
 * 处理根路径请求
 * 
 * @author system
 */
@Controller
public class IndexController {
    
    /**
     * 根路径重定向到登录页面
     */
    @GetMapping("/")
    public String index() {
        return "redirect:/admin/login";
    }
}

