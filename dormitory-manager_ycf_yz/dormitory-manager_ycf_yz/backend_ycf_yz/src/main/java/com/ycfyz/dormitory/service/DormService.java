package com.ycfyz.dormitory.service;

import com.ycfyz.dormitory.entity.Dorm;
import java.util.List;
import java.util.Map;

public interface DormService {
    Dorm getById_ycf_yz(Integer id_ycf_yz);

    List<Dorm> getAll_ycf_yz();

    List<Dorm> getByBuilding_ycf_yz(String building_ycf_yz);

    List<Dorm> getByFloor_ycf_yz(String building_ycf_yz, Integer floor_ycf_yz);

    boolean save_ycf_yz(Dorm dorm);

    boolean update_ycf_yz(Dorm dorm);

    boolean deleteById_ycf_yz(Integer id_ycf_yz);

    boolean updateStatus_ycf_yz(Integer id_ycf_yz, String status_ycf_yz);

    List<Dorm> getAvailable_ycf_yz();

    List<Dorm> getLiveDorms_ycf_yz();

    List<Map<String, Object>> getDormStatistics_ycf_yz();

    List<String> getAllBuildings_ycf_yz();

    boolean createBuilding_ycf_yz(String building_ycf_yz);

    Double getBalance_ycf_yz(Integer id_ycf_yz);

    boolean updateBalance_ycf_yz(Integer id_ycf_yz, Double balance_ycf_yz);

    boolean recharge_ycf_yz(Integer id_ycf_yz, Double amount_ycf_yz, Integer student_id_ycf_yz);

    List<Map<String, Object>> getDormRechargeStats_ycf_yz(Integer dorm_id_ycf_yz);

    List<Map<String, Object>> getRechargeRecords_ycf_yz(Integer dorm_id_ycf_yz);
}