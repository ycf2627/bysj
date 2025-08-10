package com.ycfyz.dormitory.dao;

import com.ycfyz.dormitory.entity.DormSwapApplication;
import com.ycfyz.dormitory.entity.DormSwapApplicationVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface DormSwapApplicationMapper {
    int insert_ycf_yz(DormSwapApplication application);

    List<DormSwapApplicationVO> findByStudentId_ycf_yz(@Param("student_id_ycf_yz") String student_id_ycf_yz);

    DormSwapApplication findById_ycf_yz(@Param("id_ycf_yz") Integer id_ycf_yz);

    List<DormSwapApplication> findAll_ycf_yz();

    int update_ycf_yz(DormSwapApplication application);
}