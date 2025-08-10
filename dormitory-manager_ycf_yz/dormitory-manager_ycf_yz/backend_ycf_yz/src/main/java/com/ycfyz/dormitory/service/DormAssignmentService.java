package com.ycfyz.dormitory.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ycfyz.dormitory.entity.DormAssignment;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

public interface DormAssignmentService extends IService<DormAssignment> {
    IPage<DormAssignment> getAssignmentList(Page<DormAssignment> page, String keyword);

    boolean assignDorm(DormAssignment assignment);

    boolean deleteAssignment(Integer id);

    boolean updateAssignment(DormAssignment assignment);

    boolean deleteByStudentId_ycf_yz(String studentId);
}