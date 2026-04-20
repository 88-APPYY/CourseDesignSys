package com.example.school.controller;

import com.example.school.common.ApiResponse;
import com.example.school.common.BaseController;
import com.example.school.entity.SysAdmin;
import com.example.school.service.*;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 管理员控制器
 * 处理管理员相关的请求
 * 
 * @author system
 */
@Controller
@RequestMapping("/admin")
public class AdminController extends BaseController {
    
    @Autowired
    private SysAdminService sysAdminService;
    
    @Autowired
    private StudentService studentService;
    
    @Autowired
    private TeacherService teacherService;
    
    @Autowired
    private CourseDesignService courseDesignService;
    
    @Autowired
    private CdFileSubmitService cdFileSubmitService;
    
    @Autowired
    private TeamService teamService;
    
    @Autowired
    private TeamMemberService teamMemberService;
    
    /**
     * 登录页面
     */
    @GetMapping("/login")
    public String loginPage() {
        return "admin/login";
    }
    
    /**
     * 处理登录请求
     */
    @PostMapping("/login")
    public String login(@RequestParam String username, 
                       @RequestParam String password,
                       HttpSession session,
                       Model model) {
        SysAdmin admin = sysAdminService.login(username, password);
        if (admin != null) {
            session.setAttribute(ADMIN_SESSION_KEY, admin);
            return "redirect:/admin/index";
        } else {
            model.addAttribute("error", "用户名或密码错误");
            return "admin/login";
        }
    }
    
