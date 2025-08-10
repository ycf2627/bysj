package com.ycfyz.dormitory.dao;

import com.ycfyz.dormitory.entity.FeeBill;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface FeeBillMapper {
    List<FeeBill> findByDormId_ycf_yz(@Param("dorm_id_ycf_yz") Integer dormId);

    int save_ycf_yz(FeeBill bill);

    int updateStatus_ycf_yz(@Param("id_ycf_yz") Integer id_ycf_yz, @Param("status_ycf_yz") String status_ycf_yz);

    int deleteById_ycf_yz(@Param("id_ycf_yz") Integer id_ycf_yz);
}