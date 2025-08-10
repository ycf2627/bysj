package com.ycfyz.dormitory.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ycfyz.dormitory.entity.DormNotice;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import java.util.List;

public interface DormNoticeService extends IService<DormNotice> {
    IPage<DormNotice> getNoticeList(Page<DormNotice> page, String keyword);

    boolean publishNotice(Integer id);

    boolean draftNotice(Integer id);

    boolean deleteNotice(Integer id);

    boolean createNotice(DormNotice notice);

    boolean updateNotice(DormNotice notice);

    List<DormNotice> getAllNotices_ycf_yz();
}