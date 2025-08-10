package com.ycfyz.dormitory.service;

import com.ycfyz.dormitory.entity.DormQuitApplication;
import com.ycfyz.dormitory.entity.DormQuitApplicationVO;
import java.util.List;

public interface DormQuitApplicationService {
    boolean save_ycf_yz(DormQuitApplication application);

    List<DormQuitApplication> getByStudentId_ycf_yz(String studentId);

    DormQuitApplication getById_ycf_yz(Integer id);

    List<DormQuitApplication> getAll_ycf_yz();

    boolean update_ycf_yz(DormQuitApplication application);

    List<DormQuitApplicationVO> getAllWithStudentDorm_ycf_yz();
}