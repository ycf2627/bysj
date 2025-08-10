package com.ycfyz.dormitory.service;

import com.ycfyz.dormitory.entity.FeePayment;
import java.util.List;

public interface FeePaymentService {
    boolean save_ycf_yz(FeePayment feePayment);

    List<FeePayment> getByDormId_ycf_yz(Integer dormId);

    List<FeePayment> getByStudentId_ycf_yz(String studentId);

    FeePayment getById_ycf_yz(Integer id);

    boolean update_ycf_yz(FeePayment feePayment);

    boolean payFee_ycf_yz(Integer id_ycf_yz);

    boolean payAll_ycf_yz(Integer billId, String payerId);

    boolean deleteByBillId_ycf_yz(Integer billId_ycf_yz);

    List<FeePayment> getByBillId_ycf_yz(Integer billId_ycf_yz);
}