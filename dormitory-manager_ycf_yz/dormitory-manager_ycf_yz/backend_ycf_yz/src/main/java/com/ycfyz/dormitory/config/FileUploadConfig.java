package com.ycfyz.dormitory.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class FileUploadConfig implements WebMvcConfigurer {

    @Value("${file.upload.path}")
    private String uploadPath;

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        String path = uploadPath;
        // 保证路径以/结尾，兼容Windows和Linux
        if (!path.endsWith("/") && !path.endsWith("\\")) {
            path = path + "/";
        }
        // 统一分隔符为/
        path = path.replace("\\", "/");
        registry.addResourceHandler("/uploads/**")
                .addResourceLocations("file:" + path);
    }
}