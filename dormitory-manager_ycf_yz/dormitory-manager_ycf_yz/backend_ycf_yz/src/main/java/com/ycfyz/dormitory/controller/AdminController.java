package com.ycfyz.dormitory.controller;

import com.ycfyz.dormitory.common.response.Result;
import com.ycfyz.dormitory.entity.Admin;
import com.ycfyz.dormitory.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admins")
public class AdminController {

    @Autowired
    private AdminService adminService;

    @GetMapping("/{id}")
    public Result<Admin> getById_ycf_yz(@PathVariable Integer id) {
        return Result.success(adminService.getById_ycf_yz(id));
    }

    @GetMapping("/username/{username}")
    public Result<Admin> getByUsername_ycf_yz(@PathVariable String username) {
        return Result.success(adminService.getByUsername_ycf_yz(username));
    }

    @GetMapping
    public Result<List<Admin>> getAll_ycf_yz() {
        return Result.success(adminService.getAll_ycf_yz());
    }

    @GetMapping("/role/{role}")
    public Result<List<Admin>> getByRole_ycf_yz(@PathVariable String role) {
        return Result.success(adminService.getByRole_ycf_yz(role));
    }

    @PostMapping
    public Result<Boolean> save_ycf_yz(@RequestBody Admin admin) {
        return Result.success(adminService.save_ycf_yz(admin));
    }

    @PutMapping
    public Result<Boolean> update_ycf_yz(@RequestBody Admin admin) {
        return Result.success(adminService.update_ycf_yz(admin));
    }

    @DeleteMapping("/{id}")
    public Result<Boolean> deleteById_ycf_yz(@PathVariable Integer id) {
        return Result.success(adminService.deleteById_ycf_yz(id));
    }

    @PutMapping("/{id}/status")
    public Result<Boolean> updateStatus_ycf_yz(@PathVariable Integer id,
            @RequestParam String status) {
        return Result.success(adminService.updateStatus_ycf_yz(id, status));
    }

    @PutMapping("/{id}/password")
    public Result<Boolean> updatePassword_ycf_yz(@PathVariable Integer id,
            @RequestParam String oldPassword,
            @RequestParam String newPassword) {
        return Result.success(adminService.updatePassword_ycf_yz(id, oldPassword, newPassword));
    }

    @PostMapping("/login")
    public Result<Map<String, Object>> login_ycf_yz(@RequestBody Admin admin) {
        if (admin.getUsername_ycf_yz() == null || admin.getPassword_ycf_yz() == null) {
            return Result.error("用户名和密码不能为空");
        }
        return Result.success(adminService.login_ycf_yz(admin.getUsername_ycf_yz()));
    }
}