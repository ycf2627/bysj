package com.ycfyz.dormitory.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.util.Date;

@Data
@TableName("dorm_notices_ycf_yz")
public class DormNotice {
    @TableId(value = "id_ycf_yz", type = IdType.AUTO)
    private Integer id_ycf_yz;
    private String title_ycf_yz;
    private String content_ycf_yz;
    private String type_ycf_yz;
    private Integer publish_by_ycf_yz;
    private String target_type_ycf_yz;
    private Integer target_id_ycf_yz;
    private String status_ycf_yz;
    private Date created_at_ycf_yz;
    private Date updated_at_ycf_yz;
}