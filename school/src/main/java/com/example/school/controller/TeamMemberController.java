package com.example.school.controller;

import com.example.school.common.ApiResponse;
import com.example.school.common.BaseController;
import com.example.school.entity.TeamMember;
import com.example.school.service.TeamMemberService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 小组成员管理控制器
 * 处理小组成员相关的请求
 * 
 * @author system
 */
@Controller
@RequestMapping("/admin/team-member")
public class TeamMemberController extends BaseController {
    
    @Autowired
    private TeamMemberService teamMemberService;
    
    /**
     * 成员列表页面
     */
    @GetMapping("/list")
    public String list(@RequestParam(required = false) Integer teamId,
                      @RequestParam(defaultValue = "1") Integer pageNum,
                      @RequestParam(defaultValue = "10") Integer pageSize,
                      HttpSession session,
                      Model model) {
        String loginCheck = requireLogin(session);
        if (loginCheck != null) {
            return loginCheck;
        }
        
        PageHelper.startPage(pageNum, pageSize);
        List<TeamMember> members = teamId != null ? 
            teamMemberService.getByTeamId(teamId) : 
            teamMemberService.getAll();
            
        PageInfo<TeamMember> pageInfo = new PageInfo<>(members);
            
        model.addAttribute("pageInfo", pageInfo);
        model.addAttribute("members", members);
        model.addAttribute("teamId", teamId);
        return "admin/team-member-list";
    }
    
    /**
     * 添加成员
     */
    @PostMapping("/add")
    @ResponseBody
    public ApiResponse<Void> add(@RequestParam Integer teamId,
                                @RequestParam String studentId,
                                HttpSession session) {
        if (!isLoggedIn(session)) {
            return ApiResponse.unauthorized();
        }
        
        boolean success = teamMemberService.addMember(teamId, studentId);
        return success ? 
            ApiResponse.success("添加成功") : 
            ApiResponse.error("添加失败，学生可能已在其他小组或小组已满");
    }
    
    /**
     * 移除成员
     */
    @PostMapping("/remove")
    @ResponseBody
    public ApiResponse<Void> remove(@RequestParam Integer memberId, HttpSession session) {
        if (!isLoggedIn(session)) {
            return ApiResponse.unauthorized();
        }
        
        boolean success = teamMemberService.removeMember(memberId);
        return success ? 
            ApiResponse.success("移除成功") : 
            ApiResponse.error("移除失败");
    }
}


