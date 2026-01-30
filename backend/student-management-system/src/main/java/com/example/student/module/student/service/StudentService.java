package com.example.student.module.student.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.student.module.student.entity.StudentEntity;

import java.util.List;

/**
 * 学生服务接口
 */
public interface StudentService extends IService<StudentEntity> {

    /**
     * 根据学号查询学生
     * @param studentNo 学号
     * @return 学生实体
     */
    StudentEntity getByStudentNo(String studentNo);

    /**
     * 根据用户ID查询学生
     * @param userId 用户ID
     * @return 学生实体
     */
    StudentEntity getByUserId(Long userId);

    /**
     * 根据班级查询学生
     * @param className 班级
     * @return 学生列表
     */
    List<StudentEntity> getByClassName(String className);

    /**
     * 根据专业查询学生
     * @param major 专业
     * @return 学生列表
     */
    List<StudentEntity> getByMajor(String major);

    /**
     * 根据院系查询学生
     * @param department 院系
     * @return 学生列表
     */
    List<StudentEntity> getByDepartment(String department);

    /**
     * 搜索学生
     * @param keyword 关键词
     * @return 学生列表
     */
    List<StudentEntity> searchStudents(String keyword);

    /**
     * 创建学生
     * @param studentEntity 学生实体
     * @return 是否创建成功
     */
    boolean createStudent(StudentEntity studentEntity);

    /**
     * 更新学生信息
     * @param studentEntity 学生实体
     * @return 是否更新成功
     */
    boolean updateStudent(StudentEntity studentEntity);

    /**
     * 删除学生
     * @param id 学生ID
     * @return 是否删除成功
     */
    boolean deleteStudent(Long id);

    /**
     * 批量删除学生
     * @param ids 学生ID列表
     * @return 是否删除成功
     */
    boolean batchDeleteStudents(List<Long> ids);

    /**
     * 导入学生
     * @param studentEntities 学生实体列表
     * @return 导入结果，包含成功和失败的数量
     */
    java.util.Map<String, Integer> importStudents(List<StudentEntity> studentEntities);
}
