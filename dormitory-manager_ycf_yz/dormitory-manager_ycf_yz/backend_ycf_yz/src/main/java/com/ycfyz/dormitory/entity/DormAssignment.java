package com.ycfyz.dormitory.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.util.Date;

@Data
@TableName("dorm_assignments_ycf_yz")
public class DormAssignment {
    @TableId(type = IdType.AUTO)
    private Integer id_ycf_yz;
    private Integer student_id_ycf_yz;
    private Integer dorm_id_ycf_yz;
    private Integer assigned_by_ycf_yz;
    private Date assigned_at_ycf_yz;
}