package com.example.school.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import lombok.Data;

/**
 * 应用配置类
 * 统一管理应用配置项
 * 
 * @author system
 */
@Data
@Configuration
@ConfigurationProperties(prefix = "app")
public class AppConfig {
    
    /**
     * 文件上传配置
     */
    private FileUpload fileUpload = new FileUpload();
    
    /**
     * 系统配置
     */
    private System system = new System();
    
    @Data
    public static class FileUpload {
        private String rootPath = "./uploads";
        private String urlPrefix = "/files";
        private String allowedTypes = "pdf,doc,docx,xls,xlsx,ppt,pptx,txt,zip,rar,7z,jpg,jpeg,png,gif";
        private int maxSizeMB = 50;
        private boolean contentCheckEnabled = true;
        private boolean generateMD5 = true;
    }
    
    @Data
    public static class System {
        private String name = "校园课程设计管理系统";
        private String version = "1.0.0";
        private boolean debugMode = false;
    }
}