package com.example.school.controller;

import com.example.school.entity.AdminRegisterRequest;
import com.example.school.entity.SysAdmin;
import com.example.school.service.AdminRegisterRequestService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 管理员注册申请管理控制器
 * 处理管理员注册申请审核相关的请求
 * 
 * @author system
 */
@Controller
@RequestMapping("/admin/register-request")
public class AdminRegisterRequestController {
    
    @Autowired
    private AdminRegisterRequestService adminRegisterRequestService;
    
    /**
     * 申请列表页面
     */
    @GetMapping("/list")
    public String list(@RequestParam(required = false) Integer status,
                      @RequestParam(defaultValue = "1") Integer pageNum,
                      @RequestParam(defaultValue = "10") Integer pageSize,
                      HttpSession session,
                      Model model) {
        SysAdmin admin = (SysAdmin) session.getAttribute("admin");
        if (admin == null) {
            return "redirect:/admin/login";
        }
        
        PageHelper.startPage(pageNum, pageSize);
        List<AdminRegisterRequest> requests;
        if (status != null) {
            requests = adminRegisterRequestService.getByStatus(status);
        } else {
            requests = adminRegisterRequestService.getAll();
        }
        
        PageInfo<AdminRegisterRequest> pageInfo = new PageInfo<>(requests);
        
        model.addAttribute("pageInfo", pageInfo);
        model.addAttribute("requests", requests);
        model.addAttribute("status", status);
        return "admin/register-request-list";
    }
    
    /**
     * 申请详情页面
     */
    @GetMapping("/detail")
    public String detail(@RequestParam Integer requestId,
                        HttpSession session,
                        Model model) {
        SysAdmin admin = (SysAdmin) session.getAttribute("admin");
        if (admin == null) {
            return "redirect:/admin/login";
        }
        AdminRegisterRequest request = adminRegisterRequestService.getById(requestId);
        model.addAttribute("request", request);
        model.addAttribute("currentAdminId", admin.getId());
        return "admin/register-request-detail";
    }
    
    /**
     * 审核通过
     */
    @PostMapping("/approve")
    @ResponseBody
    public String approve(@RequestParam Integer requestId,
                         @RequestParam(required = false) String reviewComment,
                         HttpSession session) {
        SysAdmin admin = (SysAdmin) session.getAttribute("admin");
        if (admin == null) {
            return "{\"success\":false,\"message\":\"未登录\"}";
        }
        boolean success = adminRegisterRequestService.approveRequest(requestId, admin.getId(), reviewComment);
        return success ? "{\"success\":true,\"message\":\"审核通过，已创建管理员账号\"}" 
                       : "{\"success\":false,\"message\":\"审核失败，申请可能不存在或已处理\"}";
    }
    
    /**
     * 审核拒绝
     */
    @PostMapping("/reject")
    @ResponseBody
    public String reject(@RequestParam Integer requestId,
                         @RequestParam(required = false) String reviewComment,
                         HttpSession session) {
        SysAdmin admin = (SysAdmin) session.getAttribute("admin");
        if (admin == null) {
            return "{\"success\":false,\"message\":\"未登录\"}";
        }
        boolean success = adminRegisterRequestService.rejectRequest(requestId, admin.getId(), reviewComment);
        return success ? "{\"success\":true,\"message\":\"已拒绝申请\"}" 
                       : "{\"success\":false,\"message\":\"操作失败，申请可能不存在或已处理\"}";
    }
}


