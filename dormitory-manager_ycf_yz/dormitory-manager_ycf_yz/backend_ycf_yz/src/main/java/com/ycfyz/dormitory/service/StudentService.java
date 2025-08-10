package com.ycfyz.dormitory.service;

import com.ycfyz.dormitory.entity.Student;
import java.util.List;
import java.util.Map;

public interface StudentService {
    Student getById_ycf_yz(Integer id_ycf_yz);

    Student getByStudentId_ycf_yz(String student_id_ycf_yz);

    List<Student> getAll_ycf_yz();

    List<Student> getByDormId_ycf_yz(Integer dorm_id_ycf_yz);

    List<Student> getByCollege_ycf_yz(String college_ycf_yz);

    List<Student> getByMajor_ycf_yz(String major_ycf_yz);

    List<Student> getByGrade_ycf_yz(String grade_ycf_yz);

    boolean save_ycf_yz(Student student);

    boolean update_ycf_yz(Student student);

    boolean deleteById_ycf_yz(Integer id_ycf_yz);

    boolean updateStatus_ycf_yz(Integer id_ycf_yz, String status_ycf_yz);

    boolean updateDormId_ycf_yz(Integer id_ycf_yz, Integer dorm_id_ycf_yz);

    Map<String, Object> login_ycf_yz(String studentId_ycf_yz, String password_ycf_yz);
}