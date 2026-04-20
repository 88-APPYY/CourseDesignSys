package com.example.school.service.impl;

import com.example.school.entity.CdFileSubmit;
import com.example.school.mapper.CdFileSubmitMapper;
import com.example.school.service.CdFileSubmitService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 课程设计文件提交服务实现类（Service层）
 * 实现文件提交相关的业务逻辑操作
 * 
 * @author system
 */
@Service
public class CdFileSubmitServiceImpl implements CdFileSubmitService {
    
    @Autowired
    private CdFileSubmitMapper cdFileSubmitMapper;
    
    @Override
    public CdFileSubmit getById(Integer fileId) {
        return cdFileSubmitMapper.selectById(fileId);
    }
    
    @Override
    public List<CdFileSubmit> getAll() {
        return cdFileSubmitMapper.selectAll();
    }
    
    @Override
    public List<CdFileSubmit> getByTeamId(Integer teamId) {
        return cdFileSubmitMapper.selectByTeamId(teamId);
    }
    
    @Override
    public List<CdFileSubmit> getByCdId(Integer cdId) {
        return cdFileSubmitMapper.selectByCdId(cdId);
    }
    
    @Override
    public List<CdFileSubmit> getByCondition(Integer teamId, Integer cdId, Integer auditStatus) {
        return cdFileSubmitMapper.selectByCondition(teamId, cdId, auditStatus);
    }
    
    @Override
    public boolean submitFile(CdFileSubmit fileSubmit) {
        // 设置默认审核状态为未审核
        if (fileSubmit.getAuditStatus() == null) {
            fileSubmit.setAuditStatus(0);
        }
        return cdFileSubmitMapper.insert(fileSubmit) > 0;
    }
    
    @Override
    public boolean update(CdFileSubmit fileSubmit) {
        return cdFileSubmitMapper.update(fileSubmit) > 0;
    }
    
    @Override
    public boolean approveFile(Integer fileId, Integer auditAdminId, String auditRemark) {
        CdFileSubmit fileSubmit = cdFileSubmitMapper.selectById(fileId);
        if (fileSubmit == null) {
            return false;
        }
        fileSubmit.setAuditStatus(1); // 审核通过
        fileSubmit.setAuditAdminId(auditAdminId);
        fileSubmit.setAuditRemark(auditRemark);
        fileSubmit.setAuditTime(LocalDateTime.now());
        return cdFileSubmitMapper.update(fileSubmit) > 0;
    }
    
    @Override
    public boolean rejectFile(Integer fileId, Integer auditAdminId, String auditRemark) {
        CdFileSubmit fileSubmit = cdFileSubmitMapper.selectById(fileId);
        if (fileSubmit == null) {
            return false;
        }
        fileSubmit.setAuditStatus(2); // 审核驳回
        fileSubmit.setAuditAdminId(auditAdminId);
        fileSubmit.setAuditRemark(auditRemark);
        fileSubmit.setAuditTime(LocalDateTime.now());
        return cdFileSubmitMapper.update(fileSubmit) > 0;
    }
    
    @Override
    public boolean deleteById(Integer fileId) {
        return cdFileSubmitMapper.deleteById(fileId) > 0;
    }

    @Override
    public List<CdFileSubmit> getAll(boolean includeDeleted) {
        List<CdFileSubmit> allFiles = cdFileSubmitMapper.selectAll();
        if (includeDeleted) {
            return allFiles;
        } else {
            return allFiles.stream()
                    .filter(file -> file.getIsDeleted() == null || file.getIsDeleted() != 1)
                    .collect(Collectors.toList());
        }
    }

    @Override
    public Map<String, Object> getByConditionWithPage(Integer teamId, Integer cdId, Integer auditStatus, String keyword, Integer page, Integer size) {
        List<CdFileSubmit> allFiles = cdFileSubmitMapper.selectByCondition(teamId, cdId, auditStatus);

        // 过滤已删除的记录
        List<CdFileSubmit> filteredFiles = allFiles.stream()
                .filter(file -> file.getIsDeleted() == null || file.getIsDeleted() != 1)
                .filter(file -> keyword == null || keyword.isEmpty() ||
                        (file.getOriginalFileName() != null && file.getOriginalFileName().toLowerCase().contains(keyword.toLowerCase())) ||
                        (file.getSubmitStudentId() != null && file.getSubmitStudentId().toLowerCase().contains(keyword.toLowerCase())))
                .collect(Collectors.toList());

        // 分页处理
        int total = filteredFiles.size();
        int startIndex = (page - 1) * size;
        int endIndex = Math.min(startIndex + size, total);

        List<CdFileSubmit> pagedFiles = startIndex < total ?
                filteredFiles.subList(startIndex, endIndex) : Collections.emptyList();

        Map<String, Object> result = new HashMap<>();
        result.put("records", pagedFiles);
        result.put("total", total);
        result.put("page", page);
        result.put("size", size);
        result.put("pages", (total + size - 1) / size);

        return result;
    }

