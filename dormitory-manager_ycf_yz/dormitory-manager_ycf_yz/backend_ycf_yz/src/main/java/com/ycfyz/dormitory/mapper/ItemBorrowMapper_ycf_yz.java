package com.ycfyz.dormitory.mapper;

import com.ycfyz.dormitory.entity.ItemBorrow_ycf_yz;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;
import java.time.LocalDateTime;

@Mapper
public interface ItemBorrowMapper_ycf_yz {
    int insert(ItemBorrow_ycf_yz itemBorrow_ycf_yz);

    List<ItemBorrow_ycf_yz> selectByStudentId(@Param("student_id_ycf_yz") String student_id_ycf_yz);

    ItemBorrow_ycf_yz selectById(@Param("id_ycf_yz") Long id_ycf_yz);

    int updateStatus(@Param("id_ycf_yz") Long id_ycf_yz, @Param("status_ycf_yz") String status_ycf_yz,
            @Param("return_time_ycf_yz") LocalDateTime return_time_ycf_yz);

    List<ItemBorrow_ycf_yz> selectByDormId(@Param("dorm_id_ycf_yz") Integer dorm_id_ycf_yz);

    int update(ItemBorrow_ycf_yz itemBorrow_ycf_yz);

    int deleteById(@Param("id_ycf_yz") Long id_ycf_yz);
}