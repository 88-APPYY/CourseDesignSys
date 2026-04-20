package com.example.school.controller;

import com.example.school.common.ApiResponse;
import com.example.school.common.BaseController;
import com.example.school.entity.Team;
import com.example.school.service.TeamService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 小组管理控制器
 * 处理小组相关的请求
 * 
 * @author system
 */
@Controller
@RequestMapping("/admin/team")
public class TeamController extends BaseController {
    
    @Autowired
    private TeamService teamService;
    
    /**
     * 小组列表页面
     */
    @GetMapping("/list")
    public String list(@RequestParam(required = false) String teamName,
                      @RequestParam(required = false) String leaderStudentId,
                      @RequestParam(required = false) Integer status,
                      @RequestParam(defaultValue = "1") Integer pageNum,
                      @RequestParam(defaultValue = "10") Integer pageSize,
                      HttpSession session,
                      Model model) {
        String loginCheck = requireLogin(session);
        if (loginCheck != null) {
            return loginCheck;
        }
        
        PageHelper.startPage(pageNum, pageSize);
        List<Team> teams = teamService.getByCondition(teamName, leaderStudentId, status);
        PageInfo<Team> pageInfo = new PageInfo<>(teams);
        
        model.addAttribute("pageInfo", pageInfo);
        model.addAttribute("teams", teams);
        model.addAttribute("teamName", teamName);
        model.addAttribute("leaderStudentId", leaderStudentId);
        model.addAttribute("status", status);
        return "admin/team-list";
    }
    
    /**
     * 小组编辑页面
     */
    @GetMapping("/edit")
    public String edit(@RequestParam(required = false) Integer teamId,
                      HttpSession session,
                      Model model) {
        String loginCheck = requireLogin(session);
        if (loginCheck != null) {
            return loginCheck;
        }
        
        if (teamId != null) {
            Team team = teamService.getById(teamId);
            model.addAttribute("team", team);
        }
        return "admin/team-edit";
    }
    
    /**
     * 保存小组
     */
    @PostMapping("/save")
    @ResponseBody
    public ApiResponse<Void> save(Team team, HttpSession session) {
        if (!isLoggedIn(session)) {
            return ApiResponse.unauthorized();
        }
        
        boolean success = team.getTeamId() != null ? 
            teamService.update(team) : 
            teamService.createTeam(team);
            
        return success ? 
            ApiResponse.success("保存成功") : 
            ApiResponse.error("操作失败");
    }
    
    /**
     * 删除小组
     */
    @PostMapping("/delete")
    @ResponseBody
    public ApiResponse<Void> delete(@RequestParam Integer teamId, HttpSession session) {
        if (!isLoggedIn(session)) {
            return ApiResponse.unauthorized();
        }
        
        boolean success = teamService.deleteById(teamId);
        return success ? 
            ApiResponse.success("删除成功") : 
            ApiResponse.error("删除失败");
    }
}


