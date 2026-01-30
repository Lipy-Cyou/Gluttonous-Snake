package com.example.student.module.student.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.student.module.student.entity.StudentEntity;

import java.util.List;

/**
 * 学生数据访问接口
 */
public interface StudentMapper extends BaseMapper<StudentEntity> {

    /**
     * 根据学号查询学生
     * @param studentNo 学号
     * @return 学生实体
     */
    StudentEntity selectByStudentNo(String studentNo);

    /**
     * 根据用户ID查询学生
     * @param userId 用户ID
     * @return 学生实体
     */
    StudentEntity selectByUserId(Long userId);

    /**
     * 根据班级查询学生
     * @param className 班级
     * @return 学生列表
     */
    List<StudentEntity> selectByClassName(String className);

    /**
     * 根据专业查询学生
     * @param major 专业
     * @return 学生列表
     */
    List<StudentEntity> selectByMajor(String major);

    /**
     * 根据院系查询学生
     * @param department 院系
     * @return 学生列表
     */
    List<StudentEntity> selectByDepartment(String department);

    /**
     * 搜索学生
     * @param keyword 关键词，可匹配姓名、学号、班级、专业
     * @return 学生列表
     */
    List<StudentEntity> searchStudents(String keyword);
}