    @Override
    public boolean submitFileWithVersion(CdFileSubmit fileSubmit) {
        // 设置默认值
        if (fileSubmit.getAuditStatus() == null) {
            fileSubmit.setAuditStatus(0);
        }
        if (fileSubmit.getVersion() == null) {
            fileSubmit.setVersion(1);
        }
        if (fileSubmit.getDownloadCount() == null) {
            fileSubmit.setDownloadCount(0);
        }
        if (fileSubmit.getIsDeleted() == null) {
            fileSubmit.setIsDeleted(0);
        }

        return cdFileSubmitMapper.insert(fileSubmit) > 0;
    }

    @Override
    public boolean requestModify(Integer fileId, Integer auditAdminId, String auditRemark) {
        CdFileSubmit fileSubmit = cdFileSubmitMapper.selectById(fileId);
        if (fileSubmit == null) {
            return false;
        }
        fileSubmit.setAuditStatus(3); // 需要修改
        fileSubmit.setAuditAdminId(auditAdminId);
        fileSubmit.setAuditRemark(auditRemark);
        fileSubmit.setAuditTime(LocalDateTime.now());
        return cdFileSubmitMapper.update(fileSubmit) > 0;
    }

    @Override
    public boolean softDelete(Integer fileId, Integer deleteAdminId) {
        CdFileSubmit fileSubmit = cdFileSubmitMapper.selectById(fileId);
        if (fileSubmit == null) {
            return false;
        }
        fileSubmit.setIsDeleted(1);
        fileSubmit.setDeleteTime(LocalDateTime.now());
        fileSubmit.setDeleteAdminId(deleteAdminId);
        return cdFileSubmitMapper.update(fileSubmit) > 0;
    }

    @Override
    public Map<String, Object> batchDelete(List<Integer> fileIds, Integer deleteAdminId) {
        Map<String, Object> result = new HashMap<>();
        List<Integer> successIds = new ArrayList<>();
        List<String> failedIds = new ArrayList<>();

        for (Integer fileId : fileIds) {
            if (softDelete(fileId, deleteAdminId)) {
                successIds.add(fileId);
            } else {
                failedIds.add(fileId.toString());
            }
        }

        result.put("success", successIds.size());
        result.put("failed", failedIds.size());
        result.put("successIds", successIds);
        result.put("failedIds", failedIds);
        result.put("message", String.format("批量删除完成：成功 %d 个，失败 %d 个", successIds.size(), failedIds.size()));

        return result;
    }

    @Override
    public Map<String, Object> batchAudit(List<Integer> fileIds, Integer auditStatus, Integer auditAdminId, String auditRemark) {
        Map<String, Object> result = new HashMap<>();
        List<Integer> successIds = new ArrayList<>();
        List<String> failedIds = new ArrayList<>();

        for (Integer fileId : fileIds) {
            CdFileSubmit fileSubmit = cdFileSubmitMapper.selectById(fileId);
            if (fileSubmit != null) {
                fileSubmit.setAuditStatus(auditStatus);
                fileSubmit.setAuditAdminId(auditAdminId);
                fileSubmit.setAuditRemark(auditRemark);
                fileSubmit.setAuditTime(LocalDateTime.now());

                if (cdFileSubmitMapper.update(fileSubmit) > 0) {
                    successIds.add(fileId);
                } else {
                    failedIds.add(fileId.toString());
                }
            } else {
                failedIds.add(fileId.toString());
            }
        }

        result.put("success", successIds.size());
        result.put("failed", failedIds.size());
        result.put("successIds", successIds);
        result.put("failedIds", failedIds);
        result.put("message", String.format("批量审核完成：成功 %d 个，失败 %d 个", successIds.size(), failedIds.size()));

        return result;
    }

