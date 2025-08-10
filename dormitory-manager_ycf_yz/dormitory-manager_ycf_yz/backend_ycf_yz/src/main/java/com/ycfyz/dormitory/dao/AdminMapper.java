package com.ycfyz.dormitory.dao;

import com.ycfyz.dormitory.entity.Admin;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface AdminMapper {
    Admin findById_ycf_yz(@Param("id_ycf_yz") Integer id_ycf_yz);

    Admin findByUsername_ycf_yz(@Param("username_ycf_yz") String username_ycf_yz);

    List<Admin> findAll_ycf_yz();

    List<Admin> findByRole_ycf_yz(@Param("role_ycf_yz") String role_ycf_yz);

    int insert_ycf_yz(Admin admin);

    int update_ycf_yz(Admin admin);

    int deleteById_ycf_yz(@Param("id_ycf_yz") Integer id_ycf_yz);

    int updateStatus_ycf_yz(@Param("id_ycf_yz") Integer id_ycf_yz,
            @Param("status_ycf_yz") String status_ycf_yz);

    int updatePassword_ycf_yz(@Param("id_ycf_yz") Integer id_ycf_yz,
            @Param("password_ycf_yz") String password_ycf_yz);
}