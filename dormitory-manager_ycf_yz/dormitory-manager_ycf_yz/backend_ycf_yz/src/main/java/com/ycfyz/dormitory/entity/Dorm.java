package com.ycfyz.dormitory.entity;

import lombok.Data;

@Data
public class Dorm {
    private Integer id_ycf_yz;
    private String building_ycf_yz;
    private String room_ycf_yz;
    private Integer capacity_ycf_yz;
    private Integer floor_ycf_yz;
    private String type_ycf_yz;
    private String status_ycf_yz;
    private Integer occupied_ycf_yz;
    private Double balance_ycf_yz;
}