package com.ycfyz.dormitory.service.impl;

import com.ycfyz.dormitory.dao.DormMapper;
import com.ycfyz.dormitory.entity.Dorm;
import com.ycfyz.dormitory.service.DormService;
import com.ycfyz.dormitory.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Service
public class DormServiceImpl implements DormService {

    @Autowired
    private DormMapper dormMapper;

    @Autowired
    private StudentService studentService;

    @Override
    public Dorm getById_ycf_yz(Integer id_ycf_yz) {
        return dormMapper.findById_ycf_yz(id_ycf_yz);
    }

    @Override
    public List<Dorm> getAll_ycf_yz() {
        return dormMapper.findAll_ycf_yz();
    }

    @Override
    public List<Dorm> getByBuilding_ycf_yz(String building_ycf_yz) {
        return dormMapper.findByBuilding_ycf_yz(building_ycf_yz);
    }

    @Override
    public List<Dorm> getByFloor_ycf_yz(String building_ycf_yz, Integer floor_ycf_yz) {
        return dormMapper.findByFloor_ycf_yz(building_ycf_yz, floor_ycf_yz);
    }

    @Override
    @Transactional
    public boolean save_ycf_yz(Dorm dorm) {
        return dormMapper.insert_ycf_yz(dorm) > 0;
    }

    @Override
    @Transactional
    public boolean update_ycf_yz(Dorm dorm) {
        return dormMapper.update_ycf_yz(dorm) > 0;
    }

    @Override
    @Transactional
    public boolean deleteById_ycf_yz(Integer id_ycf_yz) {
        return dormMapper.deleteById_ycf_yz(id_ycf_yz) > 0;
    }

    @Override
    @Transactional
    public boolean updateStatus_ycf_yz(Integer id_ycf_yz, String status_ycf_yz) {
        return dormMapper.updateStatus_ycf_yz(id_ycf_yz, status_ycf_yz) > 0;
    }

    @Override
    public List<Dorm> getAvailable_ycf_yz() {
        return dormMapper.findAvailable_ycf_yz();
    }

    @Override
    public List<Dorm> getLiveDorms_ycf_yz() {
        return dormMapper.findLiveDorms_ycf_yz();
    }

    @Override
    public List<Map<String, Object>> getDormStatistics_ycf_yz() {
        // 统计每个宿舍的入住人数
        // 假设 dormMapper.getDormStatistics_ycf_yz() 已实现统计SQL
        return dormMapper.getDormStatistics_ycf_yz();
    }

    @Override
    public List<String> getAllBuildings_ycf_yz() {
        return dormMapper.getAllBuildings_ycf_yz();
    }

    @Override
    public boolean createBuilding_ycf_yz(String building_ycf_yz) {
        // 插入一条新宿舍记录，仅设置building_ycf_yz，其他字段用默认值
        Dorm dorm = new Dorm();
        dorm.setBuilding_ycf_yz(building_ycf_yz);
        dorm.setRoom_ycf_yz("");
        dorm.setCapacity_ycf_yz(0);
        dorm.setFloor_ycf_yz(1);
        dorm.setType_ycf_yz("");
        dorm.setStatus_ycf_yz("available");
        return dormMapper.insert_ycf_yz(dorm) > 0;
    }

    @Override
    public Double getBalance_ycf_yz(Integer id_ycf_yz) {
        return dormMapper.getBalance_ycf_yz(id_ycf_yz);
    }

    @Override
    @Transactional
    public boolean updateBalance_ycf_yz(Integer id_ycf_yz, Double balance_ycf_yz) {
        return dormMapper.updateBalance_ycf_yz(id_ycf_yz, balance_ycf_yz) > 0;
    }

    @Override
    @Transactional
    public boolean recharge_ycf_yz(Integer id_ycf_yz, Double amount_ycf_yz, Integer student_id_ycf_yz) {
        // 自动查主键
        Integer realStudentId = student_id_ycf_yz;
        if (student_id_ycf_yz != null) {
            // 兼容传学号的情况
            com.ycfyz.dormitory.entity.Student stu = studentService.getById_ycf_yz(student_id_ycf_yz);
            if (stu == null) {
                // 尝试用学号查
                stu = studentService.getByStudentId_ycf_yz(String.valueOf(student_id_ycf_yz));
            }
            if (stu != null) {
                realStudentId = stu.getId_ycf_yz();
            }
        }
        boolean ok = dormMapper.recharge_ycf_yz(id_ycf_yz, amount_ycf_yz) > 0;
        if (ok && realStudentId != null) {
            dormMapper.insertRechargeRecord_ycf_yz(id_ycf_yz, realStudentId, amount_ycf_yz);
        }
        return ok;
    }

    @Override
    public List<Map<String, Object>> getDormRechargeStats_ycf_yz(Integer dorm_id_ycf_yz) {
        return dormMapper.getDormRechargeStats_ycf_yz(dorm_id_ycf_yz);
    }

    @Override
    public List<Map<String, Object>> getRechargeRecords_ycf_yz(Integer dorm_id_ycf_yz) {
        return dormMapper.getRechargeRecords_ycf_yz(dorm_id_ycf_yz);
    }
}