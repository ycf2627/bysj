package com.ycfyz.dormitory.service;

import com.ycfyz.dormitory.entity.OperationLog;
import java.util.List;

public interface OperationLogService {
    List<OperationLog> getAll_ycf_yz();

    boolean save_ycf_yz(OperationLog log);
}