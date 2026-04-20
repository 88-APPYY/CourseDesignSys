package com.example.school.controller;

import com.example.school.common.ApiResponse;
import com.example.school.common.BaseController;
import com.example.school.entity.Teacher;
import com.example.school.service.TeacherService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 教师管理控制器
 * 处理教师相关的请求
 * 
 * @author system
 */
@Controller
@RequestMapping("/admin/teacher")
public class TeacherController extends BaseController {
    
    @Autowired
    private TeacherService teacherService;
    
    /**
     * 教师列表页面
     */
    @GetMapping("/list")
    public String list(@RequestParam(required = false) String teacherId,
                      @RequestParam(required = false) String realName,
                      @RequestParam(required = false) String department,
                      @RequestParam(defaultValue = "1") Integer pageNum,
                      @RequestParam(defaultValue = "10") Integer pageSize,
                      HttpSession session,
                      Model model) {
        String loginCheck = requireLogin(session);
        if (loginCheck != null) {
            return loginCheck;
        }
        
        PageHelper.startPage(pageNum, pageSize);
        List<Teacher> teachers = hasSearchCondition(teacherId, realName, department) ?
            teacherService.getByCondition(teacherId, realName, department) :
            teacherService.getAll();
            
        PageInfo<Teacher> pageInfo = new PageInfo<>(teachers);
        
        model.addAttribute("pageInfo", pageInfo);
        model.addAttribute("teachers", teachers);
        model.addAttribute("teacherId", teacherId);
        model.addAttribute("realName", realName);
        model.addAttribute("department", department);
        return "admin/teacher-list";
    }
    
    private boolean hasSearchCondition(String... conditions) {
        for (String condition : conditions) {
            if (condition != null && !condition.trim().isEmpty()) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * 教师添加/编辑页面
     */
    @GetMapping("/edit")
    public String edit(@RequestParam(required = false) String teacherId,
                      HttpSession session,
                      Model model) {
        String loginCheck = requireLogin(session);
        if (loginCheck != null) {
            return loginCheck;
        }
        
        if (teacherId != null) {
            Teacher teacher = teacherService.getById(teacherId);
            model.addAttribute("teacher", teacher);
        }
        return "admin/teacher-edit";
    }
    
    /**
     * 保存教师
     */
    @PostMapping("/save")
    @ResponseBody
    public ApiResponse<Void> save(Teacher teacher, HttpSession session) {
        if (!isLoggedIn(session)) {
            return ApiResponse.unauthorized();
        }
        
        Teacher existing = teacherService.getById(teacher.getTeacherId());
        boolean success = existing == null ? 
            teacherService.add(teacher) : 
            teacherService.update(teacher);
            
        return success ? 
            ApiResponse.success("保存成功") : 
            ApiResponse.error("操作失败，工号可能已存在");
    }
    
    /**
     * 删除教师
     */
    @PostMapping("/delete")
    @ResponseBody
    public ApiResponse<Void> delete(@RequestParam String teacherId, HttpSession session) {
        if (!isLoggedIn(session)) {
            return ApiResponse.unauthorized();
        }
        
        boolean success = teacherService.deleteById(teacherId);
        return success ? 
            ApiResponse.success("删除成功") : 
            ApiResponse.error("删除失败");
    }
}

