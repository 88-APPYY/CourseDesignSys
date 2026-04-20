package com.example.school.controller;

import com.example.school.entity.AdminRegisterRequest;
import com.example.school.entity.Student;
import com.example.school.entity.Teacher;
import com.example.school.service.AdminRegisterRequestService;
import com.example.school.service.StudentService;
import com.example.school.service.TeacherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

/**
 * 注册控制器
 * 处理用户注册相关的请求
 * 
 * @author system
 */
@Controller
@RequestMapping("/register")
public class RegisterController {
    
    @Autowired
    private StudentService studentService;
    
    @Autowired
    private TeacherService teacherService;
    
    @Autowired
    private AdminRegisterRequestService adminRegisterRequestService;
    
    /**
     * 注册选择页面
     */
    @GetMapping
    public String registerPage() {
        return "register/register-select";
    }
    
    /**
     * 学生注册页面
     */
    @GetMapping("/student")
    public String studentRegisterPage() {
        return "register/student-register";
    }
    
    /**
     * 处理学生注册
     */
    @PostMapping("/student")
    @ResponseBody
    public String studentRegister(Student student, Model model) {
        boolean success = studentService.add(student);
        if (success) {
            return "{\"success\":true,\"message\":\"注册成功！\"}";
        } else {
            return "{\"success\":false,\"message\":\"注册失败，学号可能已存在\"}";
        }
    }
    
    /**
     * 教师注册页面
     */
    @GetMapping("/teacher")
    public String teacherRegisterPage() {
        return "register/teacher-register";
    }
    
    /**
     * 处理教师注册
     */
    @PostMapping("/teacher")
    @ResponseBody
    public String teacherRegister(Teacher teacher, Model model) {
        boolean success = teacherService.add(teacher);
        if (success) {
            return "{\"success\":true,\"message\":\"注册成功！\"}";
        } else {
            return "{\"success\":false,\"message\":\"注册失败，工号可能已存在\"}";
        }
    }
    
    /**
     * 管理员注册申请页面
     */
    @GetMapping("/admin")
    public String adminRegisterPage() {
        return "register/admin-register";
    }
    
    /**
     * 处理管理员注册申请
     */
    @PostMapping("/admin")
    @ResponseBody
    public String adminRegister(AdminRegisterRequest request) {
        boolean success = adminRegisterRequestService.submitRequest(request);
        if (success) {
            return "{\"success\":true,\"message\":\"申请已提交，等待管理员审核\"}";
        } else {
            return "{\"success\":false,\"message\":\"申请失败，用户名可能已存在或已有待审核的申请\"}";
        }
    }
}


