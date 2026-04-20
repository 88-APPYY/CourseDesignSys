package com.example.school.controller;

import com.example.school.common.ApiResponse;
import com.example.school.common.BaseController;
import com.example.school.entity.CdFileSubmit;
import com.example.school.entity.SysAdmin;
import com.example.school.service.CdFileSubmitService;
import com.example.school.util.FileUploadUtil;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * 课程设计文件提交管理控制器
 * 处理文件提交相关的请求
 *
 * @author system
 */
@Slf4j
@Controller
@RequestMapping("/admin/file-submit")
public class CdFileSubmitController extends BaseController {

    @Autowired
    private CdFileSubmitService cdFileSubmitService;

    @Autowired
    private FileUploadUtil fileUploadUtil;

    @Value("${file.access.url-prefix:/files}")
    private String fileAccessUrlPrefix;
    
    /**
     * 文件提交列表页面
     */
    @GetMapping("/list")
    public String list(@RequestParam(required = false) Integer teamId,
                      @RequestParam(required = false) Integer cdId,
                      @RequestParam(required = false) Integer auditStatus,
                      @RequestParam(defaultValue = "1") Integer pageNum,
                      @RequestParam(defaultValue = "10") Integer pageSize,
                      HttpSession session,
                      Model model) {
        String loginCheck = requireLogin(session);
        if (loginCheck != null) {
            return loginCheck;
        }
        
        PageHelper.startPage(pageNum, pageSize);
        List<CdFileSubmit> files = cdFileSubmitService.getByCondition(teamId, cdId, auditStatus);
        PageInfo<CdFileSubmit> pageInfo = new PageInfo<>(files);
        
        model.addAttribute("pageInfo", pageInfo);
        model.addAttribute("files", files);
        model.addAttribute("teamId", teamId);
        model.addAttribute("cdId", cdId);
        model.addAttribute("auditStatus", auditStatus);
        return "admin/file-submit-list";
    }
    
    /**
     * 文件详情页面
     */
    @GetMapping("/detail")
    public String detail(@RequestParam Integer fileId,
                        HttpSession session,
                        Model model) {
        String loginCheck = requireLogin(session);
        if (loginCheck != null) {
            return loginCheck;
        }
        
        SysAdmin admin = getLoginAdmin(session);
        CdFileSubmit fileSubmit = cdFileSubmitService.getById(fileId);
        model.addAttribute("fileSubmit", fileSubmit);
        model.addAttribute("currentAdminId", admin.getId());
        return "admin/file-submit-detail";
    }
    
    /**
     * 文件上传页面
     */
    @GetMapping("/upload")
    public String uploadPage(@RequestParam(required = false) Integer teamId,
                            @RequestParam(required = false) Integer cdId,
                            HttpSession session, 
                            Model model) {
        String loginCheck = requireLogin(session);
        if (loginCheck != null) {
            return loginCheck;
        }
        
        model.addAttribute("teamId", teamId);
        model.addAttribute("cdId", cdId);
        return "admin/file-submit-upload";
    }
    
    @PostMapping("/upload")
    @ResponseBody
    public ApiResponse<Void> upload(@RequestParam Integer teamId,
                                   @RequestParam Integer cdId,
                                   @RequestParam("file") MultipartFile file,
                                   HttpSession session) {
        if (!isLoggedIn(session)) {
            return ApiResponse.unauthorized();
        }

        if (file == null || file.isEmpty()) {
            return ApiResponse.error("请选择文件");
        }

        try {
            CdFileSubmit fileSubmit = createFileSubmit(teamId, cdId, file);
            String filePath = fileUploadUtil.generateFilePath(teamId, cdId, file.getOriginalFilename());
            file.transferTo(Paths.get(filePath));
            fileSubmit.setFilePath(filePath);

            boolean success = cdFileSubmitService.submitFile(fileSubmit);
            return success ? 
                ApiResponse.success("上传成功") : 
                ApiResponse.error("保存失败");

        } catch (Exception e) {
            log.error("文件上传失败", e);
            return ApiResponse.error("上传失败: " + e.getMessage());
        }
    }
    
    /**
     * 创建文件提交记录
     */
    private CdFileSubmit createFileSubmit(Integer teamId, Integer cdId, MultipartFile file) {
        CdFileSubmit fileSubmit = new CdFileSubmit();
        fileSubmit.setTeamId(teamId);
        fileSubmit.setCdId(cdId);
        fileSubmit.setFileName(file.getOriginalFilename());
        fileSubmit.setOriginalFileName(file.getOriginalFilename());
        fileSubmit.setFileSize(BigDecimal.valueOf(file.getSize() / 1024.0 / 1024.0));
        fileSubmit.setFileType(getFileExtension(file.getOriginalFilename()));
        fileSubmit.setAuditStatus(0);
        fileSubmit.setSubmitTime(LocalDateTime.now());
        return fileSubmit;
    }

