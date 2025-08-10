package com.ycfyz.dormitory.controller;

import com.ycfyz.dormitory.common.response.Result;
import com.ycfyz.dormitory.entity.Repair;
import com.ycfyz.dormitory.entity.OperationLog;
import com.ycfyz.dormitory.service.RepairService;
import com.ycfyz.dormitory.service.OperationLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/repairs_ycf_yz")
public class RepairController {
    @Autowired
    private RepairService service;

    @Autowired
    private OperationLogService operationLogService;

    @GetMapping("/student/{studentId_ycf_yz}")
    public Result<List<Repair>> getByStudentId_ycf_yz(@PathVariable Integer studentId_ycf_yz) {
        return Result.success(service.getByStudentId_ycf_yz(studentId_ycf_yz));
    }

    @GetMapping("/dorm/{dormId_ycf_yz}")
    public Result<List<Repair>> getByDormId_ycf_yz(@PathVariable Integer dormId_ycf_yz) {
        return Result.success(service.getByDormId_ycf_yz(dormId_ycf_yz));
    }

    @PostMapping
    public Result<Boolean> save_ycf_yz(@RequestBody Repair repair) {
        if (repair == null) {
            return Result.error("参数不能为空");
        }
        return Result.success(service.save_ycf_yz(repair));
    }

    @PutMapping("/{id_ycf_yz}")
    public Result<Boolean> update_ycf_yz(@PathVariable Integer id_ycf_yz, @RequestBody Repair repair) {
        if (repair == null) {
            return Result.error("参数不能为空");
        }
        repair.setId_ycf_yz(id_ycf_yz);
        boolean result = service.update_ycf_yz(repair);
        // 写入操作日志
        try {
            String adminId = SecurityContextHolder.getContext().getAuthentication().getName();
            OperationLog log = new OperationLog();
            log.setOperator_id_ycf_yz(Integer.parseInt(adminId));
            log.setOperation_type_ycf_yz("处理报修单");
            log.setOperation_content_ycf_yz("报修单ID:" + id_ycf_yz + ", 备注:"
                    + (repair.getRemark_ycf_yz() != null ? repair.getRemark_ycf_yz() : ""));
            log.setCreated_at_ycf_yz(new java.util.Date());
            operationLogService.save_ycf_yz(log);
        } catch (Exception e) {
            // 日志失败不影响主流程
        }
        return Result.success(result);
    }

    @PutMapping("/assign/{id_ycf_yz}")
    public Result<Boolean> assignWorkerAndPriority_ycf_yz(@PathVariable Integer id_ycf_yz,
            @RequestBody Map<String, Object> payload) {
        Integer workerId = (Integer) payload.get("worker_id_ycf_yz");
        String priority = (String) payload.get("priority_ycf_yz");
        if (workerId == null || priority == null) {
            return Result.error("worker_id_ycf_yz和priority_ycf_yz不能为空");
        }
        Repair repair = service.getById_ycf_yz(id_ycf_yz);
        if (repair == null) {
            return Result.error("未找到该报修记录");
        }
        repair.setWorker_id_ycf_yz(workerId);
        repair.setPriority_ycf_yz(priority);
        repair.setStatus_ycf_yz("assigned");
        boolean result = service.update_ycf_yz(repair);
        return Result.success(result);
    }

    @DeleteMapping("/{id_ycf_yz}")
    public Result<Boolean> deleteById_ycf_yz(@PathVariable Integer id_ycf_yz) {
        return Result.success(service.deleteById_ycf_yz(id_ycf_yz));
    }

    // 临时接口：根据ID更新图片路径
    @PutMapping("/update-image")
    public Result<?> updateRepairImage_ycf_yz(@RequestBody Map<String, Object> payload) {
        Integer id_ycf_yz = (Integer) payload.get("id_ycf_yz");
        String image_path_ycf_yz = (String) payload.get("image_path_ycf_yz");

        if (id_ycf_yz == null || image_path_ycf_yz == null) {
            return Result.error("参数不完整：id_ycf_yz 和 image_path_ycf_yz 不能为空");
        }

        Repair repair = service.getById_ycf_yz(id_ycf_yz);
        if (repair == null) {
            return Result.error("未找到该报修记录");
        }

        repair.setImage_path_ycf_yz(image_path_ycf_yz);
        boolean success = service.update_ycf_yz(repair);
        if (success) {
            return Result.success("图片路径更新成功");
        } else {
            return Result.error("图片路径更新失败");
        }
    }

    @GetMapping
    public Result<List<Repair>> getAll_ycf_yz() {
        return Result.success(service.getAll_ycf_yz());
    }
}