package com.ycfyz.dormitory.entity;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class SanitationTask {
    private Integer id_ycf_yz;
    private Integer dorm_id_ycf_yz;
    private String student_id_ycf_yz;
    private Integer week_ycf_yz;
    private String remark_ycf_yz;
    private String image_path_ycf_yz;
    private String status_ycf_yz; // pending/finished
    private LocalDateTime create_time_ycf_yz;
    private LocalDateTime update_time_ycf_yz;
}