package com.ycfyz.dormitory.controller;

import com.ycfyz.dormitory.common.response.Result;
import com.ycfyz.dormitory.entity.MaintenanceWorker;
import com.ycfyz.dormitory.entity.Repair;
import com.ycfyz.dormitory.service.MaintenanceWorkerService;
import com.ycfyz.dormitory.service.RepairService;
import com.ycfyz.dormitory.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/maintenance_workers_ycf_yz")
public class MaintenanceWorkerController {

    @Autowired
    private MaintenanceWorkerService maintenanceWorkerService;

    @Autowired
    private RepairService repairService;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/login_ycf_yz")
    public Result<?> login_ycf_yz(@RequestBody Map<String, String> payload) {
        String phone = payload.get("phone_ycf_yz");
        String password = payload.get("password_ycf_yz");
        if (phone == null || password == null) {
            return Result.error("电话和密码不能为空");
        }
        MaintenanceWorker worker = maintenanceWorkerService.login_ycf_yz(phone, password);
        if (worker == null) {
            return Result.error("电话或密码错误");
        }
        String token = jwtUtil.generateToken(worker.getPhone_ycf_yz(), "WORKER");
        Map<String, Object> result = new HashMap<>();
        result.put("token_ycf_yz", token);
        result.put("worker_ycf_yz", worker);
        return Result.success(result);
    }

    @GetMapping
    public Result<List<MaintenanceWorker>> getAll_ycf_yz() {
        return Result.success(maintenanceWorkerService.getAll_ycf_yz());
    }

    @GetMapping("/{id_ycf_yz}")
    public Result<MaintenanceWorker> getById_ycf_yz(@PathVariable Integer id_ycf_yz) {
        return Result.success(maintenanceWorkerService.getById_ycf_yz(id_ycf_yz));
    }

    @PostMapping
    public Result<Boolean> save_ycf_yz(@RequestBody MaintenanceWorker worker) {
        return Result.success(maintenanceWorkerService.save_ycf_yz(worker));
    }

    @PutMapping
    public Result<Boolean> update_ycf_yz(@RequestBody MaintenanceWorker worker) {
        return Result.success(maintenanceWorkerService.update_ycf_yz(worker));
    }

    @DeleteMapping("/{id_ycf_yz}")
    public Result<Boolean> deleteById_ycf_yz(@PathVariable Integer id_ycf_yz) {
        return Result.success(maintenanceWorkerService.deleteById_ycf_yz(id_ycf_yz));
    }

    @GetMapping("/available")
    public Result<List<MaintenanceWorker>> getAvailableWorkers_ycf_yz() {
        List<MaintenanceWorker> all = maintenanceWorkerService.getAll_ycf_yz();
        List<Repair> processingRepairs = repairService.getByStatus_ycf_yz("processing");
        java.util.Set<Integer> busyIds = new java.util.HashSet<>();
        for (Repair r : processingRepairs) {
            if (r.getWorker_id_ycf_yz() != null)
                busyIds.add(r.getWorker_id_ycf_yz());
        }
        List<MaintenanceWorker> available = new java.util.ArrayList<>();
        for (MaintenanceWorker w : all) {
            if (!busyIds.contains(w.getId_ycf_yz()))
                available.add(w);
        }
        return Result.success(available);
    }
}
