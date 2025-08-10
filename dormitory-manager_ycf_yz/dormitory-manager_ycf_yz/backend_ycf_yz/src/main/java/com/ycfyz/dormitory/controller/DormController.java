package com.ycfyz.dormitory.controller;

import com.ycfyz.dormitory.common.response.Result;
import com.ycfyz.dormitory.entity.Dorm;
import com.ycfyz.dormitory.service.DormService;
import com.ycfyz.dormitory.service.FeeBillService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/dorms")
public class DormController {

    @Autowired
    private DormService dormService;

    @Autowired
    private FeeBillService feeBillService;

    @GetMapping("/{id}")
    public Result<Dorm> getById_ycf_yz(@PathVariable Integer id) {
        return Result.success(dormService.getById_ycf_yz(id));
    }

    @GetMapping
    public Result<List<Dorm>> getAll_ycf_yz() {
        return Result.success(dormService.getAll_ycf_yz());
    }

    @GetMapping("/building/{building}")
    public Result<List<Dorm>> getByBuilding_ycf_yz(@PathVariable String building) {
        return Result.success(dormService.getByBuilding_ycf_yz(building));
    }

    @GetMapping("/floor")
    public Result<List<Dorm>> getByFloor_ycf_yz(@RequestParam String building,
            @RequestParam Integer floor) {
        return Result.success(dormService.getByFloor_ycf_yz(building, floor));
    }

    @PostMapping
    public Result<Boolean> save_ycf_yz(@RequestBody Dorm dorm) {
        return Result.success(dormService.save_ycf_yz(dorm));
    }

    @PutMapping
    public Result<Boolean> update_ycf_yz(@RequestBody Dorm dorm) {
        return Result.success(dormService.update_ycf_yz(dorm));
    }

    @DeleteMapping("/{id}")
    public Result<Boolean> deleteById_ycf_yz(@PathVariable Integer id) {
        return Result.success(dormService.deleteById_ycf_yz(id));
    }

    @PutMapping("/{id}/status")
    public Result<Boolean> updateStatus_ycf_yz(@PathVariable Integer id,
            @RequestParam String status) {
        return Result.success(dormService.updateStatus_ycf_yz(id, status));
    }

    @GetMapping("/available")
    public Result<List<Dorm>> getAvailable_ycf_yz() {
        return Result.success(dormService.getAvailable_ycf_yz());
    }

    @GetMapping("/live_ycf_yz")
    public Result<List<Dorm>> getLiveDorms_ycf_yz() {
        return Result.success(dormService.getLiveDorms_ycf_yz());
    }

    @GetMapping("/statistics")
    public Result<List<Map<String, Object>>> getDormStatistics_ycf_yz() {
        List<Map<String, Object>> stats = dormService.getDormStatistics_ycf_yz();
        return Result.success(stats);
    }

    @GetMapping("/buildings_ycf_yz")
    public Result<List<String>> getAllBuildings_ycf_yz() {
        List<String> buildings = dormService.getAllBuildings_ycf_yz();
        return Result.success(buildings);
    }

    @PostMapping("/buildings_ycf_yz")
    public Result<Boolean> createBuilding_ycf_yz(@RequestParam String building_ycf_yz) {
        // 插入一条新宿舍记录，仅设置building_ycf_yz，其他字段用默认值
        boolean success = dormService.createBuilding_ycf_yz(building_ycf_yz);
        return Result.success(success);
    }

    @GetMapping("/{id}/balance_ycf_yz")
    public Result<Double> getBalance_ycf_yz(@PathVariable Integer id) {
        return Result.success(dormService.getBalance_ycf_yz(id));
    }

    @PostMapping("/{id}/recharge_ycf_yz")
    public Result<Boolean> recharge_ycf_yz(@PathVariable Integer id, @RequestParam Double amount_ycf_yz,
            @RequestParam Integer student_id_ycf_yz) {
        boolean ok = dormService.recharge_ycf_yz(id, amount_ycf_yz, student_id_ycf_yz);
        if (ok) {
            // 充值后自动补扣未结清账单
            if (feeBillService instanceof com.ycfyz.dormitory.service.impl.FeeBillServiceImpl) {
                ((com.ycfyz.dormitory.service.impl.FeeBillServiceImpl) feeBillService)
                        .autoSettlePendingBills_ycf_yz(id);
            }
        }
        return Result.success(ok);
    }

    @GetMapping("/{id}/recharge_stats_ycf_yz")
    public Result<List<Map<String, Object>>> getDormRechargeStats_ycf_yz(@PathVariable Integer id) {
        return Result.success(dormService.getDormRechargeStats_ycf_yz(id));
    }

    @GetMapping("/{id}/recharge_records_ycf_yz")
    public Result<List<Map<String, Object>>> getRechargeRecords_ycf_yz(@PathVariable Integer id) {
        return Result.success(dormService.getRechargeRecords_ycf_yz(id));
    }
}