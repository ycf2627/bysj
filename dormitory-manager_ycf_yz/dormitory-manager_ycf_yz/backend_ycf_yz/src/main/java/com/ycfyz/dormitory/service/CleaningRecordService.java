package com.ycfyz.dormitory.service;

import com.ycfyz.dormitory.entity.CleaningRecord;
import java.util.List;

public interface CleaningRecordService {
    boolean save_ycf_yz(CleaningRecord record);

    List<CleaningRecord> getByStudentId_ycf_yz(Integer studentId);

    List<CleaningRecord> getByDormId_ycf_yz(Integer dormId);

    // 添加获取所有记录的方法
    List<CleaningRecord> getAll_ycf_yz();

    CleaningRecord getById_ycf_yz(Integer id);

    boolean update_ycf_yz(CleaningRecord record);

    int existsByDormAndDate_ycf_yz(Integer dorm_id_ycf_yz, String cleaning_date_ycf_yz);
    boolean updateScoreAndComment_ycf_yz(CleaningRecord record);
}