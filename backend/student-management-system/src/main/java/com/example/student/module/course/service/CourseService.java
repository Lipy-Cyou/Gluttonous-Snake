package com.example.student.module.course.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.student.module.course.entity.CourseEntity;

import java.util.List;
import java.util.Map;

/**
 * 课程服务接口
 */
public interface CourseService extends IService<CourseEntity> {

    /**
     * 根据课程代码查询课程
     * @param courseCode 课程代码
     * @return 课程实体
     */
    CourseEntity getByCourseCode(String courseCode);

    /**
     * 根据教师ID查询课程
     * @param teacherId 教师ID
     * @return 课程列表
     */
    List<CourseEntity> getByTeacherId(Long teacherId);

    /**
     * 根据院系查询课程
     * @param department 院系
     * @return 课程列表
     */
    List<CourseEntity> getByDepartment(String department);

    /**
     * 搜索课程
     * @param keyword 关键词
     * @return 课程列表
     */
    List<CourseEntity> searchCourses(String keyword);

    /**
     * 获取课程选择列表
     * @return 课程选择列表
     */
    List<Map<String, Object>> getCourseOptions();

    /**
     * 创建课程
     * @param courseEntity 课程实体
     * @return 是否创建成功
     */
    boolean createCourse(CourseEntity courseEntity);

    /**
     * 更新课程信息
     * @param courseEntity 课程实体
     * @return 是否更新成功
     */
    boolean updateCourse(CourseEntity courseEntity);

    /**
     * 删除课程
     * @param id 课程ID
     * @return 是否删除成功
     */
    boolean deleteCourse(Long id);

    /**
     * 批量删除课程
     * @param ids 课程ID列表
     * @return 是否删除成功
     */
    boolean batchDeleteCourses(List<Long> ids);
}
