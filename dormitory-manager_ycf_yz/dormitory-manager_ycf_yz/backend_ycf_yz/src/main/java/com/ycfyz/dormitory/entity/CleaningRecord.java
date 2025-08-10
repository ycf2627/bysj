package com.ycfyz.dormitory.entity;

import lombok.Data;

@Data
public class CleaningRecord {
    private Integer id_ycf_yz;
    private Integer student_id_ycf_yz;  // 改为Integer，存储学生的id_ycf_yz
    private Integer dorm_id_ycf_yz;
    private String cleaning_date_ycf_yz;
    private Integer score_ycf_yz;
    private String comment_ycf_yz;
    private String image_path_ycf_yz;
    private String created_at_ycf_yz;
    private String updated_at_ycf_yz;
}