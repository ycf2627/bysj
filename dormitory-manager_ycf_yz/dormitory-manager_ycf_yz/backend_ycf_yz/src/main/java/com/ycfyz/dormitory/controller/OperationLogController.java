package com.ycfyz.dormitory.controller;

import com.ycfyz.dormitory.common.Result;
import com.ycfyz.dormitory.entity.OperationLog;
import com.ycfyz.dormitory.service.OperationLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.List;

@RestController
@RequestMapping("/api/operation_logs_ycf_yz")
public class OperationLogController {
    @Autowired
    private OperationLogService operationLogService;

    @GetMapping
    public Result<List<OperationLog>> getAll_ycf_yz(@RequestParam(value = "page", required = false) Integer page,
            @RequestParam(value = "size", required = false) Integer size) {
        List<OperationLog> logs = operationLogService.getAll_ycf_yz();
        if (logs == null)
            logs = java.util.Collections.emptyList();
        return Result.success(logs);
    }
}