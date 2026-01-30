package com.example.student.module.grade.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.student.module.grade.entity.GradeEntity;

import java.util.List;
import java.util.Map;

/**
 * 成绩数据访问接口
 */
public interface GradeMapper extends BaseMapper<GradeEntity> {

    /**
     * 根据学生ID查询成绩
     * @param studentId 学生ID
     * @return 成绩列表
     */
    List<GradeEntity> selectByStudentId(Long studentId);

    /**
     * 根据课程ID查询成绩
     * @param courseId 课程ID
     * @return 成绩列表
     */
    List<GradeEntity> selectByCourseId(Long courseId);

    /**
     * 根据学期查询成绩
     * @param semester 学期
     * @return 成绩列表
     */
    List<GradeEntity> selectBySemester(String semester);

    /**
     * 根据学生ID和课程ID查询成绩
     * @param studentId 学生ID
     * @param courseId 课程ID
     * @return 成绩实体
     */
    GradeEntity selectByStudentIdAndCourseId(Long studentId, Long courseId);

    /**
     * 获取成绩统计
     * @param courseId 课程ID
     * @param semester 学期
     * @return 成绩统计信息
     */
    Map<String, Object> selectGradeStatistics(Long courseId, String semester);

    /**
     * 搜索成绩
     * @param keyword 关键词，可匹配学生姓名、课程名称
     * @return 成绩列表
     */
    List<GradeEntity> searchGrades(String keyword);
}
