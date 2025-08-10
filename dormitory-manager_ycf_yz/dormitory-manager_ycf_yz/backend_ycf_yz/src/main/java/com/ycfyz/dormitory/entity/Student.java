package com.ycfyz.dormitory.entity;

import lombok.Data;

@Data
public class Student {
    private Integer id_ycf_yz;
    private String student_id_ycf_yz; // 学号
    private String name_ycf_yz; // 姓名
    private String password_ycf_yz; // 密码
    private String gender_ycf_yz; // 性别
    private String phone_ycf_yz; // 电话
    private String email_ycf_yz; // 邮箱
    private String college_ycf_yz; // 学院
    private String major_ycf_yz; // 专业
    private String grade_ycf_yz; // 年级
    private Integer dorm_id_ycf_yz; // 宿舍ID
    private String status_ycf_yz; // 状态（在校/离校）
    private String create_time_ycf_yz; // 创建时间
    private String update_time_ycf_yz; // 更新时间
    private String class_ycf_yz; // 班级
    private String avatar_ycf_yz; // 头像路径
}