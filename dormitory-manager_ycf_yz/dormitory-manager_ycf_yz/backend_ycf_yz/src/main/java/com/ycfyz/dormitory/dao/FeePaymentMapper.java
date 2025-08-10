package com.ycfyz.dormitory.dao;

import com.ycfyz.dormitory.entity.FeePayment;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface FeePaymentMapper {
    List<FeePayment> findByDormId_ycf_yz(@Param("dorm_id_ycf_yz") Integer dormId);

    List<FeePayment> findByStudentId_ycf_yz(@Param("student_id_ycf_yz") String studentId);

    int update_ycf_yz(FeePayment feePayment);

    int save_ycf_yz(FeePayment feePayment);

    FeePayment findById_ycf_yz(@Param("id_ycf_yz") Integer id);

    int payFee_ycf_yz(Integer id_ycf_yz);

    int payAll_ycf_yz(@Param("billId") Integer billId, @Param("payerId") String payerId);

    List<FeePayment> findByBillId_ycf_yz(@Param("bill_id_ycf_yz") Integer billId);

    int deleteByBillId_ycf_yz(@Param("bill_id_ycf_yz") Integer billId_ycf_yz);
}