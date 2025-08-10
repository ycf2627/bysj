package com.ycfyz.dormitory.service.impl;

import com.ycfyz.dormitory.dao.FeeBillTypeMapper;
import com.ycfyz.dormitory.entity.FeeBillType;
import com.ycfyz.dormitory.service.FeeBillTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class FeeBillTypeServiceImpl implements FeeBillTypeService {
    @Autowired
    private FeeBillTypeMapper mapper;

    @Override
    public List<FeeBillType> findAll_ycf_yz() {
        return mapper.findAll_ycf_yz();
    }

    @Override
    public FeeBillType findById_ycf_yz(Integer id_ycf_yz) {
        return mapper.findById_ycf_yz(id_ycf_yz);
    }

    @Override
    public boolean insert_ycf_yz(FeeBillType type) {
        return mapper.insert_ycf_yz(type) > 0;
    }

    @Override
    public boolean update_ycf_yz(FeeBillType type) {
        return mapper.update_ycf_yz(type) > 0;
    }

    @Override
    public boolean deleteById_ycf_yz(Integer id_ycf_yz) {
        return mapper.deleteById_ycf_yz(id_ycf_yz) > 0;
    }
}