package com.example.student.module.student.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.student.module.student.entity.StudentEntity;
import com.example.student.module.student.mapper.StudentMapper;
import com.example.student.module.student.service.StudentService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 学生服务实现类
 */
@Service
public class StudentServiceImpl extends ServiceImpl<StudentMapper, StudentEntity> implements StudentService {

    @Override
    public StudentEntity getByStudentNo(String studentNo) {
        return baseMapper.selectByStudentNo(studentNo);
    }

    @Override
    public StudentEntity getByUserId(Long userId) {
        return baseMapper.selectByUserId(userId);
    }

    @Override
    public List<StudentEntity> getByClassName(String className) {
        return baseMapper.selectByClassName(className);
    }

    @Override
    public List<StudentEntity> getByMajor(String major) {
        return baseMapper.selectByMajor(major);
    }

    @Override
    public List<StudentEntity> getByDepartment(String department) {
        return baseMapper.selectByDepartment(department);
    }

    @Override
    public List<StudentEntity> searchStudents(String keyword) {
        return baseMapper.searchStudents(keyword);
    }

    @Override
    public boolean createStudent(StudentEntity studentEntity) {
        return save(studentEntity);
    }

    @Override
    public boolean updateStudent(StudentEntity studentEntity) {
        return updateById(studentEntity);
    }

    @Override
    public boolean deleteStudent(Long id) {
        return removeById(id);
    }

    @Override
    public boolean batchDeleteStudents(List<Long> ids) {
        return removeByIds(ids);
    }

    @Override
    public Map<String, Integer> importStudents(List<StudentEntity> studentEntities) {
        Map<String, Integer> result = new HashMap<>();
        int success = 0;
        int failed = 0;

        for (StudentEntity studentEntity : studentEntities) {
            try {
                // 检查学号是否已存在
                StudentEntity existingStudent = getByStudentNo(studentEntity.getStudentNo());
                if (existingStudent != null) {
                    // 更新现有学生
                    studentEntity.setId(existingStudent.getId());
                    updateById(studentEntity);
                } else {
                    // 创建新学生
                    save(studentEntity);
                }
                success++;
            } catch (Exception e) {
                failed++;
                // 记录失败原因
                e.printStackTrace();
            }
        }

        result.put("success", success);
        result.put("failed", failed);
        return result;
    }
}
