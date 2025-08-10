package com.ycfyz.dormitory.service;

import com.ycfyz.dormitory.entity.DormCheck;
import com.ycfyz.dormitory.vo.DormCheckVO;
import java.util.List;
import java.util.Map;

public interface DormCheckService {
    boolean save_ycf_yz(DormCheck dormCheck);

    List<DormCheck> getByStudentId_ycf_yz(String studentId);

    List<DormCheck> getByDormId_ycf_yz(Integer dormId);

    List<Map<String, Object>> getLateRateStats();

    List<DormCheckVO> findAllCheckinVO_ycf_yz();
}