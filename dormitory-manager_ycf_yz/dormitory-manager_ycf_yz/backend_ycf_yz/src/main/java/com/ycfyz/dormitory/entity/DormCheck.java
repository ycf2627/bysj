package com.ycfyz.dormitory.entity;

import lombok.Data;
import java.util.Date;

@Data
public class DormCheck {
    private Integer id_ycf_yz;
    private String student_id_ycf_yz;
    private Date check_time_ycf_yz;
    private Double latitude_ycf_yz;
    private Double longitude_ycf_yz;
    private String location_ycf_yz;
    private Integer dorm_id_ycf_yz; // 宿舍ID_ycf_yz
}