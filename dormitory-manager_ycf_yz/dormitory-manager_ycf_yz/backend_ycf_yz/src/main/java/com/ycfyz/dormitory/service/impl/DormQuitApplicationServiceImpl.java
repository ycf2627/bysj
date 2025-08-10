package com.ycfyz.dormitory.service.impl;

import com.ycfyz.dormitory.dao.DormQuitApplicationMapper;
import com.ycfyz.dormitory.entity.DormQuitApplication;
import com.ycfyz.dormitory.entity.DormQuitApplicationVO;
import com.ycfyz.dormitory.service.DormQuitApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class DormQuitApplicationServiceImpl implements DormQuitApplicationService {
    @Autowired
    private DormQuitApplicationMapper mapper;

    @Override
    @Transactional
    public boolean save_ycf_yz(DormQuitApplication application) {
        // 默认状态为pending
        if (application.getStatus_ycf_yz() == null) {
            application.setStatus_ycf_yz("pending");
        }
        return mapper.insert_ycf_yz(application) > 0;
    }

    @Override
    public List<DormQuitApplication> getByStudentId_ycf_yz(String studentId) {
        return mapper.findByStudentId_ycf_yz(studentId);
    }

    @Override
    public DormQuitApplication getById_ycf_yz(Integer id) {
        return mapper.findById_ycf_yz(id);
    }

    @Override
    public List<DormQuitApplication> getAll_ycf_yz() {
        return mapper.findAll_ycf_yz();
    }

    @Override
    public boolean update_ycf_yz(DormQuitApplication application) {
        return mapper.update_ycf_yz(application) > 0;
    }

    @Override
    public List<DormQuitApplicationVO> getAllWithStudentDorm_ycf_yz() {
        return mapper.findAllWithStudentDorm_ycf_yz();
    }
}