package com.example.student.module.grade.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.student.module.grade.entity.GradeEntity;

import java.util.List;
import java.util.Map;

/**
 * 成绩服务接口
 */
public interface GradeService extends IService<GradeEntity> {

    /**
     * 根据学生ID查询成绩
     * @param studentId 学生ID
     * @return 成绩列表
     */
    List<GradeEntity> getByStudentId(Long studentId);

    /**
     * 根据课程ID查询成绩
     * @param courseId 课程ID
     * @return 成绩列表
     */
    List<GradeEntity> getByCourseId(Long courseId);

    /**
     * 根据学期查询成绩
     * @param semester 学期
     * @return 成绩列表
     */
    List<GradeEntity> getBySemester(String semester);

    /**
     * 根据学生ID和课程ID查询成绩
     * @param studentId 学生ID
     * @param courseId 课程ID
     * @return 成绩实体
     */
    GradeEntity getByStudentIdAndCourseId(Long studentId, Long courseId);

    /**
     * 获取成绩统计
     * @param courseId 课程ID
     * @param semester 学期
     * @return 成绩统计信息
     */
    Map<String, Object> getGradeStatistics(Long courseId, String semester);

    /**
     * 搜索成绩
     * @param keyword 关键词
     * @return 成绩列表
     */
    List<GradeEntity> searchGrades(String keyword);

    /**
     * 创建成绩
     * @param gradeEntity 成绩实体
     * @return 是否创建成功
     */
    boolean createGrade(GradeEntity gradeEntity);

    /**
     * 更新成绩
     * @param gradeEntity 成绩实体
     * @return 是否更新成功
     */
    boolean updateGrade(GradeEntity gradeEntity);

    /**
     * 删除成绩
     * @param id 成绩ID
     * @return 是否删除成功
     */
    boolean deleteGrade(Long id);

    /**
     * 批量删除成绩
     * @param ids 成绩ID列表
     * @return 是否删除成功
     */
    boolean batchDeleteGrades(List<Long> ids);

    /**
     * 导入成绩
     * @param gradeEntities 成绩实体列表
     * @return 导入结果，包含成功和失败的数量
     */
    Map<String, Integer> importGrades(List<GradeEntity> gradeEntities);
}
