package com.ycfyz.dormitory.entity;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class FeeBill {
    private Integer id_ycf_yz;
    private Integer dorm_id_ycf_yz;
    private String type_ycf_yz; // 水费/电费/其他
    private Double amount_ycf_yz;
    private String period_ycf_yz; // 账单周期，如2024-06
    private LocalDateTime create_time_ycf_yz;
    private String status_ycf_yz; // 账单状态：pending/paid/cancelled
}