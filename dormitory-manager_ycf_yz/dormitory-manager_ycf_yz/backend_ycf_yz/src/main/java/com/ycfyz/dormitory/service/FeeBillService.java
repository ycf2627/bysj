package com.ycfyz.dormitory.service;

import com.ycfyz.dormitory.entity.FeeBill;
import java.util.List;

public interface FeeBillService {
    List<FeeBill> getByDormId_ycf_yz(Integer dormId);

    boolean save_ycf_yz(FeeBill bill);

    boolean deleteById_ycf_yz(Integer id_ycf_yz);

    int updateStatus_ycf_yz(Integer id_ycf_yz, String status_ycf_yz);
}