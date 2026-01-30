package com.example.student.module.teacher.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.student.module.teacher.entity.TeacherEntity;

import java.util.List;

/**
 * 教师服务接口
 */
public interface TeacherService extends IService<TeacherEntity> {

    /**
     * 根据工号查询教师
     * @param teacherNo 工号
     * @return 教师实体
     */
    TeacherEntity getByTeacherNo(String teacherNo);

    /**
     * 根据用户ID查询教师
     * @param userId 用户ID
     * @return 教师实体
     */
    TeacherEntity getByUserId(Long userId);

    /**
     * 根据院系查询教师
     * @param department 院系
     * @return 教师列表
     */
    List<TeacherEntity> getByDepartment(String department);

    /**
     * 根据职称查询教师
     * @param title 职称
     * @return 教师列表
     */
    List<TeacherEntity> getByTitle(String title);

    /**
     * 搜索教师
     * @param keyword 关键词
     * @return 教师列表
     */
    List<TeacherEntity> searchTeachers(String keyword);

    /**
     * 创建教师
     * @param teacherEntity 教师实体
     * @return 是否创建成功
     */
    boolean createTeacher(TeacherEntity teacherEntity);

    /**
     * 更新教师信息
     * @param teacherEntity 教师实体
     * @return 是否更新成功
     */
    boolean updateTeacher(TeacherEntity teacherEntity);

    /**
     * 删除教师
     * @param id 教师ID
     * @return 是否删除成功
     */
    boolean deleteTeacher(Long id);

    /**
     * 批量删除教师
     * @param ids 教师ID列表
     * @return 是否删除成功
     */
    boolean batchDeleteTeachers(List<Long> ids);

    /**
     * 导入教师
     * @param teacherEntities 教师实体列表
     * @return 导入结果，包含成功和失败的数量
     */
    java.util.Map<String, Integer> importTeachers(List<TeacherEntity> teacherEntities);
}
