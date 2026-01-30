package com.example.student.module.grade.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.student.module.grade.entity.GradeEntity;
import com.example.student.module.grade.mapper.GradeMapper;
import com.example.student.module.grade.service.GradeService;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 成绩服务实现类
 */
@Service
public class GradeServiceImpl extends ServiceImpl<GradeMapper, GradeEntity> implements GradeService {

    @Override
    public List<GradeEntity> getByStudentId(Long studentId) {
        return baseMapper.selectByStudentId(studentId);
    }

    @Override
    public List<GradeEntity> getByCourseId(Long courseId) {
        return baseMapper.selectByCourseId(courseId);
    }

    @Override
    public List<GradeEntity> getBySemester(String semester) {
        return baseMapper.selectBySemester(semester);
    }

    @Override
    public GradeEntity getByStudentIdAndCourseId(Long studentId, Long courseId) {
        return baseMapper.selectByStudentIdAndCourseId(studentId, courseId);
    }

    @Override
    public Map<String, Object> getGradeStatistics(Long courseId, String semester) {
        return baseMapper.selectGradeStatistics(courseId, semester);
    }

    @Override
    public List<GradeEntity> searchGrades(String keyword) {
        return baseMapper.searchGrades(keyword);
    }

    @Override
    public boolean createGrade(GradeEntity gradeEntity) {
        // 计算等级
        calculateGradeLevel(gradeEntity);
        return save(gradeEntity);
    }

    @Override
    public boolean updateGrade(GradeEntity gradeEntity) {
        // 重新计算等级
        calculateGradeLevel(gradeEntity);
        return updateById(gradeEntity);
    }

    @Override
    public boolean deleteGrade(Long id) {
        return removeById(id);
    }

    @Override
    public boolean batchDeleteGrades(List<Long> ids) {
        return removeByIds(ids);
    }

    @Override
    public Map<String, Integer> importGrades(List<GradeEntity> gradeEntities) {
        Map<String, Integer> result = new HashMap<>();
        int success = 0;
        int failed = 0;

        for (GradeEntity gradeEntity : gradeEntities) {
            try {
                // 计算等级
                calculateGradeLevel(gradeEntity);
                // 检查是否已存在
                GradeEntity existingGrade = getByStudentIdAndCourseId(gradeEntity.getStudentId(), gradeEntity.getCourseId());
                if (existingGrade != null) {
                    // 更新现有成绩
                    gradeEntity.setId(existingGrade.getId());
                    updateById(gradeEntity);
                } else {
                    // 创建新成绩
                    save(gradeEntity);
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

    /**
     * 计算等级
     * @param gradeEntity 成绩实体
     */
    private void calculateGradeLevel(GradeEntity gradeEntity) {
        Double score = gradeEntity.getScore();
        if (score >= 90) {
            gradeEntity.setGradeLevel("优秀");
        } else if (score >= 80) {
            gradeEntity.setGradeLevel("良好");
        } else if (score >= 60) {
            gradeEntity.setGradeLevel("及格");
        } else {
            gradeEntity.setGradeLevel("不及格");
        }
    }
}
