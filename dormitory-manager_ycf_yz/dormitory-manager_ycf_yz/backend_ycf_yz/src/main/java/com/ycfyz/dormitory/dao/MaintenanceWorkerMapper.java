package com.ycfyz.dormitory.dao;

import com.ycfyz.dormitory.entity.MaintenanceWorker;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface MaintenanceWorkerMapper {
    MaintenanceWorker findById_ycf_yz(@Param("id_ycf_yz") Integer id_ycf_yz);

    List<MaintenanceWorker> findAll_ycf_yz();

    MaintenanceWorker findByPhoneAndPassword_ycf_yz(@Param("phone_ycf_yz") String phone_ycf_yz,
            @Param("password_ycf_yz") String password_ycf_yz);

    int insert_ycf_yz(MaintenanceWorker worker);

    int update_ycf_yz(MaintenanceWorker worker);

    int deleteById_ycf_yz(@Param("id_ycf_yz") Integer id_ycf_yz);

    MaintenanceWorker findByPhone_ycf_yz(@Param("phone_ycf_yz") String phone_ycf_yz);
}