    private String getFileExtension(String filename) {
        if (filename == null || !filename.contains(".")) {
            return "";
        }
        return filename.substring(filename.lastIndexOf(".") + 1).toLowerCase();
    }



    @PostMapping("/upload-batch")
    @ResponseBody
    public ApiResponse<String> uploadBatch(@RequestParam Integer teamId,
                                          @RequestParam Integer cdId,
                                          @RequestParam("files") MultipartFile[] files,
                                          HttpSession session) {
        if (!isLoggedIn(session)) {
            return ApiResponse.unauthorized();
        }

        if (files == null || files.length == 0) {
            return ApiResponse.error("请选择文件");
        }

        int successCount = 0;
        for (MultipartFile file : files) {
            if (file.isEmpty()) continue;
            
            try {
                CdFileSubmit fileSubmit = createFileSubmit(teamId, cdId, file);
                String filePath = fileUploadUtil.generateFilePath(teamId, cdId, file.getOriginalFilename());
                file.transferTo(Paths.get(filePath));
                fileSubmit.setFilePath(filePath);

                if (cdFileSubmitService.submitFile(fileSubmit)) {
                    successCount++;
                }
            } catch (Exception e) {
                log.error("批量上传失败: {}", file.getOriginalFilename(), e);
            }
        }

        String message = "成功上传 " + successCount + " 个文件";
        return successCount > 0 ? 
            ApiResponse.success(message) : 
            ApiResponse.error("上传失败");
    }
    
    @PostMapping("/approve")
    @ResponseBody
    public ApiResponse<Void> approve(@RequestParam Integer fileId,
                                    @RequestParam(required = false) String auditRemark,
                                    HttpSession session) {
        return handleAuditAction(fileId, auditRemark, session, 
            (id, adminId, remark) -> cdFileSubmitService.approveFile(id, adminId, remark),
            "审核通过", "审核失败");
    }

    @PostMapping("/reject")
    @ResponseBody
    public ApiResponse<Void> reject(@RequestParam Integer fileId,
                                   @RequestParam(required = false) String auditRemark,
                                   HttpSession session) {
        return handleAuditAction(fileId, auditRemark, session,
            (id, adminId, remark) -> cdFileSubmitService.rejectFile(id, adminId, remark),
            "审核驳回", "操作失败");
    }

    @PostMapping("/request-modify")
    @ResponseBody
    public ApiResponse<Void> requestModify(@RequestParam Integer fileId,
                                          @RequestParam(required = false) String auditRemark,
                                          HttpSession session) {
        return handleAuditAction(fileId, auditRemark, session,
            (id, adminId, remark) -> cdFileSubmitService.requestModify(id, adminId, remark),
            "已标记需要修改", "操作失败");
    }
    
    /**
     * 处理审核操作的通用方法
     */
    private ApiResponse<Void> handleAuditAction(Integer fileId, String auditRemark, HttpSession session,
                                               AuditAction action, String successMsg, String failMsg) {
        if (!isLoggedIn(session)) {
            return ApiResponse.unauthorized();
        }

        try {
            SysAdmin admin = getLoginAdmin(session);
            boolean success = action.execute(fileId, admin.getId(), auditRemark);
            return success ? 
                ApiResponse.success(successMsg) : 
                ApiResponse.error(failMsg);
        } catch (Exception e) {
            log.error("审核操作失败: fileId={}", fileId, e);
            return ApiResponse.error("操作失败");
        }
    }
    
    @FunctionalInterface
    private interface AuditAction {
        boolean execute(Integer fileId, Integer adminId, String remark);
    }

    /**
     * 删除文件（软删除）
     */
    @PostMapping("/delete")
    @ResponseBody
    public ResponseEntity<ApiResponse<Void>> delete(@RequestParam Integer fileId, HttpSession session) {
        if (!isLoggedIn(session)) {
            return ResponseEntity.status(401).body(ApiResponse.unauthorized());
        }

        try {
            SysAdmin admin = getLoginAdmin(session);
            CdFileSubmit fileSubmit = cdFileSubmitService.getById(fileId);
            
            if (fileSubmit == null) {
                return ResponseEntity.status(404).body(ApiResponse.notFound());
            }

            boolean success = cdFileSubmitService.softDelete(fileId, admin.getId());
            if (success) {
                log.info("文件删除成功: 文件ID={}, 原始文件名={}, 删除管理员ID={}",
                        fileId, fileSubmit.getOriginalFileName(), admin.getId());
                return ResponseEntity.ok(ApiResponse.success("文件删除成功"));
            } else {
                return ResponseEntity.badRequest().body(ApiResponse.error("删除失败"));
            }
        } catch (Exception e) {
            log.error("删除文件失败: 文件ID={}", fileId, e);
            return ResponseEntity.status(500).body(ApiResponse.error("删除失败，请稍后重试"));
        }
    }

