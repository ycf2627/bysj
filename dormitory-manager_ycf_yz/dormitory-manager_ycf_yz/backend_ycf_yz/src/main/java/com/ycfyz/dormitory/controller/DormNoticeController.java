package com.ycfyz.dormitory.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ycfyz.dormitory.common.Result_ycf_yz;
import com.ycfyz.dormitory.entity.DormNotice;
import com.ycfyz.dormitory.service.DormNoticeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notices_ycf_yz")
public class DormNoticeController {

    @Autowired
    private DormNoticeService dormNoticeService;

    @GetMapping("/list_ycf_yz")
    public Result_ycf_yz<IPage<DormNotice>> getNoticeList_ycf_yz(
            @RequestParam(defaultValue = "1") Integer current_ycf_yz,
            @RequestParam(defaultValue = "10") Integer size_ycf_yz,
            @RequestParam(required = false) String keyword_ycf_yz) {
        Page<DormNotice> page = new Page<>(current_ycf_yz, size_ycf_yz);
        return Result_ycf_yz.success(dormNoticeService.getNoticeList(page, keyword_ycf_yz));
    }

    @PostMapping
    public Result_ycf_yz<Boolean> createNotice_ycf_yz(@RequestBody DormNotice notice_ycf_yz) {
        return Result_ycf_yz.success(dormNoticeService.createNotice(notice_ycf_yz));
    }

    @PutMapping("/{id_ycf_yz}/publish_ycf_yz")
    public Result_ycf_yz<Boolean> publishNotice_ycf_yz(@PathVariable Integer id_ycf_yz) {
        return Result_ycf_yz.success(dormNoticeService.publishNotice(id_ycf_yz));
    }

    @PutMapping("/{id_ycf_yz}/draft_ycf_yz")
    public Result_ycf_yz<Boolean> draftNotice_ycf_yz(@PathVariable Integer id_ycf_yz) {
        return Result_ycf_yz.success(dormNoticeService.draftNotice(id_ycf_yz));
    }

    @PutMapping("/{id_ycf_yz}")
    public Result_ycf_yz<Boolean> updateNotice_ycf_yz(@PathVariable Integer id_ycf_yz,
            @RequestBody DormNotice notice_ycf_yz) {
        notice_ycf_yz.setId_ycf_yz(id_ycf_yz);
        return Result_ycf_yz.success(dormNoticeService.updateNotice(notice_ycf_yz));
    }

    @DeleteMapping("/{id_ycf_yz}")
    public Result_ycf_yz<Boolean> deleteNotice_ycf_yz(@PathVariable Integer id_ycf_yz) {
        return Result_ycf_yz.success(dormNoticeService.deleteNotice(id_ycf_yz));
    }

    @GetMapping
    public Result_ycf_yz<List<DormNotice>> getAllNotices_ycf_yz() {
        return Result_ycf_yz.success(dormNoticeService.getAllNotices_ycf_yz());
    }
}