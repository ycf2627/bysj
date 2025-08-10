package com.ycfyz.dormitory.service;

import com.ycfyz.dormitory.entity.MaintenanceWorker;
import java.util.List;

public interface MaintenanceWorkerService {
    MaintenanceWorker getById_ycf_yz(Integer id_ycf_yz);

    List<MaintenanceWorker> getAll_ycf_yz();

    boolean save_ycf_yz(MaintenanceWorker worker);

    boolean update_ycf_yz(MaintenanceWorker worker);

    boolean deleteById_ycf_yz(Integer id_ycf_yz);

    MaintenanceWorker login_ycf_yz(String phone_ycf_yz, String password_ycf_yz);
}