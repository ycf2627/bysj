package com.ycfyz.dormitory.service.impl;

import com.ycfyz.dormitory.entity.OperationLog;
import com.ycfyz.dormitory.mapper.OperationLogMapper;
import com.ycfyz.dormitory.service.OperationLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class OperationLogServiceImpl implements OperationLogService {
    @Autowired
    private OperationLogMapper operationLogMapper;

    @Override
    public List<OperationLog> getAll_ycf_yz() {
        List<OperationLog> logs = operationLogMapper.getAll_ycf_yz();
        return logs == null ? java.util.Collections.emptyList() : logs;
    }

    @Override
    public boolean save_ycf_yz(OperationLog log) {
        return operationLogMapper.insert_ycf_yz(log) > 0;
    }
}