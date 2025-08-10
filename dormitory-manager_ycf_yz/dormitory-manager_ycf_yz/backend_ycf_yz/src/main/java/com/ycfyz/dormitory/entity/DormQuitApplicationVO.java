package com.ycfyz.dormitory.entity;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class DormQuitApplicationVO {
    private Integer id_ycf_yz;
    private Integer student_id_ycf_yz;
    private String student_name_ycf_yz;
    private String student_id_card_ycf_yz;
    private String dorm_room_ycf_yz;
    private String reason_ycf_yz;
    private String status_ycf_yz;
    private String comment_ycf_yz;
    private LocalDateTime created_at_ycf_yz;
    private LocalDateTime handled_at_ycf_yz;
}