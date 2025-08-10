package com.ycfyz.dormitory.controller;

import com.ycfyz.dormitory.common.Result;
import com.ycfyz.dormitory.entity.Admin;
import com.ycfyz.dormitory.entity.Student;
import com.ycfyz.dormitory.service.AdminService;
import com.ycfyz.dormitory.service.StudentService;
import com.ycfyz.dormitory.util.JwtUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@Tag(name = "认证管理", description = "用户认证相关接口")
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private AdminService adminService;

    @Autowired
    private StudentService studentService;

    @Operation(summary = "管理员登录", description = "管理员账号登录接口")
    @PostMapping("/admin/login")
    public Result<Map<String, Object>> adminLogin(@RequestBody Admin admin) {
        Admin found = adminService.getByUsername_ycf_yz(admin.getUsername_ycf_yz());
        if (found == null) {
            return Result.error(401, "管理员账号不存在");
        }
        // 验证密码
        if (!found.getPassword_ycf_yz().equals(admin.getPassword_ycf_yz())) {
            return Result.error(401, "密码错误");
        }
        // 生成token
        String token = jwtUtil.generateToken(found.getUsername_ycf_yz(), found.getRole_ycf_yz());
        Map<String, Object> result = new HashMap<>();
        result.put("token", token);
        result.put("userInfo", found);
        return Result.success(result);
    }

    @Operation(summary = "学生登录", description = "学生账号登录接口")
    @PostMapping("/student/login")
    public Result<Map<String, Object>> studentLogin(@RequestBody Student student) {
        if (student.getStudent_id_ycf_yz() == null) {
            return Result.error(400, "学号不能为空");
        }
        Map<String, Object> result = studentService.login_ycf_yz(student.getStudent_id_ycf_yz(), null);
        if ((Integer) result.get("code_ycf_yz") == 200) {
            return Result.success(result);
        } else {
            return Result.error(400, (String) result.get("msg_ycf_yz"));
        }
    }
}