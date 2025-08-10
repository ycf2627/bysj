package com.ycfyz.dormitory.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "gps")
public class GpsConfig {
    private double dormLatitude; // 宿舍纬度
    private double dormLongitude; // 宿舍经度
    private double checkRadius; // 签到范围半径（米）

    public double getDormLatitude() {
        return dormLatitude;
    }

    public void setDormLatitude(double dormLatitude) {
        this.dormLatitude = dormLatitude;
    }

    public double getDormLongitude() {
        return dormLongitude;
    }

    public void setDormLongitude(double dormLongitude) {
        this.dormLongitude = dormLongitude;
    }

    public double getCheckRadius() {
        return checkRadius;
    }

    public void setCheckRadius(double checkRadius) {
        this.checkRadius = checkRadius;
    }
}