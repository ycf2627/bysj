package com.ycfyz.dormitory.service;

import com.ycfyz.dormitory.entity.DormSwapApplication;
import com.ycfyz.dormitory.entity.DormSwapApplicationVO;
import java.util.List;

public interface DormSwapApplicationService {
    boolean save_ycf_yz(DormSwapApplication application);

    List<DormSwapApplicationVO> getByStudentId_ycf_yz(String studentId);

    DormSwapApplication getById_ycf_yz(Integer id);

    List<DormSwapApplication> getAll_ycf_yz();

    boolean update_ycf_yz(DormSwapApplication application);
}