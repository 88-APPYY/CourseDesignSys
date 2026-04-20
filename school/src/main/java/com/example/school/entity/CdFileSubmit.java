package com.example.school.entity;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 课程设计文件提交记录实体类
 * 对应数据库表：cd_file_submit
 *
 * @author system
 */
@Data
public class CdFileSubmit {
    /**
     * 文件提交记录ID（主键，自增）
     */
    private Integer fileId;

    /**
     * 小组ID（外键）
     */
    private Integer teamId;

    /**
     * 课题ID（外键）
     */
    private Integer cdId;

    /**
     * 文件名（生成的安全文件名）
     */
    private String fileName;

    /**
     * 原始文件名
     */
    private String originalFileName;

    /**
     * 文件存储路径
     */
    private String filePath;

    /**
     * 文件大小（MB）
     */
    private BigDecimal fileSize;

    /**
     * 文件类型（如pdf、doc）
     */
    private String fileType;

    /**
     * 文件扩展名
     */
    private String fileExtension;

    /**
     * 文件MD5值（用于去重和完整性验证）
     */
    private String fileMd5;

    /**
     * 提交学生学号
     */
    private String submitStudentId;

    /**
     * 提交时间
     */
    private LocalDateTime submitTime;

    /**
     * 审核管理员ID（外键）
     */
    private Integer auditAdminId;

    /**
     * 审核状态：0=未审核，1=审核通过，2=审核驳回，3=需要修改
     */
    private Integer auditStatus;

    /**
     * 审核意见
     */
    private String auditRemark;

    /**
     * 审核时间
     */
    private LocalDateTime auditTime;

    /**
     * 下载次数
     */
    private Integer downloadCount;

    /**
     * 文件版本
     */
    private Integer version;

    /**
     * 父文件ID（用于版本控制）
     */
    private Integer parentFileId;

    /**
     * 是否已删除：0=未删除，1=已删除
     */
    private Integer isDeleted;

    /**
     * 删除时间
     */
    private LocalDateTime deleteTime;

    /**
     * 删除管理员ID
     */
    private Integer deleteAdminId;

    // === 关联查询字段（非数据库字段） ===

    /**
     * 小组名称
     */
    private String teamName;

    /**
     * 课题名称
     */
    private String cdName;

    /**
     * 审核管理员姓名
     */
    private String auditAdminName;

    /**
     * 提交学生姓名
     */
    private String submitStudentName;

    /**
     * 文件访问URL（计算字段）
     */
    private String fileAccessUrl;

    /**
     * 审核状态显示文本
     */
    private String auditStatusText;

    /**
     * 文件大小显示文本
     */
    private String fileSizeDisplay;

    /**
     * 获取审核状态文本
     */
    public String getAuditStatusText() {
        if (auditStatus == null) {
            return "未知";
        }
        switch (auditStatus) {
            case 0:
                return "待审核";
            case 1:
                return "审核通过";
            case 2:
                return "审核驳回";
            case 3:
                return "需要修改";
            default:
                return "未知状态";
        }
    }

    /**
     * 获取文件大小显示文本
     */
    public String getFileSizeDisplay() {
        if (fileSize == null) {
            return "未知";
        }

        double size = fileSize.doubleValue();
        if (size < 1) {
            return String.format("%.0f KB", size * 1024);
        } else if (size < 1024) {
            return String.format("%.1f MB", size);
        } else {
            return String.format("%.1f GB", size / 1024);
        }
    }

    /**
     * 检查文件是否已删除
     */
    public boolean isDeleted() {
        return isDeleted != null && isDeleted == 1;
    }

    /**
     * 检查是否可以修改
     */
    public boolean canModify() {
        return !isDeleted() && (auditStatus == null || auditStatus == 0 || auditStatus == 2 || auditStatus == 3);
    }

    /**
     * 检查是否可以下载
     */
    public boolean canDownload() {
        return !isDeleted() && (auditStatus == null || auditStatus == 1);
    }
}


