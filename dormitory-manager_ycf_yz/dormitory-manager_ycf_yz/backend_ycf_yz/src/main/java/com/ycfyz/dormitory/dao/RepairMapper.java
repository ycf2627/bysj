package com.ycfyz.dormitory.dao;

import com.ycfyz.dormitory.entity.Repair;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface RepairMapper {
        Repair findById_ycf_yz(@Param("id_ycf_yz") Integer id_ycf_yz);

        List<Repair> findAll_ycf_yz();

        List<Repair> findByDormId_ycf_yz(@Param("dorm_id_ycf_yz") Integer dorm_id_ycf_yz);

        List<Repair> findByStudentId_ycf_yz(@Param("student_id_ycf_yz") Integer student_id_ycf_yz);

        List<Repair> findByStatus_ycf_yz(@Param("status_ycf_yz") String status_ycf_yz);

        List<Repair> findByType_ycf_yz(@Param("repair_type_ycf_yz") String repair_type_ycf_yz);

        int insert_ycf_yz(Repair repair);

        int update_ycf_yz(Repair repair);

        int deleteById_ycf_yz(@Param("id_ycf_yz") Integer id_ycf_yz);

        int updateStatus_ycf_yz(@Param("id_ycf_yz") Integer id_ycf_yz,
                        @Param("status_ycf_yz") String status_ycf_yz);

        int updateRepairman_ycf_yz(@Param("id_ycf_yz") Integer id_ycf_yz,
                        @Param("worker_id_ycf_yz") Integer worker_id_ycf_yz);
}