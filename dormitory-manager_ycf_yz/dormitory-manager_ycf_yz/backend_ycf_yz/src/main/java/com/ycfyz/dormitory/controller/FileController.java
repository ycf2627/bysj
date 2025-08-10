package com.ycfyz.dormitory.controller;

import com.ycfyz.dormitory.common.Result;
import com.ycfyz.dormitory.util.FileUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@Tag(name = "文件管理", description = "文件上传下载相关接口")
@RestController
@RequestMapping("/api/files")
public class FileController {

    @Autowired
    private FileUtil fileUtil;

    @Operation(summary = "上传文件", description = "上传文件到指定目录")
    @PostMapping("/upload")
    public Result<String> uploadFile(@RequestParam("file") MultipartFile file,
            @RequestParam("directory") String directory) {
        String filePath = fileUtil.uploadFile(file, directory);
        return Result.success(filePath);
    }

    @Operation(summary = "删除文件", description = "删除指定路径的文件")
    @DeleteMapping("/{filePath}")
    public Result<Void> deleteFile(@PathVariable String filePath) {
        fileUtil.deleteFile(filePath);
        return Result.success();
    }
}