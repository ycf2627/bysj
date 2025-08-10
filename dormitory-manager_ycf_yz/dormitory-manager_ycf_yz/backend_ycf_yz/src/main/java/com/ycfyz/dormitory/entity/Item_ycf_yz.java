package com.ycfyz.dormitory.entity;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class Item_ycf_yz {
    private Long id_ycf_yz;
    private Long dorm_id_ycf_yz;
    private String name_ycf_yz;
    private Integer count_ycf_yz;
    private String status_ycf_yz;
    private LocalDateTime create_time_ycf_yz;
    private LocalDateTime update_time_ycf_yz;
}