    /**
     * 退出登录
     */
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/admin/login";
    }
    
    /**
     * 主页
     */
    @GetMapping("/index")
    public String index(HttpSession session, Model model) {
        String loginCheck = requireLogin(session);
        if (loginCheck != null) {
            return loginCheck;
        }
        
        // 获取统计数据
        Map<String, Object> statistics = getDashboardStatistics();
        
        model.addAttribute("admin", getLoginAdmin(session));
        model.addAttribute("statistics", statistics);
        return "admin/index";
    }
    
    /**
     * 获取仪表板统计数据
     */
    public Map<String, Object> getDashboardStatistics() {
        Map<String, Object> stats = new HashMap<>();
        
        try {
            // 学生统计
            List<com.example.school.entity.Student> students = studentService.getAll();
            stats.put("studentCount", students.size());
            stats.put("activeStudentCount", (int) students.stream()
                .filter(s -> s.getStatus() == 1)
                .count());
            
            // 教师统计
            List<com.example.school.entity.Teacher> teachers = teacherService.getAll();
            stats.put("teacherCount", teachers.size());
            stats.put("activeTeacherCount", (int) teachers.stream()
                .filter(t -> t.getStatus() == 1)
                .count());
            
            // 课程设计统计 (status: 1=开放选课，2=选课结束，0=禁用)
            List<com.example.school.entity.CourseDesign> courseDesigns = courseDesignService.getAll();
            stats.put("courseDesignCount", courseDesigns.size());
            stats.put("activeCourseDesignCount", (int) courseDesigns.stream()
                .filter(cd -> cd.getStatus() == 1 || cd.getStatus() == 2)
                .count());
            stats.put("openCourseDesignCount", (int) courseDesigns.stream()
                .filter(cd -> cd.getStatus() == 1)
                .count());
            
            // 文件提交统计
            List<com.example.school.entity.CdFileSubmit> fileSubmits = cdFileSubmitService.getAll();
            stats.put("fileSubmitCount", fileSubmits.size());
            stats.put("pendingAuditCount", cdFileSubmitService.getPendingAuditCount());
            stats.put("approvedFileCount", (int) fileSubmits.stream()
                .filter(f -> f.getAuditStatus() == 1)
                .count());
            
            // 小组统计
            List<com.example.school.entity.Team> teams = teamService.getAll();
            stats.put("teamCount", teams.size());
            stats.put("activeTeamCount", (int) teams.stream()
                .filter(team -> team.getStatus() == 1)
                .count());
            
            // 小组成员统计
            List<com.example.school.entity.TeamMember> teamMembers = teamMemberService.getAll();
            stats.put("teamMemberCount", teamMembers.size());
            
            // 管理员统计
            List<SysAdmin> admins = sysAdminService.getAll();
            stats.put("adminCount", admins.size());
            stats.put("activeAdminCount", (int) admins.stream()
                .filter(admin -> admin.getStatus() == 1)
                .count());
            
        } catch (Exception e) {
            // 如果获取统计数据失败，设置默认值
            stats.put("studentCount", 0);
            stats.put("activeStudentCount", 0);
            stats.put("teacherCount", 0);
            stats.put("activeTeacherCount", 0);
            stats.put("courseDesignCount", 0);
            stats.put("activeCourseDesignCount", 0);
            stats.put("openCourseDesignCount", 0);
            stats.put("fileSubmitCount", 0);
            stats.put("pendingAuditCount", 0);
            stats.put("approvedFileCount", 0);
            stats.put("teamCount", 0);
            stats.put("activeTeamCount", 0);
            stats.put("teamMemberCount", 0);
            stats.put("adminCount", 0);
            stats.put("activeAdminCount", 0);
        }
        
        return stats;
    }
    
    /**
     * 管理员管理页面
     */
    @GetMapping("/admin/list")
    public String adminList(@RequestParam(defaultValue = "1") Integer pageNum,
                           @RequestParam(defaultValue = "10") Integer pageSize,
                           HttpSession session, 
                           Model model) {
        String loginCheck = requireLogin(session);
        if (loginCheck != null) {
            return loginCheck;
        }
        
        PageHelper.startPage(pageNum, pageSize);
        List<SysAdmin> admins = sysAdminService.getAll();
        PageInfo<SysAdmin> pageInfo = new PageInfo<>(admins);
        
        model.addAttribute("pageInfo", pageInfo);
        model.addAttribute("admins", admins);
        return "admin/admin-list";
    }
    
    /**
     * 管理员添加/编辑页面
     */
    @GetMapping("/admin/edit")
    public String adminEdit(@RequestParam(required = false) Integer id, 
                           HttpSession session, 
                           Model model) {
        String loginCheck = requireLogin(session);
        if (loginCheck != null) {
            return loginCheck;
        }
        
        if (id != null) {
            SysAdmin editAdmin = sysAdminService.getById(id);
            model.addAttribute("editAdmin", editAdmin);
        }
        return "admin/admin-edit";
    }
    
    /**
     * 保存管理员
     */
    @PostMapping("/admin/save")
    @ResponseBody
    public ApiResponse<Void> saveAdmin(SysAdmin admin, HttpSession session) {
        if (!isLoggedIn(session)) {
            return ApiResponse.unauthorized();
        }
        
        boolean success = admin.getId() == null ? 
            sysAdminService.add(admin) : 
            sysAdminService.update(admin);
            
        return success ? 
            ApiResponse.success("保存成功") : 
            ApiResponse.error("操作失败");
    }
    
    /**
     * 删除管理员
     */
    @PostMapping("/admin/delete")
    @ResponseBody
    public ApiResponse<Void> deleteAdmin(@RequestParam Integer id, HttpSession session) {
        if (!isLoggedIn(session)) {
            return ApiResponse.unauthorized();
        }
        
        boolean success = sysAdminService.deleteById(id);
        return success ? 
            ApiResponse.success("删除成功") : 
            ApiResponse.error("删除失败");
    }
    
    /**
     * 获取仪表板统计数据API
     */
    @GetMapping("/api/statistics")
    @ResponseBody
    public ApiResponse<Map<String, Object>> getStatistics(HttpSession session) {
        if (!isLoggedIn(session)) {
            return ApiResponse.unauthorized();
        }
        
        Map<String, Object> statistics = getDashboardStatistics();
        return ApiResponse.success(statistics);
    }
}

