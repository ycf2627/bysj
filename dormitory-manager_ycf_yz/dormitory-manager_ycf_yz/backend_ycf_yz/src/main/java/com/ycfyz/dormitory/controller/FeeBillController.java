package com.ycfyz.dormitory.controller;

import com.ycfyz.dormitory.entity.FeeBill;
import org.springframework.http.ResponseEntity;
import com.ycfyz.dormitory.entity.FeePayment;
import com.ycfyz.dormitory.service.FeeBillService;
import com.ycfyz.dormitory.service.FeePaymentService;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import javax.servlet.http.HttpServletResponse;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/fee_bills_ycf_yz")
public class FeeBillController {
    @Autowired
    private FeeBillService service;
    @Autowired
    private FeePaymentService feePaymentService;

    @GetMapping("/dorm/{dormId_ycf_yz}")
    public ResponseEntity<?> getByDormId(@PathVariable Integer dormId_ycf_yz) {
        Map<String, Object> response = new HashMap<>();
        try {
            List<FeeBill> list = service.getByDormId_ycf_yz(dormId_ycf_yz);
            response.put("code_ycf_yz", 200);
            response.put("msg_ycf_yz", "获取成功");
            response.put("data_ycf_yz", list);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("code_ycf_yz", 500);
            response.put("msg_ycf_yz", "服务器错误：" + e.getMessage());
            return ResponseEntity.internalServerError().body(response);
        }
    }

    @GetMapping("/{id_ycf_yz}")
    public ResponseEntity<?> getBillDetail(@PathVariable Integer id_ycf_yz) {
        Map<String, Object> response = new HashMap<>();
        try {
            // 获取账单信息
            List<FeeBill> bills = service.getByDormId_ycf_yz(null);
            FeeBill bill = bills.stream()
                    .filter(b -> b.getId_ycf_yz().equals(id_ycf_yz))
                    .findFirst()
                    .orElse(null);

            if (bill == null) {
                response.put("code_ycf_yz", 404);
                response.put("msg_ycf_yz", "账单不存在");
                return ResponseEntity.ok(response);
            }

            // 获取缴费记录
            List<FeePayment> payments = feePaymentService.getByDormId_ycf_yz(bill.getDorm_id_ycf_yz());
            payments = payments.stream()
                    .filter(p -> p.getBill_id_ycf_yz().equals(id_ycf_yz))
                    .collect(Collectors.toList());

            Map<String, Object> data = new HashMap<>();
            data.put("bill", bill);
            data.put("payments", payments);

            response.put("code_ycf_yz", 200);
            response.put("msg_ycf_yz", "获取成功");
            response.put("data_ycf_yz", data);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("code_ycf_yz", 500);
            response.put("msg_ycf_yz", "服务器错误：" + e.getMessage());
            return ResponseEntity.internalServerError().body(response);
        }
    }

    @PostMapping
    public ResponseEntity<?> addFeeBill(@RequestBody FeeBill bill) {
        Map<String, Object> response = new HashMap<>();
        try {
            boolean ok = service.save_ycf_yz(bill);
            if (ok) {
                response.put("code_ycf_yz", 200);
                response.put("msg_ycf_yz", "账单录入成功");
            } else {
                response.put("code_ycf_yz", 400);
                response.put("msg_ycf_yz", "账单录入失败");
            }
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("code_ycf_yz", 500);
            response.put("msg_ycf_yz", "服务器错误：" + e.getMessage());
            return ResponseEntity.internalServerError().body(response);
        }
    }

    @DeleteMapping("/{id_ycf_yz}")
    public ResponseEntity<?> deleteBill(@PathVariable Integer id_ycf_yz) {
        Map<String, Object> response = new HashMap<>();
        try {
            feePaymentService.deleteByBillId_ycf_yz(id_ycf_yz);
            boolean ok = service.deleteById_ycf_yz(id_ycf_yz);
            if (ok) {
                response.put("code_ycf_yz", 200);
                response.put("msg_ycf_yz", "账单撤销成功");
            } else {
                response.put("code_ycf_yz", 400);
                response.put("msg_ycf_yz", "账单撤销失败");
            }
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("code_ycf_yz", 500);
            response.put("msg_ycf_yz", "服务器错误：" + e.getMessage());
            return ResponseEntity.internalServerError().body(response);
        }
    }

