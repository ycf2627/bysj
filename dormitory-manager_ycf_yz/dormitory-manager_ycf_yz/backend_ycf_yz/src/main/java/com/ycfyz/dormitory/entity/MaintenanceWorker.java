package com.ycfyz.dormitory.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MaintenanceWorker {
    private Integer id_ycf_yz;
    private String name_ycf_yz;
    private String phone_ycf_yz;
    private String specialty_ycf_yz;
    private String password_ycf_yz;
}