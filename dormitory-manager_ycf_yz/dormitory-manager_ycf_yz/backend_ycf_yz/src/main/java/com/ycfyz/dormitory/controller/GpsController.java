package com.ycfyz.dormitory.controller;

import com.ycfyz.dormitory.common.Result;
import com.ycfyz.dormitory.config.GpsConfig;
import com.ycfyz.dormitory.util.GpsUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@Tag(name = "GPS管理", description = "GPS位置相关接口")
@RestController
@RequestMapping("/api/gps")
public class GpsController {

    @Autowired
    private GpsConfig gpsConfig;

    @Autowired
    private RestTemplate restTemplate;

    @Operation(summary = "检查是否在宿舍范围内", description = "根据提供的经纬度检查是否在宿舍签到范围内")
    @PostMapping("/check")
    @PreAuthorize("hasRole('STUDENT')")
    public Result<Map<String, Object>> checkLocation(@RequestParam double latitude,
            @RequestParam double longitude) {
        boolean isInRange = GpsUtil.isInRange(
                latitude, longitude,
                gpsConfig.getDormLatitude(), gpsConfig.getDormLongitude(),
                gpsConfig.getCheckRadius());

        double distance = GpsUtil.calculateDistance(
                latitude, longitude,
                gpsConfig.getDormLatitude(), gpsConfig.getDormLongitude());

        Map<String, Object> result = new HashMap<>();
        result.put("isInRange", isInRange);
        result.put("distance", distance);
        result.put("dormLocation", new double[] { gpsConfig.getDormLatitude(), gpsConfig.getDormLongitude() });
        result.put("checkRadius", gpsConfig.getCheckRadius());

        return Result.success(result);
    }

    @Operation(summary = "获取宿舍位置信息", description = "获取宿舍的经纬度和检查半径")
    @GetMapping("/dorm-location")
    public Result<Map<String, Object>> getDormLocation() {
        Map<String, Object> result = new HashMap<>();
        result.put("latitude", gpsConfig.getDormLatitude());
        result.put("longitude", gpsConfig.getDormLongitude());
        result.put("checkRadius", gpsConfig.getCheckRadius());
        return Result.success(result);
    }

    @GetMapping("/tencent/geocoder_ycf_yz")
    public Object tencentGeocoder_ycf_yz(@RequestParam("lat_ycf_yz") double lat_ycf_yz,
            @RequestParam("lng_ycf_yz") double lng_ycf_yz) {
        String key_ycf_yz = "MT7BZ-XE3CJ-7JIF2-DZMT3-EEGKT-WGBRD";
        String url_ycf_yz = "https://apis.map.qq.com/ws/geocoder/v1/?location=" + lat_ycf_yz + "," + lng_ycf_yz
                + "&key=" + key_ycf_yz;
        return restTemplate.getForObject(url_ycf_yz, Object.class);
    }
}