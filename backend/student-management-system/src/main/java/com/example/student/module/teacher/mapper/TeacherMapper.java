package com.example.student.module.teacher.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.student.module.teacher.entity.TeacherEntity;

import java.util.List;

/**
 * 教师数据访问接口
 */
public interface TeacherMapper extends BaseMapper<TeacherEntity> {

    /**
     * 根据工号查询教师
     * @param teacherNo 工号
     * @return 教师实体
     */
    TeacherEntity selectByTeacherNo(String teacherNo);

    /**
     * 根据用户ID查询教师
     * @param userId 用户ID
     * @return 教师实体
     */
    TeacherEntity selectByUserId(Long userId);

    /**
     * 根据院系查询教师
     * @param department 院系
     * @return 教师列表
     */
    List<TeacherEntity> selectByDepartment(String department);

    /**
     * 根据职称查询教师
     * @param title 职称
     * @return 教师列表
     */
    List<TeacherEntity> selectByTitle(String title);

    /**
     * 搜索教师
     * @param keyword 关键词，可匹配姓名、工号、院系、专业特长
     * @return 教师列表
     */
    List<TeacherEntity> searchTeachers(String keyword);
}
