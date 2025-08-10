package com.ycfyz.dormitory.mapper;

import com.ycfyz.dormitory.entity.Item_ycf_yz;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface ItemMapper_ycf_yz {
    int insert(Item_ycf_yz item_ycf_yz);

    List<Item_ycf_yz> selectByDormId(@Param("dorm_id_ycf_yz") Long dorm_id_ycf_yz);

    Item_ycf_yz selectById(@Param("id_ycf_yz") Long id_ycf_yz);

    int updateStatus(@Param("id_ycf_yz") Long id_ycf_yz, @Param("status_ycf_yz") String status_ycf_yz);
}