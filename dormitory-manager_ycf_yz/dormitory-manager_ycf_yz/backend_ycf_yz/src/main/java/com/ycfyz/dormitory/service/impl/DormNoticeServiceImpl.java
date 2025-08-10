package com.ycfyz.dormitory.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ycfyz.dormitory.entity.DormNotice;
import com.ycfyz.dormitory.mapper.DormNoticeMapper;
import com.ycfyz.dormitory.service.DormNoticeService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import java.util.Date;
import java.util.List;

@Service
public class DormNoticeServiceImpl extends ServiceImpl<DormNoticeMapper, DormNotice> implements DormNoticeService {

    @Override
    public IPage<DormNotice> getNoticeList(Page<DormNotice> page, String keyword) {
        LambdaQueryWrapper<DormNotice> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(keyword)) {
            wrapper.like(DormNotice::getTitle_ycf_yz, keyword)
                    .or()
                    .like(DormNotice::getContent_ycf_yz, keyword);
        }
        wrapper.orderByDesc(DormNotice::getCreated_at_ycf_yz);
        return page(page, wrapper);
    }

    @Override
    @Transactional
    public boolean publishNotice(Integer id) {
        DormNotice notice = getById(id);
        if (notice != null) {
            notice.setStatus_ycf_yz("active");
            notice.setUpdated_at_ycf_yz(new Date());
            return updateById(notice);
        }
        return false;
    }

    @Override
    @Transactional
    public boolean draftNotice(Integer id) {
        DormNotice notice = getById(id);
        if (notice != null) {
            notice.setStatus_ycf_yz("draft");
            notice.setUpdated_at_ycf_yz(new Date());
            return updateById(notice);
        }
        return false;
    }

    @Override
    @Transactional
    public boolean deleteNotice(Integer id) {
        return removeById(id);
    }

    @Override
    @Transactional
    public boolean createNotice(DormNotice notice) {
        notice.setCreated_at_ycf_yz(new Date());
        notice.setUpdated_at_ycf_yz(new Date());
        notice.setStatus_ycf_yz("draft");
        return save(notice);
    }

    @Override
    @Transactional
    public boolean updateNotice(DormNotice notice) {
        notice.setUpdated_at_ycf_yz(new Date());
        return updateById(notice);
    }

    @Override
    public List<DormNotice> getAllNotices_ycf_yz() {
        return list();
    }
}