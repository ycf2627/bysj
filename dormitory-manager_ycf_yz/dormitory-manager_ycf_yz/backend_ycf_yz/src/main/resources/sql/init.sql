CREATE DATABASE IF NOT EXISTS dormitory_manager_ycf_yz;
USE dormitory_manager_ycf_yz;

-- 管理员表
CREATE TABLE IF NOT EXISTS admins_ycf_yz (
    id_ycf_yz INT PRIMARY KEY AUTO_INCREMENT,
    username_ycf_yz VARCHAR(50) UNIQUE NOT NULL,
    password_ycf_yz VARCHAR(255) NOT NULL,
    role_ycf_yz VARCHAR(20) DEFAULT 'admin',
    salt_ycf_yz VARCHAR(255)
);

-- 维修工表
CREATE TABLE IF NOT EXISTS maintenance_workers_ycf_yz (
    id_ycf_yz INT PRIMARY KEY AUTO_INCREMENT,
    name_ycf_yz VARCHAR(50) NOT NULL,
    phone_ycf_yz VARCHAR(20) NOT NULL,
    specialty_ycf_yz VARCHAR(100)
);

-- 宿舍表
CREATE TABLE IF NOT EXISTS dorms_ycf_yz (
    id_ycf_yz INT PRIMARY KEY AUTO_INCREMENT,
    building_ycf_yz VARCHAR(50) NOT NULL,
    room_ycf_yz VARCHAR(20) NOT NULL,
    capacity_ycf_yz INT DEFAULT 4,
    floor_ycf_yz INT,
    type_ycf_yz VARCHAR(20),
    status_ycf_yz VARCHAR(20) DEFAULT 'available'
);

CREATE TABLE IF NOT EXISTS students_ycf_yz (
    id_ycf_yz INT PRIMARY KEY AUTO_INCREMENT,
    student_id_ycf_yz VARCHAR(50) UNIQUE NOT NULL,
    name_ycf_yz VARCHAR(50) NOT NULL,
    class_ycf_yz VARCHAR(50) NOT NULL,
    phone_ycf_yz VARCHAR(20),
    password_ycf_yz VARCHAR(255) NOT NULL,
    dorm_id_ycf_yz INT,
    gender_ycf_yz VARCHAR(10),
    email_ycf_yz VARCHAR(100),
    status_ycf_yz VARCHAR(20) DEFAULT 'active',
    created_at_ycf_yz DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (dorm_id_ycf_yz) REFERENCES dorms_ycf_yz(id_ycf_yz)
);

-- 归宿登记表
CREATE TABLE IF NOT EXISTS dorm_checks_ycf_yz (
    id_ycf_yz INT PRIMARY KEY AUTO_INCREMENT,
    student_id_ycf_yz INT NOT NULL,
    check_time_ycf_yz DATETIME DEFAULT CURRENT_TIMESTAMP,
    latitude_ycf_yz DOUBLE,
    longitude_ycf_yz DOUBLE,
    FOREIGN KEY (student_id_ycf_yz) REFERENCES students_ycf_yz(id_ycf_yz)
);

-- 打扫登记表
CREATE TABLE IF NOT EXISTS cleaning_records_ycf_yz (
    id_ycf_yz INT PRIMARY KEY AUTO_INCREMENT,
    student_id_ycf_yz INT NOT NULL,
    dorm_id_ycf_yz INT NOT NULL,
    cleaning_date_ycf_yz DATE NOT NULL,
    image_path_ycf_yz VARCHAR(255),
    score_ycf_yz INT DEFAULT NULL,
    comment_ycf_yz VARCHAR(255) DEFAULT NULL,
    created_at_ycf_yz DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at_ycf_yz DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (student_id_ycf_yz) REFERENCES students_ycf_yz(id_ycf_yz),
    FOREIGN KEY (dorm_id_ycf_yz) REFERENCES dorms_ycf_yz(id_ycf_yz),
    UNIQUE KEY uniq_dorm_date (dorm_id_ycf_yz, cleaning_date_ycf_yz)
);

-- 报修表
CREATE TABLE IF NOT EXISTS repairs_ycf_yz (
    id_ycf_yz INT PRIMARY KEY AUTO_INCREMENT,
    student_id_ycf_yz INT NOT NULL,
    description_ycf_yz TEXT NOT NULL,
    image_path_ycf_yz VARCHAR(255),
    status_ycf_yz VARCHAR(20) DEFAULT 'pending',
    repair_type_ycf_yz VARCHAR(50),
    priority_ycf_yz INT DEFAULT 0,
    estimated_completion_ycf_yz DATETIME,
    created_at_ycf_yz DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at_ycf_yz DATETIME DEFAULT CURRENT_TIMESTAMP,
    worker_id_ycf_yz INT,
    FOREIGN KEY (student_id_ycf_yz) REFERENCES students_ycf_yz(id_ycf_yz),
    FOREIGN KEY (worker_id_ycf_yz) REFERENCES maintenance_workers_ycf_yz(id_ycf_yz)
);

-- 宿舍分配表
CREATE TABLE IF NOT EXISTS dorm_assignments_ycf_yz (
    id_ycf_yz INT PRIMARY KEY AUTO_INCREMENT,
    student_id_ycf_yz INT NOT NULL UNIQUE,
    dorm_id_ycf_yz INT NOT NULL,
    assigned_by_ycf_yz INT,
    assigned_at_ycf_yz DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (student_id_ycf_yz) REFERENCES students_ycf_yz(id_ycf_yz),
    FOREIGN KEY (dorm_id_ycf_yz) REFERENCES dorms_ycf_yz(id_ycf_yz),
    FOREIGN KEY (assigned_by_ycf_yz) REFERENCES admins_ycf_yz(id_ycf_yz)
);

