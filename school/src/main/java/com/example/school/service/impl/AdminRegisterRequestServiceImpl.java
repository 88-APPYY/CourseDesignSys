package com.example.school.service.impl;

import com.example.school.entity.AdminRegisterRequest;
import com.example.school.entity.SysAdmin;
import com.example.school.mapper.AdminRegisterRequestMapper;
import com.example.school.mapper.SysAdminMapper;
import com.example.school.service.AdminRegisterRequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 管理员注册申请服务实现类（Service层）
 * 实现管理员注册申请相关的业务逻辑操作
 * 
 * @author system
 */
@Service
public class AdminRegisterRequestServiceImpl implements AdminRegisterRequestService {
    
    @Autowired
    private AdminRegisterRequestMapper adminRegisterRequestMapper;
    
    @Autowired
    private SysAdminMapper sysAdminMapper;
    
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    
    @Override
    public boolean submitRequest(AdminRegisterRequest request) {
        // 检查用户名是否已存在（在管理员表中）
        SysAdmin existingAdmin = sysAdminMapper.selectByUsername(request.getUsername());
        if (existingAdmin != null) {
            return false;
        }
        // 检查用户名是否已在申请表中存在
        AdminRegisterRequest existingRequest = adminRegisterRequestMapper.selectByUsername(request.getUsername());
        if (existingRequest != null && existingRequest.getStatus() == 0) {
            return false; // 已有待审核的申请
        }
        // 加密密码
        if (request.getPassword() != null && !request.getPassword().startsWith("$2a$")) {
            request.setPassword(passwordEncoder.encode(request.getPassword()));
        }
        // 设置默认状态为待审核
        request.setStatus(0);
        return adminRegisterRequestMapper.insert(request) > 0;
    }
    
    @Override
    public AdminRegisterRequest getById(Integer requestId) {
        return adminRegisterRequestMapper.selectById(requestId);
    }
    
    @Override
    public List<AdminRegisterRequest> getAll() {
        return adminRegisterRequestMapper.selectAll();
    }
    
    @Override
    public List<AdminRegisterRequest> getByStatus(Integer status) {
        return adminRegisterRequestMapper.selectByStatus(status);
    }
    
    @Override
    @Transactional
    public boolean approveRequest(Integer requestId, Integer reviewAdminId, String reviewComment) {
        AdminRegisterRequest request = adminRegisterRequestMapper.selectById(requestId);
        if (request == null || request.getStatus() != 0) {
            return false; // 申请不存在或已处理
        }
        
        // 更新申请状态
        request.setStatus(1); // 已通过
        request.setReviewAdminId(reviewAdminId);
        request.setReviewComment(reviewComment);
        request.setReviewTime(LocalDateTime.now());
        adminRegisterRequestMapper.update(request);
        
        // 创建管理员账号
        SysAdmin admin = new SysAdmin();
        admin.setUsername(request.getUsername());
        admin.setPassword(request.getPassword()); // 已经是加密的
        admin.setRealName(request.getRealName());
        admin.setPhone(request.getPhone());
        admin.setEmail(request.getEmail());
        admin.setStatus(1); // 启用
        sysAdminMapper.insert(admin);
        
        return true;
    }
    
    @Override
    public boolean rejectRequest(Integer requestId, Integer reviewAdminId, String reviewComment) {
        AdminRegisterRequest request = adminRegisterRequestMapper.selectById(requestId);
        if (request == null || request.getStatus() != 0) {
            return false; // 申请不存在或已处理
        }
        
        // 更新申请状态
        request.setStatus(2); // 已拒绝
        request.setReviewAdminId(reviewAdminId);
        request.setReviewComment(reviewComment);
        request.setReviewTime(LocalDateTime.now());
        return adminRegisterRequestMapper.update(request) > 0;
    }
    
    @Override
    public boolean deleteById(Integer requestId) {
        return adminRegisterRequestMapper.deleteById(requestId) > 0;
    }
}


