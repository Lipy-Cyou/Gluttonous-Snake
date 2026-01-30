package com.example.student.module.course.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.student.module.course.entity.CourseEntity;
import com.example.student.module.course.mapper.CourseMapper;
import com.example.student.module.course.service.CourseService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * 课程服务实现类
 */
@Service
public class CourseServiceImpl extends ServiceImpl<CourseMapper, CourseEntity> implements CourseService {

    @Override
    public CourseEntity getByCourseCode(String courseCode) {
        return baseMapper.selectByCourseCode(courseCode);
    }

    @Override
    public List<CourseEntity> getByTeacherId(Long teacherId) {
        return baseMapper.selectByTeacherId(teacherId);
    }

    @Override
    public List<CourseEntity> getByDepartment(String department) {
        return baseMapper.selectByDepartment(department);
    }

    @Override
    public List<CourseEntity> searchCourses(String keyword) {
        return baseMapper.searchCourses(keyword);
    }

    @Override
    public List<Map<String, Object>> getCourseOptions() {
        return baseMapper.selectCourseOptions();
    }

    @Override
    public boolean createCourse(CourseEntity courseEntity) {
        return save(courseEntity);
    }

    @Override
    public boolean updateCourse(CourseEntity courseEntity) {
        return updateById(courseEntity);
    }

    @Override
    public boolean deleteCourse(Long id) {
        return removeById(id);
    }

    @Override
    public boolean batchDeleteCourses(List<Long> ids) {
        return removeByIds(ids);
    }
}