-- 宿舍公告表
CREATE TABLE IF NOT EXISTS dorm_notices_ycf_yz (
    id_ycf_yz INT PRIMARY KEY AUTO_INCREMENT,
    title_ycf_yz VARCHAR(100) NOT NULL,
    content_ycf_yz TEXT NOT NULL,
    type_ycf_yz VARCHAR(20) NOT NULL,
    publish_by_ycf_yz INT NOT NULL,
    target_type_ycf_yz VARCHAR(20) NOT NULL,
    target_id_ycf_yz INT,
    status_ycf_yz VARCHAR(20) DEFAULT 'active',
    created_at_ycf_yz DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at_ycf_yz DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (publish_by_ycf_yz) REFERENCES admins_ycf_yz(id_ycf_yz)
);

-- 公告阅读记录表
CREATE TABLE IF NOT EXISTS notice_reads_ycf_yz (
    id_ycf_yz INT PRIMARY KEY AUTO_INCREMENT,
    notice_id_ycf_yz INT NOT NULL,
    student_id_ycf_yz INT NOT NULL,
    read_at_ycf_yz DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (notice_id_ycf_yz) REFERENCES dorm_notices_ycf_yz(id_ycf_yz),
    FOREIGN KEY (student_id_ycf_yz) REFERENCES students_ycf_yz(id_ycf_yz)
);

-- 宿舍调换申请表
CREATE TABLE IF NOT EXISTS dorm_swap_applications_ycf_yz (
    id_ycf_yz INT PRIMARY KEY AUTO_INCREMENT,
    student_id_ycf_yz INT NOT NULL,
    current_dorm_id_ycf_yz INT NOT NULL,
    target_dorm_id_ycf_yz INT NOT NULL,
    reason_ycf_yz TEXT NOT NULL,
    status_ycf_yz VARCHAR(20) DEFAULT 'pending',
    handled_by_ycf_yz INT,
    handled_at_ycf_yz DATETIME,
    created_at_ycf_yz DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at_ycf_yz DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (student_id_ycf_yz) REFERENCES students_ycf_yz(id_ycf_yz),
    FOREIGN KEY (current_dorm_id_ycf_yz) REFERENCES dorms_ycf_yz(id_ycf_yz),
    FOREIGN KEY (target_dorm_id_ycf_yz) REFERENCES dorms_ycf_yz(id_ycf_yz),
    FOREIGN KEY (handled_by_ycf_yz) REFERENCES admins_ycf_yz(id_ycf_yz)
);

-- 调换申请附件表
CREATE TABLE IF NOT EXISTS swap_attachments_ycf_yz (
    id_ycf_yz INT PRIMARY KEY AUTO_INCREMENT,
    application_id_ycf_yz INT NOT NULL,
    file_path_ycf_yz VARCHAR(255) NOT NULL,
    file_type_ycf_yz VARCHAR(50) NOT NULL,
    created_at_ycf_yz DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (application_id_ycf_yz) REFERENCES dorm_swap_applications_ycf_yz(id_ycf_yz)
);

CREATE TABLE IF NOT EXISTS operation_logs_ycf_yz (
    id_ycf_yz INT PRIMARY KEY AUTO_INCREMENT,
    operator_id_ycf_yz INT NOT NULL,
    operation_type_ycf_yz VARCHAR(50) NOT NULL,
    operation_content_ycf_yz TEXT,
    ip_address_ycf_yz VARCHAR(50),
    created_at_ycf_yz DATETIME DEFAULT CURRENT_TIMESTAMP
);

-- 创建索引
CREATE INDEX idx_student_id ON students_ycf_yz(student_id_ycf_yz);
CREATE INDEX idx_dorm_id ON students_ycf_yz(dorm_id_ycf_yz);
CREATE INDEX idx_repair_status ON repairs_ycf_yz(status_ycf_yz);
CREATE INDEX idx_repair_student ON repairs_ycf_yz(student_id_ycf_yz);
CREATE INDEX idx_cleaning_date ON cleaning_records_ycf_yz(cleaning_date_ycf_yz);
CREATE INDEX idx_notice_target ON dorm_notices_ycf_yz(target_type_ycf_yz, target_id_ycf_yz);
CREATE INDEX idx_swap_status ON dorm_swap_applications_ycf_yz(status_ycf_yz);

-- 插入初始数据
INSERT INTO admins_ycf_yz (username_ycf_yz, password_ycf_yz, role_ycf_yz)
VALUES ('admin', 'admin123', 'admin');

INSERT INTO dorms_ycf_yz (building_ycf_yz, room_ycf_yz, capacity_ycf_yz, floor_ycf_yz, type_ycf_yz)
VALUES ('A', '101', 4, 1, '普通');

SET @dorm_id = LAST_INSERT_ID();

INSERT INTO students_ycf_yz (student_id_ycf_yz, name_ycf_yz, class_ycf_yz, phone_ycf_yz, password_ycf_yz, dorm_id_ycf_yz, gender_ycf_yz, email_ycf_yz)
VALUES ('20230001', '张三', '计科1班', '13800000000', '123456', @dorm_id, '男', 'zhangsan@example.com'); 