    @GetMapping("/export_ycf_yz/{billId_ycf_yz}")
    public void exportBill(@PathVariable Integer billId_ycf_yz, HttpServletResponse response) throws Exception {
        FeeBill bill = service.getByDormId_ycf_yz(billId_ycf_yz).stream()
                .filter(b -> b.getId_ycf_yz().equals(billId_ycf_yz)).findFirst().orElse(null);
        if (bill == null) {
            response.setStatus(404);
            return;
        }
        List<FeePayment> payments = feePaymentService.getByDormId_ycf_yz(bill.getDorm_id_ycf_yz());
        // 只导出本账单下的缴费
        payments = payments.stream().filter(s -> s.getBill_id_ycf_yz().equals(billId_ycf_yz))
                .collect(Collectors.toList());
        Workbook wb = new XSSFWorkbook();
        Sheet sheet = wb.createSheet("账单缴费");
        int rowIdx = 0;
        Row row = sheet.createRow(rowIdx++);
        row.createCell(0).setCellValue("账单类型");
        row.createCell(1).setCellValue("金额");
        row.createCell(2).setCellValue("周期");
        row.createCell(3).setCellValue("创建时间");
        row.createCell(4).setCellValue("账单状态");
        row = sheet.createRow(rowIdx++);
        row.createCell(0).setCellValue(bill.getType_ycf_yz());
        row.createCell(1).setCellValue(bill.getAmount_ycf_yz());
        row.createCell(2).setCellValue(bill.getPeriod_ycf_yz());
        row.createCell(3)
                .setCellValue(bill.getCreate_time_ycf_yz() != null ? bill.getCreate_time_ycf_yz().toString() : "");
        row.createCell(4).setCellValue(bill.getStatus_ycf_yz());
        row = sheet.createRow(rowIdx++);
        row.createCell(0).setCellValue(""); // 空行
        // 缴费明细表头
        row = sheet.createRow(rowIdx++);
        row.createCell(0).setCellValue("姓名");
        row.createCell(1).setCellValue("学号");
        row.createCell(2).setCellValue("应缴金额");
        row.createCell(3).setCellValue("状态");
        row.createCell(4).setCellValue("缴费时间");
        for (FeePayment s : payments) {
            row = sheet.createRow(rowIdx++);
            row.createCell(0).setCellValue(s.getName_ycf_yz());
            row.createCell(1).setCellValue(s.getStudent_id_ycf_yz());
            row.createCell(2).setCellValue(s.getAmount_ycf_yz());
            row.createCell(3).setCellValue("paid".equals(s.getStatus_ycf_yz()) ? "已缴" : "未缴");
            row.createCell(4).setCellValue(s.getPay_time_ycf_yz() == null ? "" : s.getPay_time_ycf_yz());
        }
        String fileName = URLEncoder.encode("账单缴费_" + billId_ycf_yz + ".xlsx", "UTF-8");
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setHeader("Content-Disposition", "attachment;filename=" + fileName);
        wb.write(response.getOutputStream());
        wb.close();
    }

    @PostMapping("/pay/{id_ycf_yz}")
    public ResponseEntity<?> payBill(@PathVariable Integer id_ycf_yz) {
        Map<String, Object> response = new HashMap<>();
        try {
            int updated = service.updateStatus_ycf_yz(id_ycf_yz, "paid");
            if (updated > 0) {
                response.put("code_ycf_yz", 200);
                response.put("msg_ycf_yz", "缴费成功");
            } else {
                response.put("code_ycf_yz", 400);
                response.put("msg_ycf_yz", "账单不存在或已缴费");
            }
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("code_ycf_yz", 500);
            response.put("msg_ycf_yz", "服务器错误：" + e.getMessage());
            return ResponseEntity.internalServerError().body(response);
        }
    }
}