package com.ycfyz.dormitory.service.impl;

import com.ycfyz.dormitory.dao.AdminMapper;
import com.ycfyz.dormitory.entity.Admin;
import com.ycfyz.dormitory.service.AdminService;
import com.ycfyz.dormitory.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class AdminServiceImpl implements AdminService {

    @Autowired
    private AdminMapper adminMapper;

    @Autowired
    private JwtUtil jwtUtil;

    @Override
    public Admin getById_ycf_yz(Integer id_ycf_yz) {
        return adminMapper.findById_ycf_yz(id_ycf_yz);
    }

    @Override
    public Admin getByUsername_ycf_yz(String username_ycf_yz) {
        return adminMapper.findByUsername_ycf_yz(username_ycf_yz);
    }

    @Override
    public List<Admin> getAll_ycf_yz() {
        return adminMapper.findAll_ycf_yz();
    }

    @Override
    public List<Admin> getByRole_ycf_yz(String role_ycf_yz) {
        return adminMapper.findByRole_ycf_yz(role_ycf_yz);
    }

    @Override
    @Transactional
    public boolean save_ycf_yz(Admin admin) {
        // 直接保存明文密码
        // 设置默认状态
        if (admin.getStatus_ycf_yz() == null) {
            admin.setStatus_ycf_yz("active");
        }
        return adminMapper.insert_ycf_yz(admin) > 0;
    }

    @Override
    @Transactional
    public boolean update_ycf_yz(Admin admin) {
        return adminMapper.update_ycf_yz(admin) > 0;
    }

    @Override
    @Transactional
    public boolean deleteById_ycf_yz(Integer id_ycf_yz) {
        return adminMapper.deleteById_ycf_yz(id_ycf_yz) > 0;
    }

    @Override
    @Transactional
    public boolean updateStatus_ycf_yz(Integer id_ycf_yz, String status_ycf_yz) {
        return adminMapper.updateStatus_ycf_yz(id_ycf_yz, status_ycf_yz) > 0;
    }

    @Override
    @Transactional
    public boolean updatePassword_ycf_yz(Integer id_ycf_yz, String oldPassword, String newPassword) {
        Admin admin = adminMapper.findById_ycf_yz(id_ycf_yz);
        if (admin == null) {
            return false;
        }
        // 明文比对
        if (!admin.getPassword_ycf_yz().equals(oldPassword)) {
            return false;
        }
        // 明文保存新密码
        return adminMapper.updatePassword_ycf_yz(id_ycf_yz, newPassword) > 0;
    }

    @Override
    public Map<String, Object> login_ycf_yz(String username_ycf_yz) {
        Map<String, Object> result = new HashMap<>();
        Admin admin = adminMapper.findByUsername_ycf_yz(username_ycf_yz);
        if (admin == null) {
            result.put("success", false);
            result.put("message", "用户名不存在");
            return result;
        }
        if (!"active".equals(admin.getStatus_ycf_yz())) {
            result.put("success", false);
            result.put("message", "账号已被禁用");
            return result;
        }
        // 生成token
        String token = jwtUtil.generateToken(admin.getUsername_ycf_yz(), admin.getRole_ycf_yz());
        result.put("success", true);
        result.put("token", token);
        result.put("admin", admin);
        return result;
    }
}