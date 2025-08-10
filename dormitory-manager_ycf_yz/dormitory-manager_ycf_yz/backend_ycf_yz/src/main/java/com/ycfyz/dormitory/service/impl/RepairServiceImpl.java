package com.ycfyz.dormitory.service.impl;

import com.ycfyz.dormitory.dao.RepairMapper;
import com.ycfyz.dormitory.entity.Repair;
import com.ycfyz.dormitory.service.RepairService;
import com.ycfyz.dormitory.service.StudentService;
import com.ycfyz.dormitory.entity.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

@Service
public class RepairServiceImpl implements RepairService {

    @Autowired
    private RepairMapper repairMapper;

    @Autowired
    private StudentService studentService;

    @Override
    public Repair getById_ycf_yz(Integer id_ycf_yz) {
        return repairMapper.findById_ycf_yz(id_ycf_yz);
    }

    @Override
    public List<Repair> getAll_ycf_yz() {
        return repairMapper.findAll_ycf_yz();
    }

    @Override
    public List<Repair> getByDormId_ycf_yz(Integer dormId_ycf_yz) {
        return repairMapper.findByDormId_ycf_yz(dormId_ycf_yz);
    }

    @Override
    public List<Repair> getByStudentId_ycf_yz(Integer student_id_ycf_yz) {
        return repairMapper.findByStudentId_ycf_yz(student_id_ycf_yz);
    }

    @Override
    public List<Repair> getByStatus_ycf_yz(String status_ycf_yz) {
        return repairMapper.findByStatus_ycf_yz(status_ycf_yz);
    }

    @Override
    public List<Repair> getByType_ycf_yz(String type_ycf_yz) {
        return repairMapper.findByType_ycf_yz(type_ycf_yz);
    }

    @Override
    @Transactional
    public boolean save_ycf_yz(Repair repair) {
        try {
            // 自动将学号转为主键ID
            if (repair.getStudent_id_ycf_yz() != null) {
                // 这里假设前端传的是学号（字符串或大于10000的数字），需要查主键ID
                // 先查一下是否有这个学生
                Student student = null;
                if (repair.getStudent_id_ycf_yz() > 10000) { // 可能是学号
                    student = studentService.getByStudentId_ycf_yz(String.valueOf(repair.getStudent_id_ycf_yz()));
                } else {
                    student = studentService.getById_ycf_yz(repair.getStudent_id_ycf_yz());
                }
                if (student == null) {
                    throw new RuntimeException("未找到该学号学生，无法报修");
                }
                repair.setStudent_id_ycf_yz(student.getId_ycf_yz());
            }
            // 设置默认状态为pending（英文）
            if (repair.getStatus_ycf_yz() == null || repair.getStatus_ycf_yz().trim().isEmpty()) {
                repair.setStatus_ycf_yz("pending");
            }
            // 不再设置报修时间，由数据库自动生成
            return repairMapper.insert_ycf_yz(repair) > 0;
        } catch (Exception e) {
            e.printStackTrace(); // 强制输出异常堆栈
            throw e;
        }
    }

    @Override
    @Transactional
    public boolean update_ycf_yz(Repair repair) {
        // 根据ID查询完整报修记录
        Repair existingRepair = repairMapper.findById_ycf_yz(repair.getId_ycf_yz());
        if (existingRepair == null) {
            return false; // 报修记录不存在
        }

        // Conditionally update fields if they are provided (not null) in the incoming
        // repair object
        if (repair.getStudent_id_ycf_yz() != null) {
            existingRepair.setStudent_id_ycf_yz(repair.getStudent_id_ycf_yz());
        }
        if (repair.getDescription_ycf_yz() != null) { // This is the crucial part for 'description_ycf_yz'
            existingRepair.setDescription_ycf_yz(repair.getDescription_ycf_yz());
        }
        if (repair.getImage_path_ycf_yz() != null) {
            existingRepair.setImage_path_ycf_yz(repair.getImage_path_ycf_yz());
        }
        if (repair.getStatus_ycf_yz() != null) {
            existingRepair.setStatus_ycf_yz(repair.getStatus_ycf_yz());
        }
        if (repair.getRepair_type_ycf_yz() != null) {
            existingRepair.setRepair_type_ycf_yz(repair.getRepair_type_ycf_yz());
        }
        if (repair.getPriority_ycf_yz() != null) {
            existingRepair.setPriority_ycf_yz(repair.getPriority_ycf_yz());
        }
        if (repair.getEstimated_completion_ycf_yz() != null) {
            existingRepair.setEstimated_completion_ycf_yz(repair.getEstimated_completion_ycf_yz());
        }
        if (repair.getWorker_id_ycf_yz() != null) {
            existingRepair.setWorker_id_ycf_yz(repair.getWorker_id_ycf_yz());
        }
        if (repair.getFinish_image_ycf_yz() != null) {
            existingRepair.setFinish_image_ycf_yz(repair.getFinish_image_ycf_yz());
        }
        if (repair.getFinish_comment_ycf_yz() != null) {
            existingRepair.setFinish_comment_ycf_yz(repair.getFinish_comment_ycf_yz());
        }

        // Set updated_at_ycf_yz explicitly if not handled by database or MyBatis Plus
        existingRepair.setUpdated_at_ycf_yz(new Date());

        return repairMapper.update_ycf_yz(existingRepair) > 0;
    }

    @Override
    @Transactional
    public boolean deleteById_ycf_yz(Integer id_ycf_yz) {
        return repairMapper.deleteById_ycf_yz(id_ycf_yz) > 0;
    }

    @Override
    @Transactional
    public boolean updateStatus_ycf_yz(Integer id_ycf_yz, String status_ycf_yz) {
        Repair repair = repairMapper.findById_ycf_yz(id_ycf_yz);
        if (repair == null) {
            return false;
        }
        // 不再设置 handleTime_ycf_yz、completeTime_ycf_yz，由数据库自动生成
        repair.setStatus_ycf_yz(status_ycf_yz);
        return repairMapper.update_ycf_yz(repair) > 0;
    }

    @Override
    @Transactional
    public boolean updateRepairman_ycf_yz(Integer id_ycf_yz, Integer worker_id_ycf_yz) {
        return repairMapper.updateRepairman_ycf_yz(id_ycf_yz, worker_id_ycf_yz) > 0;
    }

    // 新增方法，兼容controller调用
    public List<Repair> getRepairsByStatus_ycf_yz(String status_ycf_yz) {
        return getByStatus_ycf_yz(status_ycf_yz);
    }
}