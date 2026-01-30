package com.example.student.module.teacher.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.student.module.teacher.entity.TeacherEntity;
import com.example.student.module.teacher.mapper.TeacherMapper;
import com.example.student.module.teacher.service.TeacherService;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 教师服务实现类
 */
@Service
public class TeacherServiceImpl extends ServiceImpl<TeacherMapper, TeacherEntity> implements TeacherService {

    @Override
    public TeacherEntity getByTeacherNo(String teacherNo) {
        return baseMapper.selectByTeacherNo(teacherNo);
    }

    @Override
    public TeacherEntity getByUserId(Long userId) {
        return baseMapper.selectByUserId(userId);
    }

    @Override
    public List<TeacherEntity> getByDepartment(String department) {
        return baseMapper.selectByDepartment(department);
    }

    @Override
    public List<TeacherEntity> getByTitle(String title) {
        return baseMapper.selectByTitle(title);
    }

    @Override
    public List<TeacherEntity> searchTeachers(String keyword) {
        return baseMapper.searchTeachers(keyword);
    }

    @Override
    public boolean createTeacher(TeacherEntity teacherEntity) {
        return save(teacherEntity);
    }

    @Override
    public boolean updateTeacher(TeacherEntity teacherEntity) {
        return updateById(teacherEntity);
    }

    @Override
    public boolean deleteTeacher(Long id) {
        return removeById(id);
    }

    @Override
    public boolean batchDeleteTeachers(List<Long> ids) {
        return removeByIds(ids);
    }

    @Override
    public Map<String, Integer> importTeachers(List<TeacherEntity> teacherEntities) {
        Map<String, Integer> result = new HashMap<>();
        int success = 0;
        int failed = 0;

        for (TeacherEntity teacherEntity : teacherEntities) {
            try {
                // 检查工号是否已存在
                TeacherEntity existingTeacher = getByTeacherNo(teacherEntity.getTeacherNo());
                if (existingTeacher != null) {
                    // 更新现有教师
                    teacherEntity.setId(existingTeacher.getId());
                    updateById(teacherEntity);
                } else {
                    // 创建新教师
                    save(teacherEntity);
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
