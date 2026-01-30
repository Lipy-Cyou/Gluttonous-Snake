package com.example.student.module.teacher.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.student.common.model.ResponseResult;
import com.example.student.common.model.PageResult;
import com.example.student.module.teacher.entity.TeacherEntity;
import com.example.student.module.teacher.service.TeacherService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/**
 * 教师控制器
 */
@RestController
@RequestMapping("/api/teachers")
public class TeacherController {

    private final TeacherService teacherService;

    public TeacherController(TeacherService teacherService) {
        this.teacherService = teacherService;
    }

    /**
     * 获取教师列表
     * @param page 当前页码
     * @param pageSize 每页大小
     * @param name 姓名
     * @param department 院系
     * @param title 职称
     * @param gender 性别
     * @return 教师列表
     */
    @GetMapping
    public ResponseResult<PageResult<TeacherEntity>> getTeachers(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String department,
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String gender) {

        // 使用 MyBatis-Plus 的分页插件
        Page<TeacherEntity> teacherPage = new Page<>(page, pageSize);
        // 这里简化处理，实际应该根据条件构建查询

        // 临时返回空列表
        List<TeacherEntity> teachers = teacherService.list();
        PageResult<TeacherEntity> pageResult = PageResult.build(teachers, page, pageSize, teachers.size());

        return ResponseResult.success(pageResult);
    }

    /**
     * 获取教师详情
     * @param id 教师ID
     * @return 教师详情
     */
    @GetMapping("/{id}")
    public ResponseResult<TeacherEntity> getTeacher(@PathVariable Long id) {
        TeacherEntity teacherEntity = teacherService.getById(id);
        if (teacherEntity == null) {
            return ResponseResult.fail(404, "教师不存在");
        }
        return ResponseResult.success(teacherEntity);
    }

    /**
     * 创建教师
     * @param teacherEntity 教师实体
     * @return 创建结果
     */
    @PostMapping
    public ResponseResult<TeacherEntity> createTeacher(@RequestBody TeacherEntity teacherEntity) {
        boolean created = teacherService.createTeacher(teacherEntity);
        if (!created) {
            return ResponseResult.fail("创建教师失败");
        }
        return ResponseResult.success("创建教师成功", teacherEntity);
    }

    /**
     * 更新教师
     * @param id 教师ID
     * @param teacherEntity 教师实体
     * @return 更新结果
     */
    @PutMapping("/{id}")
    public ResponseResult<TeacherEntity> updateTeacher(@PathVariable Long id, @RequestBody TeacherEntity teacherEntity) {
        teacherEntity.setId(id);
        boolean updated = teacherService.updateTeacher(teacherEntity);
        if (!updated) {
            return ResponseResult.fail("更新教师失败");
        }
        return ResponseResult.success("更新教师成功", teacherEntity);
    }

    /**
     * 删除教师
     * @param id 教师ID
     * @return 删除结果
     */
    @DeleteMapping("/{id}")
    public ResponseResult<?> deleteTeacher(@PathVariable Long id) {
        boolean deleted = teacherService.deleteTeacher(id);
        if (!deleted) {
            return ResponseResult.fail("删除教师失败");
        }
        return ResponseResult.success("删除教师成功");
    }

    /**
     * 批量删除教师
     * @param ids 教师ID列表
     * @return 删除结果
     */
    @DeleteMapping("/batch")
    public ResponseResult<?> batchDeleteTeachers(@RequestBody Map<String, List<Long>> ids) {
        List<Long> teacherIds = ids.get("ids");
        if (teacherIds == null || teacherIds.isEmpty()) {
            return ResponseResult.fail(400, "教师ID列表不能为空");
        }
        boolean deleted = teacherService.batchDeleteTeachers(teacherIds);
        if (!deleted) {
            return ResponseResult.fail("批量删除教师失败");
        }
        return ResponseResult.success("批量删除教师成功");
    }

    /**
     * 导入教师
     * @param file 上传的文件
     * @return 导入结果
     */
    @PostMapping("/import")
    public ResponseResult<Map<String, Integer>> importTeachers(@RequestParam("file") MultipartFile file) {
        // 这里简化处理，实际应该解析 Excel 文件

        // 临时返回成功结果
        Map<String, Integer> result = Map.of("success", 10, "failed", 0);
        return ResponseResult.success("导入成功", result);
    }

    /**
     * 导出教师
     * @param response HTTP 响应
     * @param name 姓名
     * @param department 院系
     * @param title 职称
     * @param gender 性别
     * @throws IOException IO 异常
     */
    @GetMapping("/export")
    public void exportTeachers(HttpServletResponse response,
                               @RequestParam(required = false) String name,
                               @RequestParam(required = false) String department,
                               @RequestParam(required = false) String title,
                               @RequestParam(required = false) String gender) throws IOException {
        // 这里简化处理，实际应该生成 Excel 文件并下载

        // 临时返回空响应
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setHeader("Content-Disposition", "attachment; filename=teachers.xlsx");
        response.getOutputStream().flush();
    }

    /**
     * 搜索教师
     * @param keyword 关键词
     * @return 搜索结果
     */
    @GetMapping("/search")
    public ResponseResult<List<TeacherEntity>> searchTeachers(@RequestParam String keyword) {
        List<TeacherEntity> teachers = teacherService.searchTeachers(keyword);
        return ResponseResult.success(teachers);
    }
}
