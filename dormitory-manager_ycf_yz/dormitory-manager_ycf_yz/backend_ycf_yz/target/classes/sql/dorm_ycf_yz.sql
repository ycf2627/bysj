CREATE TABLE dorm_ycf_yz (
    id_ycf_yz INT PRIMARY KEY AUTO_INCREMENT,
    building_ycf_yz VARCHAR(50) NOT NULL,
    room_number_ycf_yz VARCHAR(20) NOT NULL,
    capacity_ycf_yz INT NOT NULL,
    current_occupancy_ycf_yz INT NOT NULL DEFAULT 0,
    status_ycf_yz VARCHAR(20) NOT NULL DEFAULT 'AVAILABLE',
    UNIQUE KEY uk_building_room_ycf_yz (building_ycf_yz, room_number_ycf_yz)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4; 