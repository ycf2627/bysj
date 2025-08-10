package com.ycfyz.dormitory.service;

import com.ycfyz.dormitory.dao.AdminMapper;
import com.ycfyz.dormitory.dao.StudentMapper;
import com.ycfyz.dormitory.dao.MaintenanceWorkerMapper;
import com.ycfyz.dormitory.entity.Admin;
import com.ycfyz.dormitory.entity.Student;
import com.ycfyz.dormitory.entity.MaintenanceWorker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private AdminMapper adminMapper;

    @Autowired
    private StudentMapper studentMapper;

    @Autowired
    private MaintenanceWorkerMapper maintenanceWorkerMapper;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // 先查找管理员
        Admin admin = adminMapper.findByUsername_ycf_yz(username);
        if (admin != null) {
            System.out.println("[UserDetailsService] 管理员登录: " + username + ", 密码: " + admin.getPassword_ycf_yz());
            return new User(admin.getUsername_ycf_yz(), admin.getPassword_ycf_yz(),
                    Collections.singletonList(new SimpleGrantedAuthority("ROLE_ADMIN")));
        }

        // 查找学生
        Student student = studentMapper.findByStudentId_ycf_yz(username);
        if (student != null) {
            System.out.println("[UserDetailsService] 学生登录: " + username + ", 密码: " + student.getPassword_ycf_yz());
            return new User(student.getStudent_id_ycf_yz(), student.getPassword_ycf_yz(),
                    Collections.singletonList(new SimpleGrantedAuthority("ROLE_STUDENT")));
        }

        // 查找维修工（手机号登录）
        MaintenanceWorker worker = maintenanceWorkerMapper.findByPhone_ycf_yz(username);
        if (worker != null) {
            System.out.println("[UserDetailsService] 维修工登录: " + username + ", 密码: " + worker.getPassword_ycf_yz());
            return new User(worker.getPhone_ycf_yz(), worker.getPassword_ycf_yz(),
                    Collections.singletonList(new SimpleGrantedAuthority("ROLE_WORKER")));
        }

        System.out.println("[UserDetailsService] 用户不存在: " + username);
        throw new UsernameNotFoundException("用户不存在：" + username);
    }
}