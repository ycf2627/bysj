package com.ycfyz.dormitory.controller;

import com.ycfyz.dormitory.common.Result_ycf_yz;
import com.ycfyz.dormitory.service.StatsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/stats")
public class StatsController {

    @Autowired
    private StatsService statsService;

    @GetMapping("/late_rate_ycf_yz")
    public Result_ycf_yz<List<Map<String, Object>>> getLateRateStats() {
        return Result_ycf_yz.success(statsService.getLateRateStats());
    }

    @GetMapping("/clean_rate_ycf_yz")
    public Result_ycf_yz<List<Map<String, Object>>> getCleanRateStats() {
        return Result_ycf_yz.success(statsService.getCleanRateStats());
    }

    @GetMapping("/score_ycf_yz")
    public Result_ycf_yz<List<Map<String, Object>>> getScoreStats() {
        return Result_ycf_yz.success(statsService.getScoreStats());
    }
}