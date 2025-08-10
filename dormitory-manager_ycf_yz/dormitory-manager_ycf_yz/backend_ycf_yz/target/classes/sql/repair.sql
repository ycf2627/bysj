CREATE TABLE IF NOT EXISTS repair_ycf_yz (
    id_ycf_yz INT PRIMARY KEY AUTO_INCREMENT,
    dorm_id_ycf_yz INT NOT NULL COMMENT '宿舍ID',
    student_id_ycf_yz VARCHAR(20) NOT NULL COMMENT '报修学生学号',
    type_ycf_yz VARCHAR(20) NOT NULL COMMENT '维修类型（水电/家具/其他）',
    description_ycf_yz TEXT NOT NULL COMMENT '维修描述',
    status_ycf_yz VARCHAR(20) NOT NULL DEFAULT '待处理' COMMENT '维修状态（待处理/处理中/已完成）',
    repairman_ycf_yz VARCHAR(50) COMMENT '维修人员',
    report_time_ycf_yz DATETIME NOT NULL COMMENT '报修时间',
    handle_time_ycf_yz DATETIME COMMENT '处理时间',
    complete_time_ycf_yz DATETIME COMMENT '完成时间',
    remark_ycf_yz TEXT COMMENT '备注',
    create_time_ycf_yz DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time_ycf_yz DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    FOREIGN KEY (dorm_id_ycf_yz) REFERENCES dorm_ycf_yz(id_ycf_yz),
    FOREIGN KEY (student_id_ycf_yz) REFERENCES student_ycf_yz(student_id_ycf_yz)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='维修记录表'; 