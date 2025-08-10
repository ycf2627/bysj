package com.ycfyz.dormitory.controller;

import com.ycfyz.dormitory.common.Result;
import com.ycfyz.dormitory.entity.Admin;
import com.ycfyz.dormitory.entity.Student;
import com.ycfyz.dormitory.service.AdminService;
import com.ycfyz.dormitory.service.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.util.DigestUtils;
import org.springframework.web.bind.annotation.*;

@Tag(name = "注册管理", description = "用户注册相关接口")
@RestController
@RequestMapping("/api/register")
public class RegisterController {

    @Autowired
    private AdminService adminService;

    @Autowired
    private StudentService studentService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Operation(summary = "管理员注册", description = "注册新的管理员账号")
    @PostMapping("/admin")
    public Result<Admin> registerAdmin(@RequestBody Admin admin) {
        // 检查用户名是否已存在
        if (adminService.getByUsername_ycf_yz(admin.getUsername_ycf_yz()) != null) {
            return Result.error(400, "用户名已存在");
        }
        // 直接保存明文密码
        admin.setRole_ycf_yz("admin");
        // 保存管理员信息
        adminService.save_ycf_yz(admin);
        return Result.success(admin);
    }

    @Operation(summary = "学生注册", description = "注册新的学生账号")
    @PostMapping("/student")
    public Result<Student> registerStudent(@RequestBody Student student) {
        // 检查学号是否已存在
        if (studentService.getByStudentId_ycf_yz(student.getStudent_id_ycf_yz()) != null) {
            return Result.error(400, "学号已存在");
        }

        // 直接保存明文密码
        // 设置状态
        student.setStatus_ycf_yz("在校");

        // 保存学生信息
        studentService.save_ycf_yz(student);
        return Result.success(student);
    }
}