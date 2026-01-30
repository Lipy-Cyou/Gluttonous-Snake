package com.example.student.module.course.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.student.module.course.entity.CourseEntity;

import java.util.List;

/**
 * 课程数据访问接口
 */
public interface CourseMapper extends BaseMapper<CourseEntity> {

    /**
     * 根据课程代码查询课程
     * @param courseCode 课程代码
     * @return 课程实体
     */
    CourseEntity selectByCourseCode(String courseCode);

    /**
     * 根据教师ID查询课程
     * @param teacherId 教师ID
     * @return 课程列表
     */
    List<CourseEntity> selectByTeacherId(Long teacherId);

    /**
     * 根据院系查询课程
     * @param department 院系
     * @return 课程列表
     */
    List<CourseEntity> selectByDepartment(String department);

    /**
     * 搜索课程
     * @param keyword 关键词，可匹配课程名称、课程代码、课程描述
     * @return 课程列表
     */
    List<CourseEntity> searchCourses(String keyword);

    /**
     * 获取课程选择列表
     * @return 课程选择列表，包含课程ID和课程名称
     */
    List<java.util.Map<String, Object>> selectCourseOptions();
}
