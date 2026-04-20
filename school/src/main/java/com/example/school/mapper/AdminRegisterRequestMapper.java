package com.example.school.mapper;

import com.example.school.entity.AdminRegisterRequest;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

/**
 * 管理员注册申请Mapper接口
 * 提供管理员注册申请相关的数据库操作
 * 
 * @author system
 */
@Mapper
public interface AdminRegisterRequestMapper {
    
    /**
     * 根据ID查询申请
     * 
     * @param requestId 申请ID
     * @return 申请信息
     */
    AdminRegisterRequest selectById(@Param("requestId") Integer requestId);
    
    /**
     * 根据用户名查询申请
     * 
     * @param username 用户名
     * @return 申请信息
     */
    AdminRegisterRequest selectByUsername(@Param("username") String username);
    
    /**
     * 查询所有申请（包含关联信息）
     * 
     * @return 申请列表
     */
    List<AdminRegisterRequest> selectAll();
    
    /**
     * 根据状态查询申请
     * 
     * @param status 状态：0=待审核，1=已通过，2=已拒绝
     * @return 申请列表
     */
    List<AdminRegisterRequest> selectByStatus(@Param("status") Integer status);
    
    /**
     * 插入申请
     * 
     * @param request 申请信息
     * @return 影响行数
     */
    int insert(AdminRegisterRequest request);
    
    /**
     * 更新申请信息
     * 
     * @param request 申请信息
     * @return 影响行数
     */
    int update(AdminRegisterRequest request);
    
    /**
     * 根据ID删除申请
     * 
     * @param requestId 申请ID
     * @return 影响行数
     */
    int deleteById(@Param("requestId") Integer requestId);
}


