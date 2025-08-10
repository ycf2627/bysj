package com.ycfyz.dormitory.entity;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class DormSwapApplicationVO {
    private Integer id_ycf_yz;
    private Integer student_id_ycf_yz;
    private Integer current_dorm_id_ycf_yz;
    private Integer target_dorm_id_ycf_yz;
    private String reason_ycf_yz;
    private String status_ycf_yz;
    private Integer handled_by_ycf_yz;
    private LocalDateTime handled_at_ycf_yz;
    private LocalDateTime created_at_ycf_yz;
    private LocalDateTime updated_at_ycf_yz;
    private String comment_ycf_yz;
    private String current_dorm_name_ycf_yz;
    private String target_dorm_name_ycf_yz;
}