    @Override
    public boolean incrementDownloadCount(Integer fileId) {
        CdFileSubmit fileSubmit = cdFileSubmitMapper.selectById(fileId);
        if (fileSubmit == null) {
            return false;
        }
        fileSubmit.setDownloadCount((fileSubmit.getDownloadCount() == null ? 0 : fileSubmit.getDownloadCount()) + 1);
        return cdFileSubmitMapper.update(fileSubmit) > 0;
    }

    @Override
    public boolean isDuplicateMd5(String fileMd5, Integer excludeFileId) {
        List<CdFileSubmit> allFiles = cdFileSubmitMapper.selectAll();
        return allFiles.stream()
                .filter(file -> file.getIsDeleted() == null || file.getIsDeleted() != 1)
                .filter(file -> fileMd5.equals(file.getFileMd5()))
                .filter(file -> excludeFileId == null || !excludeFileId.equals(file.getFileId()))
                .findFirst()
                .isPresent();
    }

    @Override
    public List<CdFileSubmit> getVersionHistory(Integer teamId, Integer cdId) {
        List<CdFileSubmit> teamFiles = cdFileSubmitMapper.selectByTeamId(teamId);
        return teamFiles.stream()
                .filter(file -> cdId.equals(file.getCdId()))
                .filter(file -> file.getIsDeleted() == null || file.getIsDeleted() != 1)
                .sorted(Comparator.comparing(CdFileSubmit::getVersion, Comparator.nullsLast(Integer::compareTo)).reversed())
                .collect(Collectors.toList());
    }

    @Override
    public CdFileSubmit getLatestVersion(Integer teamId, Integer cdId) {
        List<CdFileSubmit> versionHistory = getVersionHistory(teamId, cdId);
        return versionHistory.isEmpty() ? null : versionHistory.get(0);
    }

    @Override
    public boolean restoreToVersion(Integer fileId, Integer operatorAdminId) {
        CdFileSubmit targetFile = cdFileSubmitMapper.selectById(fileId);
        if (targetFile == null) {
            return false;
        }

        // 创建新版本记录
        CdFileSubmit newVersion = new CdFileSubmit();
        newVersion.setTeamId(targetFile.getTeamId());
        newVersion.setCdId(targetFile.getCdId());
        newVersion.setFileName(targetFile.getFileName());
        newVersion.setOriginalFileName(targetFile.getOriginalFileName() + "_restored");
        newVersion.setFilePath(targetFile.getFilePath());
        newVersion.setFileSize(targetFile.getFileSize());
        newVersion.setFileType(targetFile.getFileType());
        newVersion.setFileExtension(targetFile.getFileExtension());
        newVersion.setFileMd5(targetFile.getFileMd5());
        newVersion.setSubmitStudentId(targetFile.getSubmitStudentId());
        newVersion.setSubmitTime(LocalDateTime.now());
        newVersion.setAuditStatus(0); // 恢复后需要重新审核
        newVersion.setDownloadCount(0);
        newVersion.setVersion((targetFile.getVersion() == null ? 1 : targetFile.getVersion()) + 1);
        newVersion.setParentFileId(targetFile.getFileId());
        newVersion.setIsDeleted(0);

        return cdFileSubmitMapper.insert(newVersion) > 0;
    }

    @Override
    public Map<String, Object> getFileStatistics() {
        List<CdFileSubmit> allFiles = cdFileSubmitMapper.selectAll();
        Map<String, Object> statistics = new HashMap<>();

        long totalCount = allFiles.size();
        long pendingCount = allFiles.stream().filter(file -> file.getAuditStatus() != null && file.getAuditStatus() == 0).count();
        long approvedCount = allFiles.stream().filter(file -> file.getAuditStatus() != null && file.getAuditStatus() == 1).count();
        long rejectedCount = allFiles.stream().filter(file -> file.getAuditStatus() != null && file.getAuditStatus() == 2).count();
        long modifyCount = allFiles.stream().filter(file -> file.getAuditStatus() != null && file.getAuditStatus() == 3).count();
        long deletedCount = allFiles.stream().filter(file -> file.getIsDeleted() != null && file.getIsDeleted() == 1).count();

        statistics.put("total", totalCount);
        statistics.put("pending", pendingCount);
        statistics.put("approved", approvedCount);
        statistics.put("rejected", rejectedCount);
        statistics.put("needModify", modifyCount);
        statistics.put("deleted", deletedCount);
        statistics.put("active", totalCount - deletedCount);

        return statistics;
    }

