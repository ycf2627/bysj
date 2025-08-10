package com.ycfyz.dormitory.dao;

import com.ycfyz.dormitory.entity.Dorm;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;
import java.util.Map;

@Mapper
public interface DormMapper {
        Dorm findById_ycf_yz(@Param("id_ycf_yz") Integer id_ycf_yz);

        List<Dorm> findAll_ycf_yz();

        List<Dorm> findByBuilding_ycf_yz(@Param("building_ycf_yz") String building_ycf_yz);

        List<Dorm> findByFloor_ycf_yz(@Param("building_ycf_yz") String building_ycf_yz,
                        @Param("floor_ycf_yz") Integer floor_ycf_yz);

        int insert_ycf_yz(Dorm dorm);

        int update_ycf_yz(Dorm dorm);

        int deleteById_ycf_yz(@Param("id_ycf_yz") Integer id_ycf_yz);

        int updateStatus_ycf_yz(@Param("id_ycf_yz") Integer id_ycf_yz,
                        @Param("status_ycf_yz") String status_ycf_yz);

        List<Dorm> findAvailable_ycf_yz();

        List<Dorm> findLiveDorms_ycf_yz();

        List<Map<String, Object>> getScoreStats();

        List<Map<String, Object>> getDormStatistics_ycf_yz();

        List<String> getAllBuildings_ycf_yz();

        Double getBalance_ycf_yz(@Param("id_ycf_yz") Integer id_ycf_yz);

        int updateBalance_ycf_yz(@Param("id_ycf_yz") Integer id_ycf_yz, @Param("balance_ycf_yz") Double balance_ycf_yz);

        int recharge_ycf_yz(@Param("id_ycf_yz") Integer id_ycf_yz, @Param("amount_ycf_yz") Double amount_ycf_yz);

        List<Map<String, Object>> getDormRechargeStats_ycf_yz(@Param("dorm_id_ycf_yz") Integer dorm_id_ycf_yz);

        int insertRechargeRecord_ycf_yz(@Param("dorm_id_ycf_yz") Integer dorm_id_ycf_yz,
                        @Param("student_id_ycf_yz") Integer student_id_ycf_yz,
                        @Param("amount_ycf_yz") Double amount_ycf_yz);

        List<Map<String, Object>> getRechargeRecords_ycf_yz(@Param("dorm_id_ycf_yz") Integer dorm_id_ycf_yz);
}