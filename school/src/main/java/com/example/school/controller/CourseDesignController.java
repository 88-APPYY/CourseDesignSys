package com.example.school.controller;

import com.example.school.entity.CourseDesign;
import com.example.school.entity.SysAdmin;
import com.example.school.entity.Teacher;
import com.example.school.service.CourseDesignService;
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
 * 课程设计课题管理控制器
 * 处理课程设计课题相关的请求
 * 
 * @author system
 */
@Controller
@RequestMapping("/admin/course-design")
public class CourseDesignController {
    
    @Autowired
    private CourseDesignService courseDesignService;
    
    @Autowired
    private TeacherService teacherService;
    
    /**
     * 课题列表页面
     */
    @GetMapping("/list")
    public String list(@RequestParam(required = false) String cdName,
                      @RequestParam(required = false) String guideTeacherId,
                      @RequestParam(required = false) Integer status,
                      @RequestParam(defaultValue = "1") Integer pageNum,
                      @RequestParam(defaultValue = "10") Integer pageSize,
                      HttpSession session,
                      Model model) {
        SysAdmin admin = (SysAdmin) session.getAttribute("admin");
        if (admin == null) {
            return "redirect:/admin/login";
        }
        
        PageHelper.startPage(pageNum, pageSize);
        List<CourseDesign> courseDesigns;
        if (cdName != null || guideTeacherId != null || status != null) {
            courseDesigns = courseDesignService.getByCondition(cdName, guideTeacherId, status);
        } else {
            courseDesigns = courseDesignService.getAll();
        }
        
        PageInfo<CourseDesign> pageInfo = new PageInfo<>(courseDesigns);
        
        model.addAttribute("pageInfo", pageInfo);
        model.addAttribute("courseDesigns", courseDesigns);
        model.addAttribute("cdName", cdName);
        model.addAttribute("guideTeacherId", guideTeacherId);
        model.addAttribute("status", status);
        return "admin/course-design-list";
    }
    
    /**
     * 课题添加/编辑页面
     */
    @GetMapping("/edit")
    public String edit(@RequestParam(required = false) Integer cdId,
                      HttpSession session,
                      Model model) {
        SysAdmin admin = (SysAdmin) session.getAttribute("admin");
        if (admin == null) {
            return "redirect:/admin/login";
        }
        if (cdId != null) {
            CourseDesign courseDesign = courseDesignService.getById(cdId);
            model.addAttribute("courseDesign", courseDesign);
        }
        // 获取所有教师列表供选择
        List<Teacher> teachers = teacherService.getAll();
        model.addAttribute("teachers", teachers);
        model.addAttribute("currentAdminId", admin.getId());
        return "admin/course-design-edit";
    }
    
    /**
     * 保存课题
     */
    @PostMapping("/save")
    @ResponseBody
    public String save(CourseDesign courseDesign, HttpSession session) {
        SysAdmin admin = (SysAdmin) session.getAttribute("admin");
        if (admin == null) {
            return "{\"success\":false,\"message\":\"未登录\"}";
        }
        // 如果是新增，设置创建管理员ID
        if (courseDesign.getCdId() == null) {
            courseDesign.setCreateAdminId(admin.getId());
        }
        boolean success;
        if (courseDesign.getCdId() == null) {
            success = courseDesignService.add(courseDesign);
        } else {
            success = courseDesignService.update(courseDesign);
        }
        return success ? "{\"success\":true}" : "{\"success\":false,\"message\":\"操作失败\"}";
    }
    
    /**
     * 删除课题
     */
    @PostMapping("/delete")
    @ResponseBody
    public String delete(@RequestParam Integer cdId, HttpSession session) {
        SysAdmin admin = (SysAdmin) session.getAttribute("admin");
        if (admin == null) {
            return "{\"success\":false,\"message\":\"未登录\"}";
        }
        boolean success = courseDesignService.deleteById(cdId);
        return success ? "{\"success\":true}" : "{\"success\":false,\"message\":\"删除失败\"}";
    }
}