    /**
     * 下载文件（优化版本）
     */
    @GetMapping("/download")
    public ResponseEntity<Resource> download(@RequestParam Integer fileId, HttpSession session) {
        if (!isLoggedIn(session)) {
            log.warn("未登录用户尝试下载文件: 文件ID={}", fileId);
            return ResponseEntity.status(401).build();
        }
        
        SysAdmin admin = getLoginAdmin(session);

        try {
            // 获取文件信息
            CdFileSubmit fileSubmit = cdFileSubmitService.getById(fileId);
            if (fileSubmit == null) {
                log.warn("文件不存在: 文件ID={}", fileId);
                return ResponseEntity.notFound().build();
            }

            // 检查文件是否可下载
            if (!fileSubmit.canDownload()) {
                log.warn("文件不可下载: 文件ID={}, 审核状态={}", fileId, fileSubmit.getAuditStatus());
                return ResponseEntity.badRequest().build();
            }

            // 检查文件是否存在
            Path filePath = Paths.get(fileSubmit.getFilePath());
            Resource resource = new UrlResource(filePath.toUri());

            if (!resource.exists() || !resource.isReadable()) {
                log.warn("文件不存在或不可读: 文件路径={}", fileSubmit.getFilePath());
                return ResponseEntity.notFound().build();
            }

            // 更新下载次数
            cdFileSubmitService.incrementDownloadCount(fileId);

            // 设置响应头
            String contentType = "application/octet-stream";
            String originalFileName = fileSubmit.getOriginalFileName();

            try {
                contentType = Files.probeContentType(filePath);
            } catch (IOException e) {
                log.debug("无法确定文件类型，使用默认类型: {}", filePath);
            }

            log.info("文件下载: 文件ID={}, 文件名={}, 下载管理员ID={}",
                    fileId, originalFileName, admin.getId());

            return ResponseEntity.ok()
                    .contentType(MediaType.parseMediaType(contentType))
                    .header(HttpHeaders.CONTENT_DISPOSITION,
                            "attachment; filename=\"" + originalFileName + "\"")
                    .body(resource);

        } catch (Exception e) {
            log.error("下载文件异常: 文件ID={}, 错误={}", fileId, e.getMessage(), e);
            return ResponseEntity.internalServerError().build();
        }
    }

    /**
     * 预览文件（仅支持图片和PDF）
     */
    @GetMapping("/preview")
    public ResponseEntity<Resource> preview(@RequestParam Integer fileId, HttpSession session) {
        if (!isLoggedIn(session)) {
            return ResponseEntity.status(401).build();
        }

        try {
            CdFileSubmit fileSubmit = cdFileSubmitService.getById(fileId);
            if (fileSubmit == null || !fileSubmit.canDownload()) {
                return ResponseEntity.notFound().build();
            }

            // 只允许预览特定文件类型
            String fileType = fileSubmit.getFileExtension().toLowerCase();
            if (!fileType.equals("pdf") && !fileType.equals("jpg") &&
                !fileType.equals("jpeg") && !fileType.equals("png") && !fileType.equals("gif")) {
                return ResponseEntity.badRequest().build();
            }

            Path filePath = Paths.get(fileSubmit.getFilePath());
            Resource resource = new UrlResource(filePath.toUri());

            if (!resource.exists() || !resource.isReadable()) {
                return ResponseEntity.notFound().build();
            }

            String contentType = Files.probeContentType(filePath);
            if (contentType == null) {
                contentType = "application/octet-stream";
            }

            // 内联显示，不下载
            return ResponseEntity.ok()
                    .contentType(MediaType.parseMediaType(contentType))
                    .header(HttpHeaders.CONTENT_DISPOSITION, "inline")
                    .body(resource);

        } catch (Exception e) {
            log.error("预览文件异常: 文件ID={}, 错误={}", fileId, e.getMessage(), e);
            return ResponseEntity.internalServerError().build();
        }
    }

    /**
     * 获取文件统计信息
     */
    @GetMapping("/statistics")
    @ResponseBody
    public ResponseEntity<ApiResponse<Map<String, Object>>> getStatistics(HttpSession session) {
        if (!isLoggedIn(session)) {
            return ResponseEntity.status(401).body(ApiResponse.unauthorized());
        }

        try {
            Map<String, Object> statistics = cdFileSubmitService.getFileStatistics();
            return ResponseEntity.ok(ApiResponse.success(statistics));
        } catch (Exception e) {
            log.error("获取文件统计信息失败", e);
            return ResponseEntity.status(500).body(ApiResponse.error("获取统计信息失败"));
        }
    }
}

