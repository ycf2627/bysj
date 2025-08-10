package com.ycfyz.dormitory.service;

import com.ycfyz.dormitory.entity.Repair;
import java.util.List;

public interface RepairService {
    Repair getById_ycf_yz(Integer id_ycf_yz);

    List<Repair> getAll_ycf_yz();

    List<Repair> getByDormId_ycf_yz(Integer dormId_ycf_yz);

    List<Repair> getByStudentId_ycf_yz(Integer student_id_ycf_yz);

    List<Repair> getByStatus_ycf_yz(String status_ycf_yz);

    List<Repair> getByType_ycf_yz(String type_ycf_yz);

    boolean save_ycf_yz(Repair repair);

    boolean update_ycf_yz(Repair repair);

    boolean deleteById_ycf_yz(Integer id_ycf_yz);

    boolean updateStatus_ycf_yz(Integer id_ycf_yz, String status_ycf_yz);

    boolean updateRepairman_ycf_yz(Integer id_ycf_yz, Integer worker_id_ycf_yz);
}