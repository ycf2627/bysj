package com.ycfyz.dormitory.service.impl;

import com.ycfyz.dormitory.dao.DormSwapApplicationMapper;
import com.ycfyz.dormitory.entity.DormSwapApplication;
import com.ycfyz.dormitory.entity.DormSwapApplicationVO;
import com.ycfyz.dormitory.service.DormSwapApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class DormSwapApplicationServiceImpl implements DormSwapApplicationService {
    @Autowired
    private DormSwapApplicationMapper mapper;

    @Override
    @Transactional
    public boolean save_ycf_yz(DormSwapApplication application) {
        // 默认状态为pending
        if (application.getStatus_ycf_yz() == null) {
            application.setStatus_ycf_yz("pending");
        }
        return mapper.insert_ycf_yz(application) > 0;
    }

    @Override
    public List<DormSwapApplicationVO> getByStudentId_ycf_yz(String studentId) {
        return mapper.findByStudentId_ycf_yz(studentId);
    }

    @Override
    public DormSwapApplication getById_ycf_yz(Integer id) {
        return mapper.findById_ycf_yz(id);
    }

    @Override
    public List<DormSwapApplication> getAll_ycf_yz() {
        return mapper.findAll_ycf_yz();
    }

    @Override
    public boolean update_ycf_yz(DormSwapApplication application) {
        return mapper.update_ycf_yz(application) > 0;
    }
}