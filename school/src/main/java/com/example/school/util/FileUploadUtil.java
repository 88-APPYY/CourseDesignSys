package com.example.school.util;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

/**
 * 文件上传工具类
 * 提供文件验证、存储、安全检查等功能
 *
 * @author System
 * @version 1.0
 */
@Slf4j
@Component
public class FileUploadUtil {

    @Value("${file.upload.root-path:./uploads}")
    private String uploadRootPath;

    @Value("${file.upload.allowed-types:pdf,doc,docx,xls,xlsx,ppt,pptx,txt,zip,rar,7z,jpg,jpeg,png,gif}")
    private String allowedTypes;

    @Value("${file.upload.max-size:50}")
    private int maxFileSizeMB;

    @Value("${file.upload.content-check.enabled:true}")
    private boolean contentCheckEnabled;

    @Value("${file.upload.generate-md5:true}")
    private boolean generateMD5;

    // 危险文件扩展名黑名单
    private static final Set<String> DANGEROUS_EXTENSIONS = new HashSet<>(Arrays.asList(
        "exe", "bat", "cmd", "com", "pif", "scr", "vbs", "js", "jar", "sh", "php", "asp", "jsp", "py", "pl"
    ));

    // 文件类型MIME映射
    private static final Set<String> ALLOWED_MIME_TYPES = new HashSet<>(Arrays.asList(
        "application/pdf",
        "application/msword",
        "application/vnd.openxmlformats-officedocument.wordprocessingml.document",
        "application/vnd.ms-excel",
        "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet",
        "application/vnd.ms-powerpoint",
        "application/vnd.openxmlformats-officedocument.presentationml.presentation",
        "text/plain",
        "application/zip",
        "application/x-rar-compressed",
        "application/x-7z-compressed",
        "image/jpeg",
        "image/png",
        "image/gif",
        "video/mp4",
        "video/avi",
        "audio/mpeg",
        "audio/wav"
    ));

    /**
     * 验证上传文件
     *
     * @param file 上传的文件
     * @return 验证结果
     */
    public FileValidationResult validateFile(MultipartFile file) {
        try {
            log.debug("开始验证文件: file={}, isEmpty={}, size={}",
                     file != null ? file.getOriginalFilename() : "null",
                     file != null ? file.isEmpty() : "N/A",
                     file != null ? file.getSize() : "N/A");

            // 基础验证
            FileValidationResult basicCheck = validateBasicFile(file);
            if (!basicCheck.isSuccess()) {
                return basicCheck;
            }

            // 扩展名验证
            String originalFilename = file.getOriginalFilename();
            FileValidationResult extensionCheck = validateFileExtension(originalFilename);
            if (!extensionCheck.isSuccess()) {
                return extensionCheck;
            }

            // 内容验证（如果启用）
            if (contentCheckEnabled) {
                FileValidationResult contentCheck = validateFileContent(file);
                if (!contentCheck.isSuccess()) {
                    return contentCheck;
                }
            }

            return FileValidationResult.success();

        } catch (Exception e) {
            log.error("文件验证过程中发生错误", e);
            return FileValidationResult.failure("文件验证失败: " + e.getMessage());
        }
    }
    
    /**
     * 基础文件验证（空值、大小）
     */
    private FileValidationResult validateBasicFile(MultipartFile file) {
        if (file == null) {
            log.warn("文件对象为null");
            return FileValidationResult.failure("文件对象为空，请重新选择文件");
        }

        if (file.isEmpty() || file.getSize() == 0) {
            log.warn("文件内容为空: 文件名={}, 大小={}字节", file.getOriginalFilename(), file.getSize());
            return FileValidationResult.failure("文件内容为空（0字节），请选择包含实际内容的文件");
        }

        long fileSizeMB = file.getSize() / (1024 * 1024);
        if (fileSizeMB > maxFileSizeMB) {
            return FileValidationResult.failure(
                String.format("文件大小超过限制，最大允许 %dMB，当前文件 %.2fMB", maxFileSizeMB, fileSizeMB)
            );
        }

        String originalFilename = file.getOriginalFilename();
        if (originalFilename == null || originalFilename.trim().isEmpty()) {
            return FileValidationResult.failure("文件名不能为空");
        }

        return FileValidationResult.success();
    }
    
    /**
     * 文件扩展名验证
     */
    private FileValidationResult validateFileExtension(String filename) {
        String extension = getFileExtension(filename);
        if (extension == null) {
            return FileValidationResult.failure("文件必须有扩展名");
        }

        extension = extension.toLowerCase();

        if (DANGEROUS_EXTENSIONS.contains(extension)) {
            log.warn("尝试上传危险文件类型: {}", extension);
            return FileValidationResult.failure("不允许上传该类型的文件");
        }

        Set<String> allowedTypeSet = new HashSet<>(Arrays.asList(allowedTypes.split(",")));
        if (!allowedTypeSet.contains(extension)) {
            return FileValidationResult.failure(
                String.format("不支持的文件类型: %s，支持的类型: %s", extension, allowedTypes)
            );
        }

        return FileValidationResult.success();
    }
    
    /**
     * 文件内容验证
     */
    private FileValidationResult validateFileContent(MultipartFile file) {
        String contentType = file.getContentType();
        if (contentType != null && !ALLOWED_MIME_TYPES.contains(contentType)) {
            log.warn("文件MIME类型不匹配: {} - {}", file.getOriginalFilename(), contentType);
            return FileValidationResult.failure("文件内容类型验证失败");
        }

        if (!isFileContentSafe(file)) {
            return FileValidationResult.failure("文件内容验证失败");
        }

        return FileValidationResult.success();
    }

