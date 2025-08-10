package com.ycfyz.dormitory.service;

import java.util.List;
import java.util.Map;

public interface StatsService {
    List<Map<String, Object>> getLateRateStats();

    List<Map<String, Object>> getCleanRateStats();

    List<Map<String, Object>> getScoreStats();
}