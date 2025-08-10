package com.ycfyz.dormitory.controller;

import com.ycfyz.dormitory.common.response.Result;
import com.ycfyz.dormitory.entity.CleaningRecord;
import com.ycfyz.dormitory.entity.Student;
import com.ycfyz.dormitory.service.CleaningRecordService;
import com.ycfyz.dormitory.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/cleaning_records_ycf_yz")
public class CleaningRecordController {

    @Autowired
    private CleaningRecordService cleaningRecordService;

    @Autowired
    private StudentService studentService;

    @PostMapping
    public Result<Boolean> create_ycf_yz(@RequestBody CleaningRecord record) {
        if (record.getStudent_id_ycf_yz() == null ||
                record.getDorm_id_ycf_yz() == null ||
                record.getCleaning_date_ycf_yz() == null) {
            return Result.error("记录信息不完整");
        }
        // 唯一性校验：同一天同宿舍不可重复登记
        int exists = cleaningRecordService.existsByDormAndDate_ycf_yz(record.getDorm_id_ycf_yz(), record.getCleaning_date_ycf_yz());
        if (exists > 0) {
            return Result.error("该宿舍当天已登记打扫记录");
        }
        return Result.success(cleaningRecordService.save_ycf_yz(record));
    }

    // 添加获取所有记录的API
    @GetMapping
    public Result<List<CleaningRecord>> getAll_ycf_yz() {
        return Result.success(cleaningRecordService.getAll_ycf_yz());
    }

    @GetMapping("/student/{studentId_ycf_yz}")
    public Result<List<CleaningRecord>> getByStudentId_ycf_yz(@PathVariable String studentId_ycf_yz) {
        // 根据学号获取学生信息
        Student student = studentService.getByStudentId_ycf_yz(studentId_ycf_yz);
        if (student == null) {
            return Result.error("学生不存在");
        }
        return Result.success(cleaningRecordService.getByStudentId_ycf_yz(student.getId_ycf_yz()));
    }

    @GetMapping("/dorm/{dormId_ycf_yz}")
    public Result<List<CleaningRecord>> getByDormId_ycf_yz(@PathVariable Integer dormId_ycf_yz) {
        return Result.success(cleaningRecordService.getByDormId_ycf_yz(dormId_ycf_yz));
    }

    @GetMapping("/{id_ycf_yz}")
    public Result<CleaningRecord> getById_ycf_yz(@PathVariable Integer id_ycf_yz) {
        return Result.success(cleaningRecordService.getById_ycf_yz(id_ycf_yz));
    }

    @PutMapping("/{id_ycf_yz}")
    public Result<Boolean> update_ycf_yz(@PathVariable Integer id_ycf_yz, @RequestBody CleaningRecord record) {
        if (record == null) {
            return Result.error("参数不能为空");
        }
        record.setId_ycf_yz(id_ycf_yz);
        return Result.success(cleaningRecordService.update_ycf_yz(record));
    }

    /**
     * 管理员评分/备注专用接口
     */
    @PutMapping("/{id_ycf_yz}/score")
    public Result<Boolean> updateScoreAndComment_ycf_yz(@PathVariable Integer id_ycf_yz, @RequestBody CleaningRecord record) {
        if (record == null || record.getScore_ycf_yz() == null) {
            return Result.error("评分不能为空");
        }
        record.setId_ycf_yz(id_ycf_yz);
        return Result.success(cleaningRecordService.updateScoreAndComment_ycf_yz(record));
    }
}