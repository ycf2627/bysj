package com.ycfyz.dormitory.controller;

import com.ycfyz.dormitory.common.response.Result;
import com.ycfyz.dormitory.entity.FeePayment;
import com.ycfyz.dormitory.service.FeePaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/fee_payments_ycf_yz")
public class FeePaymentController {
    @Autowired
    private FeePaymentService service;

    @PostMapping
    public Result<Boolean> create_ycf_yz(@RequestBody FeePayment feePayment) {
        if (feePayment.getBill_id_ycf_yz() == null ||
                feePayment.getStudent_id_ycf_yz() == null ||
                feePayment.getAmount_ycf_yz() == null) {
            return Result.error("费用信息不完整");
        }
        return Result.success(service.save_ycf_yz(feePayment));
    }

    @GetMapping("/dorm/{dormId_ycf_yz}")
    public Result<List<FeePayment>> getByDormId_ycf_yz(@PathVariable Integer dormId_ycf_yz) {
        return Result.success(service.getByDormId_ycf_yz(dormId_ycf_yz));
    }

    @GetMapping("/student/{studentId_ycf_yz}")
    public Result<List<FeePayment>> getByStudentId_ycf_yz(@PathVariable String studentId_ycf_yz) {
        return Result.success(service.getByStudentId_ycf_yz(studentId_ycf_yz));
    }

    @GetMapping("/{id_ycf_yz}")
    public Result<FeePayment> getById_ycf_yz(@PathVariable Integer id_ycf_yz) {
        return Result.success(service.getById_ycf_yz(id_ycf_yz));
    }

    @PutMapping("/{id_ycf_yz}")
    public Result<Boolean> update_ycf_yz(@PathVariable Integer id_ycf_yz, @RequestBody FeePayment feePayment) {
        if (feePayment == null) {
            return Result.error("参数不能为空");
        }
        feePayment.setId_ycf_yz(id_ycf_yz);
        return Result.success(service.update_ycf_yz(feePayment));
    }

    @PostMapping("/pay")
    public Result<Boolean> payFee(@RequestBody FeePayment feePayment) {
        if (feePayment.getId_ycf_yz() == null) {
            return Result.error("缴费ID不能为空");
        }
        return Result.success(service.payFee_ycf_yz(feePayment.getId_ycf_yz()));
    }

    @PostMapping("/payAll")
    public Result<Boolean> payAll(@RequestBody Map<String, Object> req) {
        Integer billId = (Integer) req.get("bill_id_ycf_yz");
        String payerId = (String) req.get("payer_id_ycf_yz");
        if (billId == null || payerId == null) {
            return Result.error("参数不完整");
        }
        return Result.success(service.payAll_ycf_yz(billId, payerId));
    }

    @PostMapping("/remind_ycf_yz")
    public Result<Boolean> remindStudent(@RequestBody Map<String, Object> req) {
        String studentId = (String) req.get("student_id_ycf_yz");
        Integer billId = (Integer) req.get("bill_id_ycf_yz");
        // 这里可集成消息推送/邮件，暂用日志或返回true
        System.out.println("催缴提醒: 学生" + studentId + ", 账单" + billId);
        return Result.success(true);
    }

    @GetMapping("/bill/{billId_ycf_yz}")
    public Result<List<FeePayment>> getByBillId_ycf_yz(@PathVariable Integer billId_ycf_yz) {
        return Result.success(service.getByBillId_ycf_yz(billId_ycf_yz));
    }

    @GetMapping("")
    public Result<List<FeePayment>> getByStudentIdQuery(@RequestParam("student_id_ycf_yz") String studentId) {
        return Result.success(service.getByStudentId_ycf_yz(studentId));
    }
}