package com.ycfyz.dormitory.controller;

import com.ycfyz.dormitory.common.response.Result;
import com.ycfyz.dormitory.entity.DormQuitApplication;
import com.ycfyz.dormitory.entity.DormQuitApplicationVO;
import com.ycfyz.dormitory.service.DormQuitApplicationService;
import com.ycfyz.dormitory.service.StudentService;
import com.ycfyz.dormitory.service.DormService;
import com.ycfyz.dormitory.service.DormAssignmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/dorm_quit_applications_ycf_yz")
public class DormQuitApplicationController {
    @Autowired
    private DormQuitApplicationService service;
    @Autowired
    private StudentService studentService;
    @Autowired
    private DormService dormService;
    @Autowired
    private DormAssignmentService dormAssignmentService;

    @PostMapping
    public Result<Boolean> create_ycf_yz(@RequestBody DormQuitApplication application) {
        if (application.getStudent_id_ycf_yz() == null ||
                application.getDorm_id_ycf_yz() == null ||
                application.getReason_ycf_yz() == null) {
            return Result.error("申请信息不完整");
        }
        // 校验是否有待审核的退宿申请
        List<DormQuitApplication> list = service.getByStudentId_ycf_yz(application.getStudent_id_ycf_yz().toString());
        if (list != null && list.stream().anyMatch(a -> "pending".equals(a.getStatus_ycf_yz()))) {
            return Result.error("有待审核的退宿申请，不能重复提交");
        }
        return Result.success(service.save_ycf_yz(application));
    }

    @GetMapping("/student/{studentId_ycf_yz}")
    public Result<List<DormQuitApplication>> getByStudentId_ycf_yz(@PathVariable String studentId_ycf_yz) {
        return Result.success(service.getByStudentId_ycf_yz(studentId_ycf_yz));
    }

    @GetMapping("/{id_ycf_yz}")
    public Result<DormQuitApplication> getById_ycf_yz(@PathVariable Integer id_ycf_yz) {
        return Result.success(service.getById_ycf_yz(id_ycf_yz));
    }

    @GetMapping
    public Result<List<DormQuitApplication>> getAll_ycf_yz() {
        return Result.success(service.getAll_ycf_yz());
    }

    @PutMapping("/{id_ycf_yz}/status")
    public Result<Boolean> updateStatus_ycf_yz(@PathVariable Integer id_ycf_yz,
            @RequestBody java.util.Map<String, Object> body) {
        DormQuitApplication application = service.getById_ycf_yz(id_ycf_yz);
        if (application == null) {
            return Result.error("申请不存在");
        }
        String status_ycf_yz = (String) body.get("status_ycf_yz");
        String comment_ycf_yz = body.get("comment_ycf_yz") != null ? body.get("comment_ycf_yz").toString() : null;
        application.setStatus_ycf_yz(status_ycf_yz);
        if (comment_ycf_yz != null) {
            application.setComment_ycf_yz(comment_ycf_yz);
        }

        // 如果批准退宿申请，执行相关处理
        if ("approved".equals(status_ycf_yz)) {
            try {
                // 1. 更新学生住宿状态（设置为未住宿）
                studentService.updateDormId_ycf_yz(Integer.parseInt(application.getStudent_id_ycf_yz()), null);

                // 2. 更新宿舍状态为可用
                dormService.updateStatus_ycf_yz(application.getDorm_id_ycf_yz(), "available");

                // 3. 删除学生的宿舍分配记录
                dormAssignmentService.deleteByStudentId_ycf_yz(application.getStudent_id_ycf_yz());

                // 4. 记录处理时间
                application.setHandled_at_ycf_yz(java.time.LocalDateTime.now());
            } catch (Exception e) {
                return Result.error("处理退宿申请失败：" + e.getMessage());
            }
        }

        return Result.success(service.update_ycf_yz(application));
    }

    @GetMapping("/vo")
    public Result<List<DormQuitApplicationVO>> getAllWithStudentDorm_ycf_yz() {
        return Result.success(service.getAllWithStudentDorm_ycf_yz());
    }
}