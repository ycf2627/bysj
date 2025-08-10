package com.ycfyz.dormitory.service;

import com.ycfyz.dormitory.entity.FeeBillType;
import java.util.List;

public interface FeeBillTypeService {
    List<FeeBillType> findAll_ycf_yz();

    FeeBillType findById_ycf_yz(Integer id_ycf_yz);

    boolean insert_ycf_yz(FeeBillType type);

    boolean update_ycf_yz(FeeBillType type);

    boolean deleteById_ycf_yz(Integer id_ycf_yz);
}