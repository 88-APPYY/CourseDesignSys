package com.example.school.common;

import com.example.school.entity.SysAdmin;
import jakarta.servlet.http.HttpSession;

/**
 * 基础控制器类
 * 提供公共的登录检查和会话管理功能
 * 
 * @author system
 */
public abstract class BaseController {
    
    protected static final String ADMIN_SESSION_KEY = "admin";
    protected static final String LOGIN_REDIRECT = "redirect:/admin/login";
    
    /**
     * 检查管理员登录状态
     * 
     * @param session HTTP会话
     * @return 登录的管理员信息，未登录返回null
     */
    protected SysAdmin getLoginAdmin(HttpSession session) {
        return (SysAdmin) session.getAttribute(ADMIN_SESSION_KEY);
    }
    
    /**
     * 检查是否已登录
     * 
     * @param session HTTP会话
     * @return 是否已登录
     */
    protected boolean isLoggedIn(HttpSession session) {
        return getLoginAdmin(session) != null;
    }
    
    /**
     * 要求登录检查，未登录时返回登录页面重定向
     * 
     * @param session HTTP会话
     * @return 未登录时返回重定向字符串，已登录返回null
     */
    protected String requireLogin(HttpSession session) {
        return isLoggedIn(session) ? null : LOGIN_REDIRECT;
    }
}