package com.ycfyz.dormitory.dao;

import com.ycfyz.dormitory.entity.Student;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface StudentMapper {
        Student findById_ycf_yz(@Param("id_ycf_yz") Integer id_ycf_yz);

        Student findByStudentId_ycf_yz(@Param("student_id_ycf_yz") String student_id_ycf_yz);

        List<Student> findAll_ycf_yz();

        List<Student> findByDormId_ycf_yz(@Param("dorm_id_ycf_yz") Integer dorm_id_ycf_yz);

        List<Student> findByCollege_ycf_yz(@Param("college_ycf_yz") String college_ycf_yz);

        List<Student> findByMajor_ycf_yz(@Param("major_ycf_yz") String major_ycf_yz);

        List<Student> findByGrade_ycf_yz(@Param("grade_ycf_yz") String grade_ycf_yz);

        int insert_ycf_yz(Student student);

        int update_ycf_yz(Student student);

        int deleteById_ycf_yz(@Param("id_ycf_yz") Integer id_ycf_yz);

        int updateStatus_ycf_yz(@Param("id_ycf_yz") Integer id_ycf_yz,
                        @Param("status_ycf_yz") String status_ycf_yz);

        int updateDormId_ycf_yz(@Param("id_ycf_yz") Integer id_ycf_yz,
                        @Param("dorm_id_ycf_yz") Integer dorm_id_ycf_yz);
}