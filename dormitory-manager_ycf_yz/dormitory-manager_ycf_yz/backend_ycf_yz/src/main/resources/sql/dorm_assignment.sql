CREATE TABLE IF NOT EXISTS `dorm_assignment` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `student_id` bigint(20) NOT NULL COMMENT '学生ID',
  `building_number` varchar(20) NOT NULL COMMENT '楼号',
  `room_number` varchar(20) NOT NULL COMMENT '房间号',
  `bed_number` varchar(20) NOT NULL COMMENT '床位号',
  `status` tinyint(4) NOT NULL DEFAULT '0' COMMENT '状态：0-待确认，1-已确认，2-已拒绝',
  `remark` varchar(200) DEFAULT NULL COMMENT '备注',
  `assign_time` datetime NOT NULL COMMENT '分配时间',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_student_id` (`student_id`),
  KEY `idx_status` (`status`),
  KEY `idx_create_time` (`create_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='宿舍分配表'; 