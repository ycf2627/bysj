package com.ycfyz.dormitory.dao;

import com.ycfyz.dormitory.entity.SanitationTask;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface SanitationTaskMapper {
    int insert_ycf_yz(SanitationTask task);

    int claimTask_ycf_yz(@Param("dorm_id_ycf_yz") Integer dormId, @Param("student_id_ycf_yz") String studentId,
            @Param("week_ycf_yz") Integer week);

    int register_ycf_yz(SanitationTask task);

    SanitationTask findCurrentByStudent_ycf_yz(@Param("student_id_ycf_yz") String studentId,
            @Param("week_ycf_yz") Integer week);

    List<SanitationTask> findByDormId_ycf_yz(@Param("dorm_id_ycf_yz") Integer dormId);
}