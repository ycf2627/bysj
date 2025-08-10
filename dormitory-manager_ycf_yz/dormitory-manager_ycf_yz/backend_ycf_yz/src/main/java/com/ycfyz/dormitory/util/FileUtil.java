package com.ycfyz.dormitory.util;

import com.ycfyz.dormitory.exception.BusinessException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Component
public class FileUtil {

    @Value("${file.upload.path}")
    private String uploadPath;

    public String uploadFile(MultipartFile file, String directory) {
        try {
            // 健壮拼接目录，自动递归创建
            String dirPath = uploadPath;
            if (!dirPath.endsWith(File.separator)) dirPath += File.separator;
            if (directory != null && !directory.isEmpty()) {
                dirPath += directory;
                if (!dirPath.endsWith(File.separator)) dirPath += File.separator;
            }
            File dir = new File(dirPath);
            if (!dir.exists() && !dir.mkdirs()) {
                throw new IOException("无法创建目录：" + dirPath);
            }

            // 生成安全文件名
            String originalFilename = file.getOriginalFilename();
            if (originalFilename == null || !originalFilename.contains(".")) {
                throw new BusinessException("文件名无效");
            }
            String extension = originalFilename.substring(originalFilename.lastIndexOf("."));
            if (extension.length() > 10) {
                throw new BusinessException("文件后缀过长");
            }
            String filename = UUID.randomUUID().toString() + extension;

            // 保存文件
            Path filePath = Paths.get(dirPath, filename);
            Files.copy(file.getInputStream(), filePath);

            // 返回文件访问路径（统一用/分隔）
            String relativePath = (directory == null ? "" : directory + "/") + filename;
            return "/uploads/" + relativePath.replace("\\", "/");
        } catch (Exception e) {
            throw new BusinessException("文件上传失败：" + e.getMessage());
        }
    }

    public void deleteFile(String filePath) {
        try {
            String fullPath = uploadPath + filePath.replace("/uploads/", "");
            Path path = Paths.get(fullPath);
            Files.deleteIfExists(path);
        } catch (IOException e) {
            throw new BusinessException("文件删除失败：" + e.getMessage());
        }
    }
}