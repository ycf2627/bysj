package com.ycfyz.dormitory.service.impl;

import com.ycfyz.dormitory.dao.DormCheckMapper;
import com.ycfyz.dormitory.dao.CleaningRecordMapper;
import com.ycfyz.dormitory.dao.DormMapper;
import com.ycfyz.dormitory.service.StatsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class StatsServiceImpl implements StatsService {

    @Autowired
    private DormCheckMapper dormCheckMapper;

    @Autowired
    private CleaningRecordMapper cleaningRecordMapper;

    @Autowired
    private DormMapper dormMapper;

    @Override
    public List<Map<String, Object>> getLateRateStats() {
        return dormCheckMapper.getLateRateStats();
    }

    @Override
    public List<Map<String, Object>> getCleanRateStats() {
        return cleaningRecordMapper.getCleanRateStats();
    }

    @Override
    public List<Map<String, Object>> getScoreStats() {
        return dormMapper.getScoreStats();
    }
}