package com.ycfyz.dormitory.service.impl;

import com.ycfyz.dormitory.dao.MaintenanceWorkerMapper;
import com.ycfyz.dormitory.entity.MaintenanceWorker;
import com.ycfyz.dormitory.service.MaintenanceWorkerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class MaintenanceWorkerServiceImpl implements MaintenanceWorkerService {

    @Autowired
    private MaintenanceWorkerMapper maintenanceWorkerMapper;

    @Override
    public MaintenanceWorker getById_ycf_yz(Integer id_ycf_yz) {
        return maintenanceWorkerMapper.findById_ycf_yz(id_ycf_yz);
    }

    @Override
    public List<MaintenanceWorker> getAll_ycf_yz() {
        return maintenanceWorkerMapper.findAll_ycf_yz();
    }

    @Override
    @Transactional
    public boolean save_ycf_yz(MaintenanceWorker worker) {
        return maintenanceWorkerMapper.insert_ycf_yz(worker) > 0;
    }

    @Override
    @Transactional
    public boolean update_ycf_yz(MaintenanceWorker worker) {
        return maintenanceWorkerMapper.update_ycf_yz(worker) > 0;
    }

    @Override
    @Transactional
    public boolean deleteById_ycf_yz(Integer id_ycf_yz) {
        return maintenanceWorkerMapper.deleteById_ycf_yz(id_ycf_yz) > 0;
    }

    @Override
    public MaintenanceWorker login_ycf_yz(String phone_ycf_yz, String password_ycf_yz) {
        return maintenanceWorkerMapper.findByPhoneAndPassword_ycf_yz(phone_ycf_yz, password_ycf_yz);
    }
}