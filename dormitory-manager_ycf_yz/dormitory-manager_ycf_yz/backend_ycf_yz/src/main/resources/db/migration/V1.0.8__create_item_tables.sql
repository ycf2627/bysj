-- 物品表
CREATE TABLE item_ycf_yz (
    id_ycf_yz BIGINT PRIMARY KEY AUTO_INCREMENT,
    dorm_id_ycf_yz BIGINT NOT NULL COMMENT '所属宿舍ID',
    name_ycf_yz VARCHAR(50) NOT NULL COMMENT '物品名称',
    count_ycf_yz INT NOT NULL DEFAULT 1 COMMENT '数量',
    status_ycf_yz VARCHAR(20) NOT NULL DEFAULT 'available' COMMENT '状态：available-可借用，borrowed-已借出',
    create_time_ycf_yz DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time_ycf_yz DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    FOREIGN KEY (dorm_id_ycf_yz) REFERENCES dorm_ycf_yz(id_ycf_yz)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='物品表';

-- 物品借用记录表
CREATE TABLE item_borrow_ycf_yz (
    id_ycf_yz BIGINT PRIMARY KEY AUTO_INCREMENT,
    item_id_ycf_yz BIGINT NOT NULL COMMENT '物品ID',
    student_id_ycf_yz BIGINT NOT NULL COMMENT '借用人ID',
    status_ycf_yz VARCHAR(20) NOT NULL DEFAULT 'borrowed' COMMENT '状态：borrowed-借用中，returned-已归还',
    borrow_time_ycf_yz DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '借用时间',
    return_time_ycf_yz DATETIME COMMENT '归还时间',
    create_time_ycf_yz DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time_ycf_yz DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    FOREIGN KEY (item_id_ycf_yz) REFERENCES item_ycf_yz(id_ycf_yz),
    FOREIGN KEY (student_id_ycf_yz) REFERENCES student_ycf_yz(id_ycf_yz)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='物品借用记录表'; 