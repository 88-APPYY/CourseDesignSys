package com.example.school.service;

import com.example.school.entity.CdFileSubmit;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * 课程设计文件提交服务接口（Service层）
 * 提供文件提交相关的业务逻辑操作
 *
 * @author system
 */
public interface CdFileSubmitService {

    /**
     * 根据ID查询文件提交记录
     *
     * @param fileId 文件ID
     * @return 文件提交记录
     */
    CdFileSubmit getById(Integer fileId);

    /**
     * 查询所有文件提交记录（仅未删除的）
     *
     * @return 文件提交记录列表
     */
    List<CdFileSubmit> getAll();

    /**
     * 查询所有文件提交记录（包括已删除的）
     *
     * @param includeDeleted 是否包含已删除记录
     * @return 文件提交记录列表
     */
    List<CdFileSubmit> getAll(boolean includeDeleted);

    /**
     * 根据小组ID查询文件提交记录
     *
     * @param teamId 小组ID
     * @return 文件提交记录列表
     */
    List<CdFileSubmit> getByTeamId(Integer teamId);

    /**
     * 根据课题ID查询文件提交记录
     *
     * @param cdId 课题ID
     * @return 文件提交记录列表
     */
    List<CdFileSubmit> getByCdId(Integer cdId);

    /**
     * 根据条件查询文件提交记录
     *
     * @param teamId 小组ID（可选）
     * @param cdId 课题ID（可选）
     * @param auditStatus 审核状态（可选）
     * @return 文件提交记录列表
     */
    List<CdFileSubmit> getByCondition(Integer teamId, Integer cdId, Integer auditStatus);

    /**
     * 分页查询文件提交记录
     *
     * @param teamId 小组ID（可选）
     * @param cdId 课题ID（可选）
     * @param auditStatus 审核状态（可选）
     * @param keyword 关键词搜索（可选）
     * @param page 页码（从1开始）
     * @param size 每页大小
     * @return 分页结果
     */
    Map<String, Object> getByConditionWithPage(Integer teamId, Integer cdId, Integer auditStatus, String keyword, Integer page, Integer size);

    /**
     * 提交文件
     *
     * @param fileSubmit 文件提交记录
     * @return 是否成功
     */
    boolean submitFile(CdFileSubmit fileSubmit);

    /**
     * 提交文件（带版本控制）
     *
     * @param fileSubmit 文件提交记录
     * @return 是否成功
     */
    boolean submitFileWithVersion(CdFileSubmit fileSubmit);

    /**
     * 更新文件提交记录
     *
     * @param fileSubmit 文件提交记录
     * @return 是否成功
     */
    boolean update(CdFileSubmit fileSubmit);

    /**
     * 审核文件（通过）
     *
     * @param fileId 文件ID
     * @param auditAdminId 审核管理员ID
     * @param auditRemark 审核意见
     * @return 是否成功
     */
    boolean approveFile(Integer fileId, Integer auditAdminId, String auditRemark);

    /**
     * 审核文件（驳回）
     *
     * @param fileId 文件ID
     * @param auditAdminId 审核管理员ID
     * @param auditRemark 审核意见
     * @return 是否成功
     */
    boolean rejectFile(Integer fileId, Integer auditAdminId, String auditRemark);

    /**
     * 标记文件需要修改
     *
     * @param fileId 文件ID
     * @param auditAdminId 审核管理员ID
     * @param auditRemark 审核意见
     * @return 是否成功
     */
    boolean requestModify(Integer fileId, Integer auditAdminId, String auditRemark);

    /**
     * 软删除文件提交记录
     *
     * @param fileId 文件ID
     * @param deleteAdminId 删除管理员ID
     * @return 是否成功
     */
    boolean softDelete(Integer fileId, Integer deleteAdminId);

    /**
     * 根据ID彻底删除文件提交记录
     *
     * @param fileId 文件ID
     * @return 是否成功
     */
    boolean deleteById(Integer fileId);

    /**
     * 批量删除文件提交记录
     *
     * @param fileIds 文件ID列表
     * @param deleteAdminId 删除管理员ID
     * @return 删除结果
     */
    Map<String, Object> batchDelete(List<Integer> fileIds, Integer deleteAdminId);

    /**
     * 批量审核文件
     *
     * @param fileIds 文件ID列表
     * @param auditStatus 审核状态
     * @param auditAdminId 审核管理员ID
     * @param auditRemark 审核意见
     * @return 审核结果
     */
    Map<String, Object> batchAudit(List<Integer> fileIds, Integer auditStatus, Integer auditAdminId, String auditRemark);

    /**
     * 增加文件下载次数
     *
     * @param fileId 文件ID
     * @return 是否成功
     */
    boolean incrementDownloadCount(Integer fileId);

    /**
     * 检查文件MD5是否重复
     *
     * @param fileMd5 文件MD5值
     * @param excludeFileId 排除的文件ID（用于更新检查）
     * @return 是否存在重复
     */
    boolean isDuplicateMd5(String fileMd5, Integer excludeFileId);

    /**
     * 获取文件的版本历史
     *
     * @param teamId 小组ID
     * @param cdId 课题ID
     * @return 版本历史列表
     */
    List<CdFileSubmit> getVersionHistory(Integer teamId, Integer cdId);

    /**
     * 获取文件的最新版本
     *
     * @param teamId 小组ID
     * @param cdId 课题ID
     * @return 最新版本的文件记录
     */
    CdFileSubmit getLatestVersion(Integer teamId, Integer cdId);

    /**
     * 恢复文件到指定版本
     *
     * @param fileId 要恢复的文件ID
     * @param operatorAdminId 操作管理员ID
     * @return 是否成功
     */
    boolean restoreToVersion(Integer fileId, Integer operatorAdminId);

    /**
     * 获取文件统计信息
     *
     * @return 统计信息
     */
    Map<String, Object> getFileStatistics();

    /**
     * 获取小组文件统计信息
     *
     * @param teamId 小组ID
     * @return 小组统计信息
     */
    Map<String, Object> getTeamFileStatistics(Integer teamId);

    /**
     * 获取课题文件统计信息
     *
     * @param cdId 课题ID
     * @return 课题统计信息
     */
    Map<String, Object> getCourseFileStatistics(Integer cdId);

    /**
     * 清理过期或无效的文件记录
     *
     * @param daysBefore 删除多少天前的记录
     * @return 清理结果
     */
    Map<String, Object> cleanupOldFiles(int daysBefore);

    /**
     * 获取待审核的文件数量
     *
     * @return 待审核文件数量
     */
    int getPendingAuditCount();

    /**
     * 获取即将到期的提交任务
     *
     * @param daysBefore 多少天内到期
     * @return 到期任务列表
     */
    List<Map<String, Object>> getUpcomingDeadlines(int daysBefore);
}


