package com.ycfyz.dormitory.entity;

import lombok.Data;
import java.util.Date;

@Data
public class DormRecharge {
    private Integer id_ycf_yz;
    private Integer dorm_id_ycf_yz;
    private Integer student_id_ycf_yz;
    private Double amount_ycf_yz;
    private Date recharge_time_ycf_yz;
}