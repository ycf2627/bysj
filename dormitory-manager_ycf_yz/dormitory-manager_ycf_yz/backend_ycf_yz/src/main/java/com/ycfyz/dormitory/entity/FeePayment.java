package com.ycfyz.dormitory.entity;

import lombok.Data;

@Data
public class FeePayment {
    private Integer id_ycf_yz;
    private Integer bill_id_ycf_yz;
    private String student_id_ycf_yz;
    private String name_ycf_yz;
    private Double amount_ycf_yz;
    private String status_ycf_yz; // paid/unpaid
    private String pay_time_ycf_yz;
    private String type_ycf_yz; // 账单类型
    private String period_ycf_yz; // 账单周期
}