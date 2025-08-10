package com.ycfyz.dormitory.dao;

import com.ycfyz.dormitory.entity.DormCheck;
import com.ycfyz.dormitory.vo.DormCheckVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;
import java.util.Map;

@Mapper
public interface DormCheckMapper {
    int insert_ycf_yz(DormCheck dormCheck);

    List<DormCheck> findByStudentId_ycf_yz(@Param("studentId_ycf_yz") String studentId);

    List<DormCheck> findByDormId_ycf_yz(@Param("dormId_ycf_yz") Integer dormId);

    List<DormCheck> findByStudentId(@Param("studentId") Integer studentId);

    List<DormCheck> findByDormId(@Param("dormId") Integer dormId);

    int insert(DormCheck check);

    List<Map<String, Object>> getLateRateStats();

    List<DormCheckVO> findAllCheckinVO_ycf_yz();
}