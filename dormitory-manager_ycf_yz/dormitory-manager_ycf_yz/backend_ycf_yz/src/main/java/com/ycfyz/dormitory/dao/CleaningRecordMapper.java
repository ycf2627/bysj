package com.ycfyz.dormitory.dao;

import com.ycfyz.dormitory.entity.CleaningRecord;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;
import java.util.Map;

@Mapper
public interface CleaningRecordMapper {
    int insert_ycf_yz(CleaningRecord record);

    List<CleaningRecord> findByStudentId_ycf_yz(@Param("student_id_ycf_yz") Integer studentId);

    List<CleaningRecord> findByDormId_ycf_yz(@Param("dorm_id_ycf_yz") Integer dormId);

    // 添加获取所有记录的方法
    List<CleaningRecord> findAll_ycf_yz();

    List<Map<String, Object>> getCleanRateStats();

    int update_ycf_yz(CleaningRecord record);

    CleaningRecord findById_ycf_yz(@Param("id_ycf_yz") Integer id);

    int existsByDormAndDate_ycf_yz(@Param("dorm_id_ycf_yz") Integer dorm_id_ycf_yz, @Param("cleaning_date_ycf_yz") String cleaning_date_ycf_yz);
    int updateScoreAndComment_ycf_yz(CleaningRecord record);
}