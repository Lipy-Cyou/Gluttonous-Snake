package com.example.student.module.course.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.student.common.model.ResponseResult;
import com.example.student.common.model.PageResult;
import com.example.student.module.course.entity.CourseEntity;
import com.example.student.module.course.service.CourseService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 课程控制器
 */
@RestController
@RequestMapping("/api/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    /**
     * 获取课程列表
     * @param page 当前页码
     * @param pageSize 每页大小
     * @param name 课程名称
     * @param code 课程代码
     * @param department 所属院系
     * @param teacherId 教师ID
     * @return 课程列表
     */
    @GetMapping
    public ResponseResult<PageResult<CourseEntity>> getCourses(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String code,
            @RequestParam(required = false) String department,
            @RequestParam(required = false) Long teacherId) {

        // 使用 MyBatis-Plus 的分页插件
        Page<CourseEntity> coursePage = new Page<>(page, pageSize);
        // 这里简化处理，实际应该根据条件构建查询

        // 临时返回空列表
        List<CourseEntity> courses = courseService.list();
        PageResult<CourseEntity> pageResult = PageResult.build(courses, page, pageSize, courses.size());

        return ResponseResult.success(pageResult);
    }

    /**
     * 获取课程详情
     * @param id 课程ID
     * @return 课程详情
     */
    @GetMapping("/{id}")
    public ResponseResult<CourseEntity> getCourse(@PathVariable Long id) {
        CourseEntity courseEntity = courseService.getById(id);
        if (courseEntity == null) {
            return ResponseResult.fail(404, "课程不存在");
        }
        return ResponseResult.success(courseEntity);
    }

    /**
     * 创建课程
     * @param courseEntity 课程实体
     * @return 创建结果
     */
    @PostMapping
    public ResponseResult<CourseEntity> createCourse(@RequestBody CourseEntity courseEntity) {
        boolean created = courseService.createCourse(courseEntity);
        if (!created) {
            return ResponseResult.fail("创建课程失败");
        }
        return ResponseResult.success("创建课程成功", courseEntity);
    }

    /**
     * 更新课程
     * @param id 课程ID
     * @param courseEntity 课程实体
     * @return 更新结果
     */
    @PutMapping("/{id}")
    public ResponseResult<CourseEntity> updateCourse(@PathVariable Long id, @RequestBody CourseEntity courseEntity) {
        courseEntity.setId(id);
        boolean updated = courseService.updateCourse(courseEntity);
        if (!updated) {
            return ResponseResult.fail("更新课程失败");
        }
        return ResponseResult.success("更新课程成功", courseEntity);
    }

    /**
     * 删除课程
     * @param id 课程ID
     * @return 删除结果
     */
    @DeleteMapping("/{id}")
    public ResponseResult<?> deleteCourse(@PathVariable Long id) {
        boolean deleted = courseService.deleteCourse(id);
        if (!deleted) {
            return ResponseResult.fail("删除课程失败");
        }
        return ResponseResult.success("删除课程成功");
    }

    /**
     * 批量删除课程
     * @param ids 课程ID列表
     * @return 删除结果
     */
    @DeleteMapping("/batch")
    public ResponseResult<?> batchDeleteCourses(@RequestBody Map<String, List<Long>> ids) {
        List<Long> courseIds = ids.get("ids");
        if (courseIds == null || courseIds.isEmpty()) {
            return ResponseResult.fail(400, "课程ID列表不能为空");
        }
        boolean deleted = courseService.batchDeleteCourses(courseIds);
        if (!deleted) {
            return ResponseResult.fail("批量删除课程失败");
        }
        return ResponseResult.success("批量删除课程成功");
    }

    /**
     * 获取课程选择列表
     * @return 课程选择列表
     */
    @GetMapping("/options")
    public ResponseResult<List<Map<String, Object>>> getCourseOptions() {
        List<Map<String, Object>> options = courseService.getCourseOptions();
        return ResponseResult.success(options);
    }
}
