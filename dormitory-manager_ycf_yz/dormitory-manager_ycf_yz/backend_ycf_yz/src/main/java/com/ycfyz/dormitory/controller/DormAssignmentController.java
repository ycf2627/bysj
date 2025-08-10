package com.ycfyz.dormitory.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ycfyz.dormitory.common.Result;
import com.ycfyz.dormitory.entity.DormAssignment;
import com.ycfyz.dormitory.service.DormAssignmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/assignment")
public class DormAssignmentController {

    @Autowired
    private DormAssignmentService dormAssignmentService;

    @GetMapping("/list")
    public Result<IPage<DormAssignment>> getAssignmentList(
            @RequestParam(defaultValue = "1") Integer current,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(required = false) String keyword) {
        Page<DormAssignment> page = new Page<>(current, size);
        return Result.success(dormAssignmentService.getAssignmentList(page, keyword));
    }

    @PostMapping
    public Result<Boolean> assignDorm(@RequestBody DormAssignment assignment) {
        return Result.success(dormAssignmentService.assignDorm(assignment));
    }

    @PutMapping("/{id}")
    public Result<Boolean> updateAssignment(@PathVariable Integer id, @RequestBody DormAssignment assignment) {
        assignment.setId_ycf_yz(id);
        return Result.success(dormAssignmentService.updateAssignment(assignment));
    }

    @DeleteMapping("/{id}")
    public Result<Boolean> deleteAssignment(@PathVariable Integer id) {
        return Result.success(dormAssignmentService.deleteAssignment(id));
    }
}