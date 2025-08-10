package com.ycfyz.dormitory.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ycfyz.dormitory.entity.DormAssignment;
import com.ycfyz.dormitory.mapper.DormAssignmentMapper;
import com.ycfyz.dormitory.service.DormAssignmentService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import java.util.Date;

@Service
public class DormAssignmentServiceImpl extends ServiceImpl<DormAssignmentMapper, DormAssignment>
        implements DormAssignmentService {

    @Override
    public IPage<DormAssignment> getAssignmentList(Page<DormAssignment> page, String keyword) {
        LambdaQueryWrapper<DormAssignment> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(keyword)) {
            wrapper.like(DormAssignment::getStudent_id_ycf_yz, keyword)
                    .or()
                    .like(DormAssignment::getDorm_id_ycf_yz, keyword);
        }
        wrapper.orderByDesc(DormAssignment::getAssigned_at_ycf_yz);
        return page(page, wrapper);
    }

    @Override
    @Transactional
    public boolean assignDorm(DormAssignment assignment) {
        assignment.setAssigned_at_ycf_yz(new Date());
        return save(assignment);
    }

    @Override
    @Transactional
    public boolean deleteAssignment(Integer id) {
        return removeById(id);
    }

    @Override
    @Transactional
    public boolean updateAssignment(DormAssignment assignment) {
        return updateById(assignment);
    }

    @Override
    @Transactional
    public boolean deleteByStudentId_ycf_yz(String studentId) {
        LambdaQueryWrapper<DormAssignment> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(DormAssignment::getStudent_id_ycf_yz, studentId);
        return remove(wrapper);
    }
}