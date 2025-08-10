package com.ycfyz.dormitory.service.impl;

import com.ycfyz.dormitory.dao.StudentMapper;
import com.ycfyz.dormitory.dao.DormMapper;
import com.ycfyz.dormitory.entity.Student;
import com.ycfyz.dormitory.entity.Dorm;
import com.ycfyz.dormitory.service.StudentService;
import com.ycfyz.dormitory.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.DigestUtils;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentMapper studentMapper;

    @Autowired
    private DormMapper dormMapper;

    @Autowired
    private JwtUtil jwtUtil;

    @Override
    public Student getById_ycf_yz(Integer id_ycf_yz) {
        return studentMapper.findById_ycf_yz(id_ycf_yz);
    }

    @Override
    public Student getByStudentId_ycf_yz(String studentId_ycf_yz) {
        return studentMapper.findByStudentId_ycf_yz(studentId_ycf_yz);
    }

    @Override
    public List<Student> getAll_ycf_yz() {
        return studentMapper.findAll_ycf_yz();
    }

    @Override
    public List<Student> getByDormId_ycf_yz(Integer dorm_id_ycf_yz) {
        return studentMapper.findByDormId_ycf_yz(dorm_id_ycf_yz);
    }

    @Override
    public List<Student> getByCollege_ycf_yz(String college_ycf_yz) {
        return studentMapper.findByCollege_ycf_yz(college_ycf_yz);
    }

    @Override
    public List<Student> getByMajor_ycf_yz(String major_ycf_yz) {
        return studentMapper.findByMajor_ycf_yz(major_ycf_yz);
    }

    @Override
    public List<Student> getByGrade_ycf_yz(String grade_ycf_yz) {
        return studentMapper.findByGrade_ycf_yz(grade_ycf_yz);
    }

    @Override
    @Transactional
    public boolean save_ycf_yz(Student student) {
        // 设置默认状态
        if (student.getStatus_ycf_yz() == null) {
            student.setStatus_ycf_yz("在校");
        }
        // 宿舍容量校验
        if (student.getDorm_id_ycf_yz() != null) {
            Dorm dorm = dormMapper.findById_ycf_yz(student.getDorm_id_ycf_yz());
            if (dorm != null && dorm.getOccupied_ycf_yz() != null && dorm.getCapacity_ycf_yz() != null) {
                if (dorm.getOccupied_ycf_yz() >= dorm.getCapacity_ycf_yz()) {
                    throw new RuntimeException("该宿舍已满，无法分配");
                }
            }
        }
        return studentMapper.insert_ycf_yz(student) > 0;
    }

    @Override
    @Transactional
    public boolean update_ycf_yz(Student student) {
        // 如果密码为空，则用原有密码
        if (student.getPassword_ycf_yz() == null || student.getPassword_ycf_yz().trim().isEmpty()) {
            Student old = studentMapper.findById_ycf_yz(student.getId_ycf_yz());
            if (old != null) {
                student.setPassword_ycf_yz(old.getPassword_ycf_yz());
            } else {
                throw new RuntimeException("学生不存在");
            }
        }
        return studentMapper.update_ycf_yz(student) > 0;
    }

    @Override
    @Transactional
    public boolean deleteById_ycf_yz(Integer id_ycf_yz) {
        return studentMapper.deleteById_ycf_yz(id_ycf_yz) > 0;
    }

    @Override
    @Transactional
    public boolean updateStatus_ycf_yz(Integer id_ycf_yz, String status_ycf_yz) {
        return studentMapper.updateStatus_ycf_yz(id_ycf_yz, status_ycf_yz) > 0;
    }

    @Override
    @Transactional
    public boolean updateDormId_ycf_yz(Integer id_ycf_yz, Integer dorm_id_ycf_yz) {
        return studentMapper.updateDormId_ycf_yz(id_ycf_yz, dorm_id_ycf_yz) > 0;
    }

    @Override
    public Map<String, Object> login_ycf_yz(String studentId_ycf_yz, String password_ycf_yz) {
        Map<String, Object> result = new HashMap<>();
        Student student = studentMapper.findByStudentId_ycf_yz(studentId_ycf_yz);
        if (student == null) {
            result.put("code_ycf_yz", 400);
            result.put("msg_ycf_yz", "学号不存在");
            return result;
        }
        // 不判断密码，学号正确即可登录
        String token = jwtUtil.generateToken(student.getStudent_id_ycf_yz(), "student");
        result.put("code_ycf_yz", 200);
        result.put("msg_ycf_yz", "登录成功");
        result.put("token_ycf_yz", token);
        result.put("student_ycf_yz", student);
        return result;
    }
}