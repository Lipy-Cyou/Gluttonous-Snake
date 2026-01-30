package com.example.student.module.dashboard.service;

import java.util.Map;

/**
 * 仪表盘服务接口
 */
public interface DashboardService {

    /**
     * 获取仪表盘统计数据
     * @return 统计数据
     */
    Map<String, Object> getDashboardStats();

    /**
     * 获取最近活动
     * @param limit 限制数量
     * @return 最近活动列表
     */
    java.util.List<Map<String, Object>> getRecentActivities(int limit);

    /**
     * 获取系统概览
     * @return 系统概览信息
     */
    Map<String, Object> getSystemOverview();
}
