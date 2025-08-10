package com.ycfyz.dormitory.dao;

import com.ycfyz.dormitory.entity.DormQuitApplication;
import com.ycfyz.dormitory.entity.DormQuitApplicationVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface DormQuitApplicationMapper {
    int insert_ycf_yz(DormQuitApplication application);

    List<DormQuitApplication> findByStudentId_ycf_yz(@Param("student_id_ycf_yz") String student_id_ycf_yz);

    DormQuitApplication findById_ycf_yz(@Param("id_ycf_yz") Integer id_ycf_yz);

    List<DormQuitApplication> findAll_ycf_yz();

    int update_ycf_yz(DormQuitApplication application);

    List<DormQuitApplicationVO> findAllWithStudentDorm_ycf_yz();
}