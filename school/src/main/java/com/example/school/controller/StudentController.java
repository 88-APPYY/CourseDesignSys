package com.example.school.controller;

import com.example.school.common.ApiResponse;
import com.example.school.common.BaseController;
import com.example.school.entity.Student;
import com.example.school.service.StudentService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 学生管理控制器
 * 处理学生相关的请求
 * 
 * @author system
 */
@Controller
@RequestMapping("/admin/student")
public class StudentController extends BaseController {
    
    @Autowired
    private StudentService studentService;
    @Autowired
    private AdminController adminController;
    
    /**
     * 学生列表页面
     */
    @GetMapping("/list")
    public String list(@RequestParam(required = false) String studentId,
                      @RequestParam(required = false) String realName,
                      @RequestParam(required = false) String major,
                      @RequestParam(defaultValue = "1") Integer pageNum,
                      @RequestParam(defaultValue = "10") Integer pageSize,
                      HttpSession session,
                      Model model) {
        String loginCheck = requireLogin(session);
        if (loginCheck != null) {
            return loginCheck;
        }
        
        PageHelper.startPage(pageNum, pageSize);
        List<Student> students = hasSearchCondition(studentId, realName, major) ?
            studentService.getByCondition(studentId, realName, major) :
            studentService.getAll();
            
        PageInfo<Student> pageInfo = new PageInfo<>(students);
        Map<String, Object> stats = adminController.getDashboardStatistics();
        model.addAttribute("stats", stats);

        
        model.addAttribute("pageInfo", pageInfo);
        model.addAttribute("students", students);
        model.addAttribute("studentId", studentId);
        model.addAttribute("realName", realName);
        model.addAttribute("major", major);
        return "admin/student-list";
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
     * 学生添加/编辑页面
     */
    @GetMapping("/edit")
    public String edit(@RequestParam(required = false) String studentId,
                      HttpSession session,
                      Model model) {
        String loginCheck = requireLogin(session);
        if (loginCheck != null) {
            return loginCheck;
        }
        
        if (studentId != null) {
            Student student = studentService.getById(studentId);
            model.addAttribute("student", student);
        }
        return "admin/student-edit";
    }
    
    /**
     * 保存学生
     */
    @PostMapping("/save")
    @ResponseBody
    public ApiResponse<Void> save(Student student, HttpSession session) {
        if (!isLoggedIn(session)) {
            return ApiResponse.unauthorized();
        }
        
        Student existing = studentService.getById(student.getStudentId());
        boolean success = existing == null ? 
            studentService.add(student) : 
            studentService.update(student);
            
        return success ? 
            ApiResponse.success("保存成功") : 
            ApiResponse.error("操作失败，学号可能已存在");
    }
    
    /**
     * 删除学生
     */
    @PostMapping("/delete")
    @ResponseBody
    public ApiResponse<Void> delete(@RequestParam String studentId, HttpSession session) {
        if (!isLoggedIn(session)) {
            return ApiResponse.unauthorized();
        }
        
        boolean success = studentService.deleteById(studentId);
        return success ? 
            ApiResponse.success("删除成功") : 
            ApiResponse.error("删除失败");
    }
}