    @Override
    public Map<String, Object> getTeamFileStatistics(Integer teamId) {
        List<CdFileSubmit> teamFiles = cdFileSubmitMapper.selectByTeamId(teamId);
        Map<String, Object> statistics = new HashMap<>();

        long totalCount = teamFiles.size();
        long pendingCount = teamFiles.stream().filter(file -> file.getAuditStatus() != null && file.getAuditStatus() == 0).count();
        long approvedCount = teamFiles.stream().filter(file -> file.getAuditStatus() != null && file.getAuditStatus() == 1).count();
        long rejectedCount = teamFiles.stream().filter(file -> file.getAuditStatus() != null && file.getAuditStatus() == 2).count();
        long modifyCount = teamFiles.stream().filter(file -> file.getAuditStatus() != null && file.getAuditStatus() == 3).count();

        statistics.put("teamId", teamId);
        statistics.put("total", totalCount);
        statistics.put("pending", pendingCount);
        statistics.put("approved", approvedCount);
        statistics.put("rejected", rejectedCount);
        statistics.put("needModify", modifyCount);

        return statistics;
    }

    @Override
    public Map<String, Object> getCourseFileStatistics(Integer cdId) {
        List<CdFileSubmit> courseFiles = cdFileSubmitMapper.selectByCdId(cdId);
        Map<String, Object> statistics = new HashMap<>();

        long totalCount = courseFiles.size();
        long pendingCount = courseFiles.stream().filter(file -> file.getAuditStatus() != null && file.getAuditStatus() == 0).count();
        long approvedCount = courseFiles.stream().filter(file -> file.getAuditStatus() != null && file.getAuditStatus() == 1).count();
        long rejectedCount = courseFiles.stream().filter(file -> file.getAuditStatus() != null && file.getAuditStatus() == 2).count();
        long modifyCount = courseFiles.stream().filter(file -> file.getAuditStatus() != null && file.getAuditStatus() == 3).count();

        statistics.put("cdId", cdId);
        statistics.put("total", totalCount);
        statistics.put("pending", pendingCount);
        statistics.put("approved", approvedCount);
        statistics.put("rejected", rejectedCount);
        statistics.put("needModify", modifyCount);

        return statistics;
    }

    @Override
    public Map<String, Object> cleanupOldFiles(int daysBefore) {
        List<CdFileSubmit> allFiles = cdFileSubmitMapper.selectAll();
        LocalDateTime cutoffDate = LocalDateTime.now().minusDays(daysBefore);

        int deletedCount = 0;
        int keptCount = 0;

        for (CdFileSubmit file : allFiles) {
            if (file.getSubmitTime() != null && file.getSubmitTime().isBefore(cutoffDate)) {
                if (file.getIsDeleted() == null || file.getIsDeleted() != 1) {
                    // 软删除旧文件
                    file.setIsDeleted(1);
                    file.setDeleteTime(LocalDateTime.now());
                    cdFileSubmitMapper.update(file);
                    deletedCount++;
                }
            } else {
                keptCount++;
            }
        }

        Map<String, Object> result = new HashMap<>();
        result.put("deleted", deletedCount);
        result.put("kept", keptCount);
        result.put("total", allFiles.size());
        result.put("message", String.format("清理完成：删除了 %d 个超过 %d 天的文件，保留了 %d 个文件", deletedCount, daysBefore, keptCount));

        return result;
    }

    @Override
    public int getPendingAuditCount() {
        List<CdFileSubmit> allFiles = cdFileSubmitMapper.selectAll();
        return (int) allFiles.stream()
                .filter(file -> file.getIsDeleted() == null || file.getIsDeleted() != 1)
                .filter(file -> file.getAuditStatus() != null && file.getAuditStatus() == 0)
                .count();
    }

    @Override
    public List<Map<String, Object>> getUpcomingDeadlines(int daysBefore) {
        // 由于当前实体中没有截止日期字段，这里返回空列表
        // 实际项目中需要根据具体的业务逻辑来计算即将到期的提交任务
        return new ArrayList<>();
    }
}


