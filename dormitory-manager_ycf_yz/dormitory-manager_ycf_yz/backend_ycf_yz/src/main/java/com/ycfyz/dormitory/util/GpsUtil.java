package com.ycfyz.dormitory.util;

public class GpsUtil {
    private static final double EARTH_RADIUS = 6371000; // 地球半径，单位：米

    /**
     * 计算两点之间的距离
     * 
     * @param lat1 第一个点的纬度
     * @param lon1 第一个点的经度
     * @param lat2 第二个点的纬度
     * @param lon2 第二个点的经度
     * @return 两点之间的距离，单位：米
     */
    public static double calculateDistance(double lat1, double lon1, double lat2, double lon2) {
        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);
        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2) +
                Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2)) *
                        Math.sin(dLon / 2) * Math.sin(dLon / 2);
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        return EARTH_RADIUS * c;
    }

    /**
     * 判断是否在指定范围内
     * 
     * @param lat1   第一个点的纬度
     * @param lon1   第一个点的经度
     * @param lat2   第二个点的纬度
     * @param lon2   第二个点的经度
     * @param radius 半径，单位：米
     * @return 是否在指定范围内
     */
    public static boolean isInRange(double lat1, double lon1, double lat2, double lon2, double radius) {
        return calculateDistance(lat1, lon1, lat2, lon2) <= radius;
    }
}