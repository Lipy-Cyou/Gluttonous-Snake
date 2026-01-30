package com.example.student.module.dashboard.controller;

import com.example.student.common.model.ResponseResult;
import com.example.student.module.dashboard.service.DashboardService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

/**
 * 仪表盘控制器
 */
@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    private final DashboardService dashboardService;

    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    /**
     * 获取仪表盘统计数据
     * @return 统计数据
     */
    @GetMapping("/stats")
    public ResponseResult<Map<String, Object>> getDashboardStats() {
        Map<String, Object> stats = dashboardService.getDashboardStats();
        return ResponseResult.success(stats);
    }

    /**
     * 获取最近活动
     * @param limit 限制数量
     * @return 最近活动列表
     */
    @GetMapping("/activities")
    public ResponseResult<List<Map<String, Object>>> getRecentActivities(
            @RequestParam(defaultValue = "10") int limit) {
        List<Map<String, Object>> activities = dashboardService.getRecentActivities(limit);
        return ResponseResult.success(activities);
    }

    /**
     * 获取系统概览
     * @return 系统概览信息
     */
    @GetMapping("/overview")
    public ResponseResult<Map<String, Object>> getSystemOverview() {
        Map<String, Object> overview = dashboardService.getSystemOverview();
        return ResponseResult.success(overview);
    }
}
