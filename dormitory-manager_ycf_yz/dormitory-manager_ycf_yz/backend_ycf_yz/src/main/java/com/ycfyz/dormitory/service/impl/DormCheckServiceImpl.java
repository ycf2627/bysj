package com.ycfyz.dormitory.service.impl;

import com.ycfyz.dormitory.dao.DormCheckMapper;
import com.ycfyz.dormitory.entity.DormCheck;
import com.ycfyz.dormitory.service.DormCheckService;
import com.ycfyz.dormitory.vo.DormCheckVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Service
public class DormCheckServiceImpl implements DormCheckService {

    @Autowired
    private DormCheckMapper dormCheckMapper;

    @Override
    @Transactional
    public boolean save_ycf_yz(DormCheck dormCheck) {
        return dormCheckMapper.insert_ycf_yz(dormCheck) > 0;
    }

    @Override
    public List<DormCheck> getByStudentId_ycf_yz(String studentId) {
        return dormCheckMapper.findByStudentId_ycf_yz(studentId);
    }

    @Override
    public List<DormCheck> getByDormId_ycf_yz(Integer dormId) {
        return dormCheckMapper.findByDormId_ycf_yz(dormId);
    }

    @Override
    public List<Map<String, Object>> getLateRateStats() {
        return dormCheckMapper.getLateRateStats();
    }

    @Override
    public List<DormCheckVO> findAllCheckinVO_ycf_yz() {
        return dormCheckMapper.findAllCheckinVO_ycf_yz();
    }
}