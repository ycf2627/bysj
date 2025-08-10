package com.ycfyz.dormitory.service.impl;

import com.ycfyz.dormitory.dao.SanitationTaskMapper;
import com.ycfyz.dormitory.entity.SanitationTask;
import com.ycfyz.dormitory.service.SanitationTaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.time.temporal.WeekFields;
import java.util.List;
import java.util.Locale;

@Service
public class SanitationTaskServiceImpl implements SanitationTaskService {
    @Autowired
    private SanitationTaskMapper mapper;

    @Override
    @Transactional
    public boolean claimTask_ycf_yz(Integer dormId, String studentId, Integer week) {
        return mapper.claimTask_ycf_yz(dormId, studentId, week) > 0;
    }

    @Override
    @Transactional
    public boolean register_ycf_yz(SanitationTask task) {
        return mapper.register_ycf_yz(task) > 0;
    }

    @Override
    public SanitationTask getCurrentByStudent_ycf_yz(String studentId, Integer week) {
        return mapper.findCurrentByStudent_ycf_yz(studentId, week);
    }

    @Override
    public List<SanitationTask> getByDormId_ycf_yz(Integer dormId) {
        return mapper.findByDormId_ycf_yz(dormId);
    }

    // 工具方法：获取当前周数
    public static int getCurrentWeek() {
        LocalDate now = LocalDate.now();
        WeekFields weekFields = WeekFields.of(Locale.getDefault());
        return now.get(weekFields.weekOfWeekBasedYear());
    }
}