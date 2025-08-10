package com.ycfyz.dormitory.controller;

import com.ycfyz.dormitory.util.FileUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.http.ResponseEntity;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class UploadController {

    @Autowired
    private FileUtil fileUtil;

    @PostMapping("/upload_ycf_yz")
    public ResponseEntity<?> uploadFile_ycf_yz(@RequestParam("file") MultipartFile file_ycf_yz,
            @RequestParam(value = "directory", required = false, defaultValue = "avatar") String directory) {
        Map<String, Object> result_ycf_yz = new HashMap<>();
        try {
            String url_ycf_yz = fileUtil.uploadFile(file_ycf_yz, directory);
            result_ycf_yz.put("code_ycf_yz", 200);
            result_ycf_yz.put("msg_ycf_yz", "上传成功");
            result_ycf_yz.put("data_ycf_yz", url_ycf_yz);
            return ResponseEntity.ok(result_ycf_yz);
        } catch (Exception e) {
            e.printStackTrace();
            result_ycf_yz.put("code_ycf_yz", 500);
            result_ycf_yz.put("msg_ycf_yz", "上传失败：" + e.getMessage());
            return ResponseEntity.internalServerError().body(result_ycf_yz);
        }
    }
}