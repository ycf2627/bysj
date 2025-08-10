package com.ycfyz.dormitory.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AmapConfig {
    @Value("${amap.key_ycf_yz}")
    private String key_ycf_yz;

    public String getKey_ycf_yz() {
        return key_ycf_yz;
    }
}