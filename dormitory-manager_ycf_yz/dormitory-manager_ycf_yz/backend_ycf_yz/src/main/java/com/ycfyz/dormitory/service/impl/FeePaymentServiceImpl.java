package com.ycfyz.dormitory.service.impl;

import com.ycfyz.dormitory.dao.FeePaymentMapper;
import com.ycfyz.dormitory.dao.FeeBillMapper;
import com.ycfyz.dormitory.entity.FeePayment;
import com.ycfyz.dormitory.service.FeePaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class FeePaymentServiceImpl implements FeePaymentService {
    @Autowired
    private FeePaymentMapper mapper;
    @Autowired
    private FeeBillMapper feeBillMapper;

    @Override
    public List<FeePayment> getByDormId_ycf_yz(Integer dormId) {
        return mapper.findByDormId_ycf_yz(dormId);
    }

    @Override
    public List<FeePayment> getByStudentId_ycf_yz(String studentId) {
        return mapper.findByStudentId_ycf_yz(studentId);
    }

    @Override
    public boolean update_ycf_yz(FeePayment feePayment) {
        return mapper.update_ycf_yz(feePayment) > 0;
    }

    @Override
    public boolean save_ycf_yz(FeePayment feePayment) {
        return mapper.save_ycf_yz(feePayment) > 0;
    }

    @Override
    public FeePayment getById_ycf_yz(Integer id) {
        return mapper.findById_ycf_yz(id);
    }

    @Override
    public boolean payFee_ycf_yz(Integer id_ycf_yz) {
        boolean ok = mapper.payFee_ycf_yz(id_ycf_yz) > 0;
        if (ok) {
            FeePayment payment = mapper.findById_ycf_yz(id_ycf_yz);
            if (payment != null) {
                Integer billId = payment.getBill_id_ycf_yz();
                List<FeePayment> payments = mapper.findByBillId_ycf_yz(billId);
                boolean allPaid = payments != null && payments.size() > 0
                        && payments.stream().allMatch(p -> "paid".equals(p.getStatus_ycf_yz()));
                if (allPaid) {
                    feeBillMapper.updateStatus_ycf_yz(billId, "paid");
                }
            }
        }
        return ok;
    }

    @Override
    public boolean payAll_ycf_yz(Integer billId, String payerId) {
        boolean ok = mapper.payAll_ycf_yz(billId, payerId) > 0;
        if (ok) {
            List<FeePayment> payments = mapper.findByBillId_ycf_yz(billId);
            boolean allPaid = payments != null && payments.size() > 0
                    && payments.stream().allMatch(p -> "paid".equals(p.getStatus_ycf_yz()));
            if (allPaid) {
                feeBillMapper.updateStatus_ycf_yz(billId, "paid");
            }
        }
        return ok;
    }

    @Override
    public boolean deleteByBillId_ycf_yz(Integer billId_ycf_yz) {
        return mapper.deleteByBillId_ycf_yz(billId_ycf_yz) > 0;
    }

    @Override
    public List<FeePayment> getByBillId_ycf_yz(Integer billId_ycf_yz) {
        return mapper.findByBillId_ycf_yz(billId_ycf_yz);
    }
}