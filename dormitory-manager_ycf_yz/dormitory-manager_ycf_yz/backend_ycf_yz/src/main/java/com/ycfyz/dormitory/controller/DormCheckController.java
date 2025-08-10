package com.ycfyz.dormitory.controller;

import com.ycfyz.dormitory.common.response.Result;
import com.ycfyz.dormitory.entity.DormCheck;
import com.ycfyz.dormitory.service.DormCheckService;
import com.ycfyz.dormitory.vo.DormCheckVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/dorm_checks_ycf_yz")
public class DormCheckController {

    @Autowired
    private DormCheckService dormCheckService;

    @PostMapping
    public Result<Boolean> checkin_ycf_yz(@RequestBody DormCheck dormCheck) {
        if (dormCheck.getStudent_id_ycf_yz() == null ||
                dormCheck.getLatitude_ycf_yz() == null ||
                dormCheck.getLongitude_ycf_yz() == null) {
            return Result.error(400, "参数错误");
        }
        boolean success = dormCheckService.save_ycf_yz(dormCheck);
        if (success) {
            return Result.success(true);
        } else {
            return Result.error(500, "登记失败");
        }
    }

    @GetMapping("/student/{studentId}")
    public Result<List<DormCheck>> getByStudentId_ycf_yz(@PathVariable String studentId) {
        List<DormCheck> records = dormCheckService.getByStudentId_ycf_yz(studentId);
        return Result.success(records);
    }

    @GetMapping("/dorm/{dormId}")
    public Result<List<DormCheck>> getByDormId_ycf_yz(@PathVariable Integer dormId) {
        List<DormCheck> records = dormCheckService.getByDormId_ycf_yz(dormId);
        return Result.success(records);
    }

    @GetMapping("/statistics")
    public Result<List<Map<String, Object>>> getLateRateStats() {
        List<Map<String, Object>> stats = dormCheckService.getLateRateStats();
        return Result.success(stats);
    }

    @GetMapping("/list")
    public Result<List<DormCheckVO>> listCheckin_ycf_yz() {
        return Result.success(dormCheckService.findAllCheckinVO_ycf_yz());
    }
}