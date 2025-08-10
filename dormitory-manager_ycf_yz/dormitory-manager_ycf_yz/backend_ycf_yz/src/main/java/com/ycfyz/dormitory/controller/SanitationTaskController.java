package com.ycfyz.dormitory.controller;

import com.ycfyz.dormitory.entity.SanitationTask;
import com.ycfyz.dormitory.service.SanitationTaskService;
import com.ycfyz.dormitory.service.impl.SanitationTaskServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/sanitation_tasks_ycf_yz")
public class SanitationTaskController {
    @Autowired
    private SanitationTaskService service;

    // 认领任务
    @PostMapping("/claim")
    public ResponseEntity<?> claimTask(@RequestBody Map<String, Object> req) {
        Map<String, Object> response = new HashMap<>();
        try {
            String studentId = (String) req.get("student_id_ycf_yz");
            Integer dormId = req.get("dorm_id_ycf_yz") != null ? (Integer) req.get("dorm_id_ycf_yz") : null;
            Integer week = com.ycfyz.dormitory.service.impl.SanitationTaskServiceImpl.getCurrentWeek();
            if (studentId == null) {
                response.put("code_ycf_yz", 400);
                response.put("msg_ycf_yz", "参数不完整");
                return ResponseEntity.badRequest().body(response);
            }
            if (dormId == null) {
                // 需要通过学生ID查宿舍ID
                response.put("code_ycf_yz", 400);
                response.put("msg_ycf_yz", "缺少宿舍ID");
                return ResponseEntity.badRequest().body(response);
            }
            boolean success = service.claimTask_ycf_yz(dormId, studentId, week);
            if (success) {
                response.put("code_ycf_yz", 200);
                response.put("msg_ycf_yz", "认领成功");
                return ResponseEntity.ok(response);
            } else {
                response.put("code_ycf_yz", 500);
                response.put("msg_ycf_yz", "认领失败");
                return ResponseEntity.internalServerError().body(response);
            }
        } catch (Exception e) {
            response.put("code_ycf_yz", 500);
            response.put("msg_ycf_yz", "服务器错误：" + e.getMessage());
            return ResponseEntity.internalServerError().body(response);
        }
    }

    // 完成登记
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody SanitationTask task) {
        Map<String, Object> response = new HashMap<>();
        try {
            if (task.getId_ycf_yz() == null || task.getStudent_id_ycf_yz() == null) {
                response.put("code_ycf_yz", 400);
                response.put("msg_ycf_yz", "参数不完整");
                return ResponseEntity.badRequest().body(response);
            }
            boolean success = service.register_ycf_yz(task);
            if (success) {
                response.put("code_ycf_yz", 200);
                response.put("msg_ycf_yz", "登记成功");
                return ResponseEntity.ok(response);
            } else {
                response.put("code_ycf_yz", 500);
                response.put("msg_ycf_yz", "登记失败");
                return ResponseEntity.internalServerError().body(response);
            }
        } catch (Exception e) {
            response.put("code_ycf_yz", 500);
            response.put("msg_ycf_yz", "服务器错误：" + e.getMessage());
            return ResponseEntity.internalServerError().body(response);
        }
    }

    // 查询当前任务
    @GetMapping("/current/{studentId}")
    public ResponseEntity<?> getCurrentTask(@PathVariable String studentId) {
        Map<String, Object> response = new HashMap<>();
        try {
            Integer week = com.ycfyz.dormitory.service.impl.SanitationTaskServiceImpl.getCurrentWeek();
            SanitationTask task = service.getCurrentByStudent_ycf_yz(studentId, week);
            response.put("code_ycf_yz", 200);
            response.put("msg_ycf_yz", "获取成功");
            response.put("data_ycf_yz", task);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("code_ycf_yz", 500);
            response.put("msg_ycf_yz", "服务器错误：" + e.getMessage());
            return ResponseEntity.internalServerError().body(response);
        }
    }

    // 查询宿舍历史
    @GetMapping("/dorm/{dormId}")
    public ResponseEntity<?> getByDormId(@PathVariable Integer dormId) {
        Map<String, Object> response = new HashMap<>();
        try {
            List<SanitationTask> list = service.getByDormId_ycf_yz(dormId);
            response.put("code_ycf_yz", 200);
            response.put("msg_ycf_yz", "获取成功");
            response.put("data_ycf_yz", list);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("code_ycf_yz", 500);
            response.put("msg_ycf_yz", "服务器错误：" + e.getMessage());
            return ResponseEntity.internalServerError().body(response);
        }
    }
}