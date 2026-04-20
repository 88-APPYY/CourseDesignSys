package com.example.school.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import jakarta.annotation.PostConstruct;
import java.io.File;
import java.nio.file.Paths;

/**
 * 文件存储配置类
 * 配置文件上传和访问路径
 *
 * @author System
 * @version 1.0
 */
@Configuration
public class FileStorageConfig implements WebMvcConfigurer {

    @Value("${file.upload.root-path:./uploads}")
    private String uploadRootPath;

    @Value("${file.access.url-prefix:/files}")
    private String urlPrefix;

    @PostConstruct
    public void init() {
        // 确保uploadRootPath是绝对路径
        String absoluteRootPath = Paths.get(uploadRootPath).toAbsolutePath().toString();

        // 确保上传目录存在
        File uploadDir = new File(absoluteRootPath);
        if (!uploadDir.exists()) {
            boolean created = uploadDir.mkdirs();
            if (created) {
                System.out.println("创建文件上传目录: " + uploadDir.getAbsolutePath());
            }
        }

        System.out.println("文件上传配置:");
        System.out.println("  配置路径: " + uploadRootPath);
        System.out.println("  绝对路径: " + absoluteRootPath);
        System.out.println("  访问前缀: " + urlPrefix);
    }

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // 配置文件访问路径
        String absolutePath = Paths.get(uploadRootPath).toAbsolutePath().toString();

        registry.addResourceHandler(urlPrefix + "/**")
                .addResourceLocations("file:" + absolutePath + File.separator)
                .setCachePeriod(3600) // 缓存1小时
                .resourceChain(true);
    }
}