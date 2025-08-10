package com.ycfyz.dormitory.service.impl;

import com.ycfyz.dormitory.dao.CleaningRecordMapper;
import com.ycfyz.dormitory.entity.CleaningRecord;
import com.ycfyz.dormitory.service.CleaningRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class CleaningRecordServiceImpl implements CleaningRecordService {

    @Autowired
    private CleaningRecordMapper cleaningRecordMapper;

    @Override
    @Transactional
    public boolean save_ycf_yz(CleaningRecord record) {
        return cleaningRecordMapper.insert_ycf_yz(record) > 0;
    }

    @Override
    public List<CleaningRecord> getByStudentId_ycf_yz(Integer studentId) {
        return cleaningRecordMapper.findByStudentId_ycf_yz(studentId);
    }

    @Override
    public List<CleaningRecord> getByDormId_ycf_yz(Integer dormId) {
        return cleaningRecordMapper.findByDormId_ycf_yz(dormId);
    }

    @Override
    public List<CleaningRecord> getAll_ycf_yz() {
        return cleaningRecordMapper.findAll_ycf_yz();
    }

    @Override
    public boolean update_ycf_yz(CleaningRecord record) {
        return cleaningRecordMapper.update_ycf_yz(record) > 0;
    }

    @Override
    public CleaningRecord getById_ycf_yz(Integer id) {
        return cleaningRecordMapper.findById_ycf_yz(id);
    }

    @Override
    public int existsByDormAndDate_ycf_yz(Integer dorm_id_ycf_yz, String cleaning_date_ycf_yz) {
        return cleaningRecordMapper.existsByDormAndDate_ycf_yz(dorm_id_ycf_yz, cleaning_date_ycf_yz);
    }

    @Override
    public boolean updateScoreAndComment_ycf_yz(CleaningRecord record) {
        return cleaningRecordMapper.updateScoreAndComment_ycf_yz(record) > 0;
    }
}