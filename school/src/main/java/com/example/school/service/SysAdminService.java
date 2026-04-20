package com.example.school.service;

import com.example.school.entity.SysAdmin;
import java.util.List;

/**
 * 管理员服务接口（Service层）
 * 提供管理员相关的业务逻辑操作
 * 
 * @author system
 */
public interface SysAdminService {
    
    /**
     * 管理员登录
     * 
     * @param username 用户名
     * @param password 密码
     * @return 管理员信息，登录失败返回null
     */
    SysAdmin login(String username, String password);
    
    /**
     * 根据ID查询管理员
     * 
     * @param id 管理员ID
     * @return 管理员信息
     */
    SysAdmin getById(Integer id);
    
    /**
     * 查询所有管理员
     * 
     * @return 管理员列表
     */
    List<SysAdmin> getAll();
    
    /**
     * 新增管理员
     * 
     * @param admin 管理员信息
     * @return 是否成功
     */
    boolean add(SysAdmin admin);
    
    /**
     * 更新管理员信息
     * 
     * @param admin 管理员信息
     * @return 是否成功
     */
    boolean update(SysAdmin admin);
    
    /**
     * 根据ID删除管理员
     * 
     * @param id 管理员ID
     * @return 是否成功
     */
    boolean deleteById(Integer id);
}