    /**
     * 生成安全的文件名
     *
     * @param originalFilename 原始文件名
     * @return 安全的文件名
     */
    public String generateSafeFileName(String originalFilename) {
        String extension = getFileExtension(originalFilename);
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        String uuid = UUID.randomUUID().toString().replace("-", "");

        return String.format("%s_%s.%s", timestamp, uuid, extension);
    }

    /**
     * 生成文件存储路径
     *
     * @param teamId 小组ID
     * @param cdId 课题ID
     * @param fileName 文件名
     * @return 完整的文件存储路径
     */
    public String generateFilePath(Integer teamId, Integer cdId, String fileName) {
        String datePath = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy/MM/dd"));
        String relativePath = String.format("team_%d/cd_%d/%s/%s", teamId, cdId, datePath, fileName);

        // 确保uploadRootPath是绝对路径，避免相对路径问题
        String rootPath = Paths.get(uploadRootPath).toAbsolutePath().toString();
        Path fullPath = Paths.get(rootPath, relativePath);
        Path uploadDir = fullPath.getParent();

        try {
            if (!Files.exists(uploadDir)) {
                Files.createDirectories(uploadDir);
                log.info("创建上传目录: {}", uploadDir.toAbsolutePath());
            }
        } catch (IOException e) {
            log.error("创建上传目录失败: {}", uploadDir.toAbsolutePath(), e);
            throw new RuntimeException("无法创建上传目录: " + e.getMessage(), e);
        }

        String finalPath = fullPath.toString();
        log.debug("生成文件路径: {}", finalPath);
        return finalPath;
    }

    /**
     * 计算文件MD5值
     *
     * @param file 文件
     * @return MD5值
     */
    public String calculateMD5(MultipartFile file) {
        if (!generateMD5) {
            return null;
        }

        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            try (InputStream is = file.getInputStream()) {
                byte[] buffer = new byte[8192];
                int bytesRead;
                while ((bytesRead = is.read(buffer)) != -1) {
                    md.update(buffer, 0, bytesRead);
                }
            }

            byte[] hashBytes = md.digest();
            StringBuilder sb = new StringBuilder();
            for (byte b : hashBytes) {
                sb.append(String.format("%02x", b));
            }

            return sb.toString();
        } catch (NoSuchAlgorithmException | IOException e) {
            log.error("计算MD5失败", e);
            return null;
        }
    }

    /**
     * 检查文件内容是否安全
     *
     * @param file 文件
     * @return 是否安全
     */
    private boolean isFileContentSafe(MultipartFile file) {
        try (InputStream is = file.getInputStream()) {
            byte[] header = new byte[1024];
            int bytesRead = is.read(header);

            if (bytesRead <= 0) {
                return false;
            }

            // 检查文件头是否符合常见文件格式
            String fileSignature = bytesToHex(header, Math.min(bytesRead, 8));

            // 这里可以添加更详细的文件头检查
            // 例如检查PDF文件以%PDF开头，检查ZIP文件有PK头等

            return true;
        } catch (IOException e) {
            log.error("检查文件内容时发生错误", e);
            return false;
        }
    }

    /**
     * 字节数组转十六进制字符串
     */
    private String bytesToHex(byte[] bytes, int length) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < length; i++) {
            sb.append(String.format("%02x", bytes[i]));
        }
        return sb.toString();
    }

    /**
     * 获取文件扩展名
     *
     * @param filename 文件名
     * @return 扩展名
     */
    public String getFileExtension(String filename) {
        if (filename == null) {
            return null;
        }

        int lastDotIndex = filename.lastIndexOf('.');
        if (lastDotIndex == -1 || lastDotIndex == filename.length() - 1) {
            return null;
        }

        return filename.substring(lastDotIndex + 1);
    }

    /**
     * 删除文件
     *
     * @param filePath 文件路径
     * @return 是否删除成功
     */
    public boolean deleteFile(String filePath) {
        try {
            Path path = Paths.get(filePath);
            if (Files.exists(path)) {
                Files.delete(path);
                log.info("文件删除成功: {}", filePath);
                return true;
            } else {
                log.warn("文件不存在: {}", filePath);
                return false;
            }
        } catch (IOException e) {
            log.error("删除文件失败: {}", filePath, e);
            return false;
        }
    }

    /**
     * 获取文件大小的可读格式
     *
     * @param bytes 字节数
     * @return 可读的文件大小
     */
    public String getReadableFileSize(long bytes) {
        if (bytes < 1024) {
            return bytes + " B";
        } else if (bytes < 1024 * 1024) {
            return String.format("%.1f KB", bytes / 1024.0);
        } else if (bytes < 1024 * 1024 * 1024) {
            return String.format("%.1f MB", bytes / (1024.0 * 1024.0));
        } else {
            return String.format("%.1f GB", bytes / (1024.0 * 1024.0 * 1024.0));
        }
    }

    /**
     * 文件验证结果类
     */
    public static class FileValidationResult {
        private boolean success;
        private String message;

        private FileValidationResult(boolean success, String message) {
            this.success = success;
            this.message = message;
        }

        public static FileValidationResult success() {
            return new FileValidationResult(true, null);
        }

        public static FileValidationResult failure(String message) {
            return new FileValidationResult(false, message);
        }

        public boolean isSuccess() {
            return success;
        }

        public String getMessage() {
            return message;
        }
    }
}