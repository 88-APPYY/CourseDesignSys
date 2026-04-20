package com.example.school.controller;

import com.example.school.entity.CourseDesign;
import com.example.school.entity.StudentCdSelection;
import com.example.school.entity.SysAdmin;
import com.example.school.service.CourseDesignService;
import com.example.school.service.StudentCdSelectionService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 学生选题管理控制器
 * 处理学生选题相关的请求
 * 
 * @author system
 */
@Controller
@RequestMapping("/admin/selection")
public class StudentCdSelectionController {
    
    @Autowired
    private StudentCdSelectionService studentCdSelectionService;
    
    @Autowired
    private com.example.school.service.TeamService teamService;
    
    @Autowired
    private CourseDesignService courseDesignService;
    
    /**
     * 选题列表页面
     */
    @GetMapping("/list")
    public String list(@RequestParam(required = false) Integer teamId,
                      @RequestParam(required = false) Integer cdId,
                      @RequestParam(required = false) Integer submitStatus,
                      @RequestParam(defaultValue = "1") Integer pageNum,
                      @RequestParam(defaultValue = "10") Integer pageSize,
                      HttpSession session,
                      Model model) {
        SysAdmin admin = (SysAdmin) session.getAttribute("admin");
        if (admin == null) {
            return "redirect:/admin/login";
        }
        
        PageHelper.startPage(pageNum, pageSize);
        List<StudentCdSelection> selections;
        if (teamId != null || cdId != null || submitStatus != null) {
            selections = studentCdSelectionService.getByCondition(teamId, cdId, submitStatus);
        } else {
            selections = studentCdSelectionService.getAll();
        }
        
        PageInfo<StudentCdSelection> pageInfo = new PageInfo<>(selections);
        
        model.addAttribute("pageInfo", pageInfo);
        model.addAttribute("selections", selections);
        model.addAttribute("teamId", teamId);
        model.addAttribute("cdId", cdId);
        model.addAttribute("submitStatus", submitStatus);
        return "admin/selection-list";
    }
    
    /**
     * 选题添加/编辑页面
     */
    @GetMapping("/edit")
    public String edit(@RequestParam(required = false) Integer selectionId,
                      HttpSession session,
                      Model model) {
        SysAdmin admin = (SysAdmin) session.getAttribute("admin");
        if (admin == null) {
            return "redirect:/admin/login";
        }
        if (selectionId != null) {
            StudentCdSelection selection = studentCdSelectionService.getById(selectionId);
            model.addAttribute("selection", selection);
        }
        // 获取所有小组和课题列表供选择
        List<com.example.school.entity.Team> teams = teamService.getAll();
        List<CourseDesign> courseDesigns = courseDesignService.getAll();
        model.addAttribute("teams", teams);
        model.addAttribute("courseDesigns", courseDesigns);
        model.addAttribute("currentAdminId", admin.getId());
        return "admin/selection-edit";
    }
    
    /**
     * 保存选题记录
     */
    @PostMapping("/save")
    @ResponseBody
    public String save(StudentCdSelection selection, HttpSession session) {
        SysAdmin admin = (SysAdmin) session.getAttribute("admin");
        if (admin == null) {
            return "{\"success\":false,\"message\":\"未登录\"}";
        }
        
        try {
            // 设置更新管理员ID
            if (selection.getUpdateAdminId() == null) {
                selection.setUpdateAdminId(admin.getId());
            }
            boolean success;
            if (selection.getSelectionId() == null) {
                success = studentCdSelectionService.add(selection);
            } else {
                success = studentCdSelectionService.update(selection);
            }
            return success ? "{\"success\":true}" : "{\"success\":false,\"message\":\"操作失败\"}";
        } catch (com.example.school.common.BusinessException e) {
            return "{\"success\":false,\"message\":\"" + e.getMessage() + "\"}";
        } catch (Exception e) {
            e.printStackTrace();
            return "{\"success\":false,\"message\":\"系统错误: " + e.getMessage() + "\"}";
        }
    }
    
    /**
     * 删除选题记录
     */
    @PostMapping("/delete")
    @ResponseBody
    public String delete(@RequestParam Integer selectionId, HttpSession session) {
        SysAdmin admin = (SysAdmin) session.getAttribute("admin");
        if (admin == null) {
            return "{\"success\":false,\"message\":\"未登录\"}";
        }
        boolean success = studentCdSelectionService.deleteById(selectionId);
        return success ? "{\"success\":true}" : "{\"success\":false,\"message\":\"删除失败\"}";
    }
}

