package com.ycfyz.dormitory.service;

import com.ycfyz.dormitory.entity.SanitationTask;
import java.util.List;

public interface SanitationTaskService {
    boolean claimTask_ycf_yz(Integer dormId, String studentId, Integer week);

    boolean register_ycf_yz(SanitationTask task);

    SanitationTask getCurrentByStudent_ycf_yz(String studentId, Integer week);

    List<SanitationTask> getByDormId_ycf_yz(Integer dormId);
}