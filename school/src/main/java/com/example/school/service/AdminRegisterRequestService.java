package com.example.school.service;

import com.example.school.entity.AdminRegisterRequest;
import java.util.List;

/**
 * 管理员注册申请服务接口（Service层）
 * 提供管理员注册申请相关的业务逻辑操作
 * 
 * @author system
 */
public interface AdminRegisterRequestService {
    
    /**
     * 提交管理员注册申请
     * 
     * @param request 申请信息
     * @return 是否成功
     */
    boolean submitRequest(AdminRegisterRequest request);
    
    /**
     * 根据ID查询申请
     * 
     * @param requestId 申请ID
     * @return 申请信息
     */
    AdminRegisterRequest getById(Integer requestId);
    
    /**
     * 查询所有申请
     * 
     * @return 申请列表
     */
    List<AdminRegisterRequest> getAll();
    
    /**
     * 根据状态查询申请
     * 
     * @param status 状态：0=待审核，1=已通过，2=已拒绝
     * @return 申请列表
     */
    List<AdminRegisterRequest> getByStatus(Integer status);
    
    /**
     * 审核申请（通过）
     * 
     * @param requestId 申请ID
     * @param reviewAdminId 审核管理员ID
     * @param reviewComment 审核意见
     * @return 是否成功
     */
    boolean approveRequest(Integer requestId, Integer reviewAdminId, String reviewComment);
    
    /**
     * 审核申请（拒绝）
     * 
     * @param requestId 申请ID
     * @param reviewAdminId 审核管理员ID
     * @param reviewComment 审核意见
     * @return 是否成功
     */
    boolean rejectRequest(Integer requestId, Integer reviewAdminId, String reviewComment);
    
    /**
     * 根据ID删除申请
     * 
     * @param requestId 申请ID
     * @return 是否成功
     */
    boolean deleteById(Integer requestId);
}


