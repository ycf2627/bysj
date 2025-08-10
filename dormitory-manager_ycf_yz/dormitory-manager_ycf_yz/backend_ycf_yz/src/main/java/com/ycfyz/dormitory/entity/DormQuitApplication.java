package com.ycfyz.dormitory.entity;

import lombok.Data;

@Data
public class DormQuitApplication {
    private Integer id_ycf_yz;
    private String student_id_ycf_yz;
    private Integer dorm_id_ycf_yz;
    private String reason_ycf_yz;
    private String status_ycf_yz; // pending/approved/rejected
    private String comment_ycf_yz;
    private java.time.LocalDateTime created_at_ycf_yz;
    private java.time.LocalDateTime updated_at_ycf_yz;
    private java.time.LocalDateTime handled_at_ycf_yz;
}