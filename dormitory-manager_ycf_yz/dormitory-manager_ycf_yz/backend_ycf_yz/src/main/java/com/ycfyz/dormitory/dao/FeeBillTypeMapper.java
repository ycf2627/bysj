package com.ycfyz.dormitory.dao;

import com.ycfyz.dormitory.entity.FeeBillType;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface FeeBillTypeMapper {
    List<FeeBillType> findAll_ycf_yz();

    FeeBillType findById_ycf_yz(@Param("id_ycf_yz") Integer id_ycf_yz);

    int insert_ycf_yz(FeeBillType type);

    int update_ycf_yz(FeeBillType type);

    int deleteById_ycf_yz(@Param("id_ycf_yz") Integer id_ycf_yz);
}