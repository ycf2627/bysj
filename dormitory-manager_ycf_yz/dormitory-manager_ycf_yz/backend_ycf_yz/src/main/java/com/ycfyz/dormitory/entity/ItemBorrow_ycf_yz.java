package com.ycfyz.dormitory.entity;

import lombok.Data;

@Data
public class ItemBorrow_ycf_yz {
    private Long id_ycf_yz;
    private String student_id_ycf_yz;
    private Long item_id_ycf_yz;
    private String borrow_time_ycf_yz;
    private String expected_return_time_ycf_yz;
    private String actual_return_time_ycf_yz;
    private String status_ycf_yz; // 借用中/已归还/已逾期
    private String create_time_ycf_yz;
    private String update_time_ycf_yz;
}