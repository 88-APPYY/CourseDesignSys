package com.example.school.service.impl;

import com.example.school.entity.SysAdmin;
import com.example.school.mapper.SysAdminMapper;
import com.example.school.service.SysAdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 管理员服务实现类（Service层）
 * 实现管理员相关的业务逻辑操作
 * 
 * @author system
 */
@Service
public class SysAdminServiceImpl implements SysAdminService {
    
    @Autowired
    private SysAdminMapper sysAdminMapper;
    
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    
    @Override
    public SysAdmin login(String username, String password) {
        SysAdmin admin = sysAdminMapper.selectByUsername(username);
        if (admin != null && admin.getStatus() == 1) {
            // 验证密码（这里简化处理，实际应该使用加密密码）
            if (passwordEncoder.matches(password, admin.getPassword()) || 
                password.equals(admin.getPassword())) {
                return admin;
            }
        }
        return null;
    }
    
    @Override
    public SysAdmin getById(Integer id) {
        return sysAdminMapper.selectById(id);
    }
    
    @Override
    public List<SysAdmin> getAll() {
        return sysAdminMapper.selectAll();
    }
    
    @Override
    public boolean add(SysAdmin admin) {
        // 检查用户名是否已存在
        SysAdmin existing = sysAdminMapper.selectByUsername(admin.getUsername());
        if (existing != null) {
            return false;
        }
        // 加密密码
        if (admin.getPassword() != null && !admin.getPassword().startsWith("$2a$")) {
            admin.setPassword(passwordEncoder.encode(admin.getPassword()));
        }
        // 设置默认状态
        if (admin.getStatus() == null) {
            admin.setStatus(1);
        }
        return sysAdminMapper.insert(admin) > 0;
    }
    
    @Override
    public boolean update(SysAdmin admin) {
        // 如果密码不为空且未加密，则加密
        if (admin.getPassword() != null && !admin.getPassword().isEmpty() 
            && !admin.getPassword().startsWith("$2a$")) {
            admin.setPassword(passwordEncoder.encode(admin.getPassword()));
        } else if (admin.getPassword() != null && admin.getPassword().isEmpty()) {
            // 如果密码为空，则不更新密码
            admin.setPassword(null);
        }
        return sysAdminMapper.update(admin) > 0;
    }
    
    @Override
    public boolean deleteById(Integer id) {
        return sysAdminMapper.deleteById(id) > 0;
    }
}

