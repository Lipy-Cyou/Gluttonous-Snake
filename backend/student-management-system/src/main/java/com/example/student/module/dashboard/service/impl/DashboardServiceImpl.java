package com.example.student.module.dashboard.service.impl;

import com.example.student.module.dashboard.service.DashboardService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 仪表盘服务实现类
 */
@Service
public class DashboardServiceImpl implements DashboardService {

    @Override
    public Map<String, Object> getDashboardStats() {
        Map<String, Object> stats = new HashMap<>();

        // 临时硬编码数据，实际应该从数据库查询
        stats.put("totalStudents", 1000);
        stats.put("totalTeachers", 50);
        stats.put("totalCourses", 80);
        stats.put("totalGrades", 5000);

        return stats;
    }

    @Override
    public List<Map<String, Object>> getRecentActivities(int limit) {
        List<Map<String, Object>> activities = new ArrayList<>();

        // 临时硬编码数据，实际应该从数据库查询
        Map<String, Object> activity1 = new HashMap<>();
        activity1.put("id", 1);
        activity1.put("type", "login");
        activity1.put("user", "admin");
        activity1.put("message", "管理员登录");
        activity1.put("time", "2023-12-01 10:00:00");
        activities.add(activity1);

        Map<String, Object> activity2 = new HashMap<>();
        activity2.put("id", 2);
        activity2.put("type", "create");
        activity2.put("user", "admin");
        activity2.put("message", "创建了新学生" + "张三");
        activity2.put("time", "2023-12-01 09:30:00");
        activities.add(activity2);

        Map<String, Object> activity3 = new HashMap<>();
        activity3.put("id", 3);
        activity3.put("type", "update");
        activity3.put("user", "teacher");
        activity3.put("message", "更新了课程信息" + "计算机基础");
        activity3.put("time", "2023-12-01 09:00:00");
        activities.add(activity3);

        // 限制返回数量
        if (activities.size() > limit) {
            return activities.subList(0, limit);
        }

        return activities;
    }

    @Override
    public Map<String, Object> getSystemOverview() {
        Map<String, Object> overview = new HashMap<>();

        // 临时硬编码数据，实际应该从系统中获取
        overview.put("systemVersion", "1.0.0");
        overview.put("serverTime", "2023-12-01 10:00:00");
        overview.put("onlineUsers", 5);
        overview.put("databaseStatus", "healthy");

        return overview;
    }
}
