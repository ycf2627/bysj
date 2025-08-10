package com.ycfyz.dormitory.service.impl;

import com.ycfyz.dormitory.dao.FeeBillMapper;
import com.ycfyz.dormitory.entity.FeeBill;
import com.ycfyz.dormitory.entity.FeePayment;
import com.ycfyz.dormitory.entity.Student;
import com.ycfyz.dormitory.service.FeeBillService;
import com.ycfyz.dormitory.service.FeePaymentService;
import com.ycfyz.dormitory.service.StudentService;
import com.ycfyz.dormitory.service.DormService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class FeeBillServiceImpl implements FeeBillService {
    @Autowired
    private FeeBillMapper mapper;
    @Autowired
    private FeePaymentService feePaymentService;
    @Autowired
    private StudentService studentService;
    @Autowired
    private DormService dormService;

    @Override
    public List<FeeBill> getByDormId_ycf_yz(Integer dormId) {
        return mapper.findByDormId_ycf_yz(dormId);
    }

    @Override
    @Transactional
    public boolean save_ycf_yz(FeeBill bill) {
        // 保存账单
        boolean ok = mapper.save_ycf_yz(bill) > 0;
        if (ok && bill.getDorm_id_ycf_yz() != null && bill.getId_ycf_yz() != null) {
            // 获取宿舍余额
            Double balance = dormService.getBalance_ycf_yz(bill.getDorm_id_ycf_yz());
            if (balance != null && balance >= bill.getAmount_ycf_yz()) {
                // 余额足够，直接扣费
                dormService.updateBalance_ycf_yz(bill.getDorm_id_ycf_yz(), balance - bill.getAmount_ycf_yz());
                bill.setStatus_ycf_yz("paid");
                mapper.updateStatus_ycf_yz(bill.getId_ycf_yz(), "paid");
            } else {
                // 余额不足，记为欠费
                bill.setStatus_ycf_yz("pending");
                mapper.updateStatus_ycf_yz(bill.getId_ycf_yz(), "pending");
            }
            // 获取该宿舍所有学生
            List<Student> students = studentService.getByDormId_ycf_yz(bill.getDorm_id_ycf_yz());
            for (Student stu : students) {
                FeePayment payment = new FeePayment();
                payment.setBill_id_ycf_yz(bill.getId_ycf_yz());
                payment.setStudent_id_ycf_yz(stu.getStudent_id_ycf_yz());
                payment.setName_ycf_yz(stu.getName_ycf_yz());
                payment.setAmount_ycf_yz(bill.getAmount_ycf_yz());
                payment.setStatus_ycf_yz("unpaid");
                payment.setPay_time_ycf_yz(null);
                feePaymentService.save_ycf_yz(payment);
            }
        }
        return ok;
    }

    @Override
    @Transactional
    public boolean deleteById_ycf_yz(Integer id_ycf_yz) {
        // 1. 删除相关缴费记录
        feePaymentService.deleteByBillId_ycf_yz(id_ycf_yz);
        // 2. 删除账单
        return mapper.deleteById_ycf_yz(id_ycf_yz) > 0;
    }

    @Override
    public int updateStatus_ycf_yz(Integer id_ycf_yz, String status_ycf_yz) {
        return mapper.updateStatus_ycf_yz(id_ycf_yz, status_ycf_yz);
    }

    // 新增方法：充值后自动补扣未结清账单
    @Transactional
    public void autoSettlePendingBills_ycf_yz(Integer dormId) {
        List<FeeBill> bills = mapper.findByDormId_ycf_yz(dormId);
        Double balance = dormService.getBalance_ycf_yz(dormId);
        for (FeeBill bill : bills) {
            if ("pending".equals(bill.getStatus_ycf_yz()) && balance >= bill.getAmount_ycf_yz()) {
                dormService.updateBalance_ycf_yz(dormId, balance - bill.getAmount_ycf_yz());
                mapper.updateStatus_ycf_yz(bill.getId_ycf_yz(), "paid");
                balance -= bill.getAmount_ycf_yz();
            }
        }
    }
}