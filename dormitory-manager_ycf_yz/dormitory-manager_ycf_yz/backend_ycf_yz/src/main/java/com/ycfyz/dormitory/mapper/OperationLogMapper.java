package com.ycfyz.dormitory.mapper;

import com.ycfyz.dormitory.entity.OperationLog;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface OperationLogMapper {
    List<OperationLog> getAll_ycf_yz();

    int insert_ycf_yz(OperationLog log);
}