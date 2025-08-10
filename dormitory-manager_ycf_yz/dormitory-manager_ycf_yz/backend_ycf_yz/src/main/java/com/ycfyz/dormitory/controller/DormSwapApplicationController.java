package com.ycfyz.dormitory.controller;

import com.ycfyz.dormitory.common.response.Result;
import com.ycfyz.dormitory.entity.Dorm;
import com.ycfyz.dormitory.entity.DormSwapApplication;
import com.ycfyz.dormitory.entity.DormSwapApplicationVO;
import com.ycfyz.dormitory.service.DormSwapApplicationService;
import com.ycfyz.dormitory.service.StudentService;
import com.ycfyz.dormitory.service.DormService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/dorm_swap_applications_ycf_yz")
public class DormSwapApplicationController {
    @Autowired
    private DormSwapApplicationService service;
    @Autowired
    private StudentService studentService;
    @Autowired
    private DormService dormService;

    @PostMapping
    public Result<Boolean> create_ycf_yz(@RequestBody DormSwapApplication application) {
        if (application.getStudent_id_ycf_yz() == null ||
                application.getCurrent_dorm_id_ycf_yz() == null ||
                application.getTarget_dorm_id_ycf_yz() == null ||
                application.getReason_ycf_yz() == null) {
            return Result.error("申请信息不完整");
        }
        // 校验是否有待审核的调宿申请
        List<DormSwapApplicationVO> list = service.getByStudentId_ycf_yz(application.getStudent_id_ycf_yz().toString());
        if (list != null && list.stream().anyMatch(a -> "pending".equals(a.getStatus_ycf_yz()))) {
            return Result.error("有待审核的调宿申请，不能重复提交");
        }

        // Check target dorm occupancy
        Dorm targetDorm = dormService.getById_ycf_yz(application.getTarget_dorm_id_ycf_yz());
        if (targetDorm == null) {
            return Result.error("目标宿舍不存在");
        }
        // Check if the target dorm is full based on its capacity
        if (targetDorm.getOccupied_ycf_yz() >= targetDorm.getCapacity_ycf_yz()) {
            return Result.error("目标宿舍已满，无法调宿");
        }

        return Result.success(service.save_ycf_yz(application));
    }

    @GetMapping("/student/{studentId_ycf_yz}")
    public Result<List<DormSwapApplicationVO>> getByStudentId_ycf_yz(@PathVariable String studentId_ycf_yz) {
        return Result.success(service.getByStudentId_ycf_yz(studentId_ycf_yz));
    }

    @GetMapping("/{id_ycf_yz}")
    public Result<DormSwapApplication> getById_ycf_yz(@PathVariable Integer id_ycf_yz) {
        return Result.success(service.getById_ycf_yz(id_ycf_yz));
    }

    @GetMapping
    public Result<List<DormSwapApplication>> getAll_ycf_yz() {
        return Result.success(service.getAll_ycf_yz());
    }

    @PutMapping("/{id_ycf_yz}/status")
    public Result<Boolean> updateStatus_ycf_yz(@PathVariable Integer id_ycf_yz,
            @RequestBody java.util.Map<String, Object> body) {
        DormSwapApplication application = service.getById_ycf_yz(id_ycf_yz);
        if (application == null) {
            return Result.error("申请不存在");
        }
        String status_ycf_yz = (String) body.get("status_ycf_yz");
        String comment_ycf_yz = body.get("comment_ycf_yz") != null ? body.get("comment_ycf_yz").toString() : null;
        application.setStatus_ycf_yz(status_ycf_yz);
        if (comment_ycf_yz != null) {
            application.setComment_ycf_yz(comment_ycf_yz);
        }
        if ("approved".equals(status_ycf_yz)) {
            studentService.updateDormId_ycf_yz(application.getStudent_id_ycf_yz(),
                    application.getTarget_dorm_id_ycf_yz());
        }
        return Result.success(service.update_ycf_yz(application));
    }
}