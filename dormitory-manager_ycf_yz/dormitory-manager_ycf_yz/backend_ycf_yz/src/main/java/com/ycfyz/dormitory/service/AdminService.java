package com.ycfyz.dormitory.service;

import com.ycfyz.dormitory.entity.Admin;
import java.util.List;
import java.util.Map;

public interface AdminService {
    Admin getById_ycf_yz(Integer id_ycf_yz);

    Admin getByUsername_ycf_yz(String username_ycf_yz);

    List<Admin> getAll_ycf_yz();

    List<Admin> getByRole_ycf_yz(String role_ycf_yz);

    boolean save_ycf_yz(Admin admin);

    boolean update_ycf_yz(Admin admin);

    boolean deleteById_ycf_yz(Integer id_ycf_yz);

    boolean updateStatus_ycf_yz(Integer id_ycf_yz, String status_ycf_yz);

    boolean updatePassword_ycf_yz(Integer id_ycf_yz, String oldPassword, String newPassword);

    Map<String, Object> login_ycf_yz(String username_ycf_yz);
}