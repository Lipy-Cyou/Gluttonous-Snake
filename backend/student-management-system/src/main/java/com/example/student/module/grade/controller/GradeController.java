package com.example.student.module.grade.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.student.common.model.ResponseResult;
import com.example.student.common.model.PageResult;
import com.example.student.module.grade.entity.GradeEntity;
import com.example.student.module.grade.service.GradeService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/**
 * 成绩控制器
 */
@RestController
@RequestMapping("/api/grades")
public class GradeController {

    private final GradeService gradeService;

    public GradeController(GradeService gradeService) {
        this.gradeService = gradeService;
    }

    /**
     * 获取成绩列表
     * @param page 当前页码
     * @param pageSize 每页大小
     * @param studentId 学生ID
     * @param studentName 学生姓名
     * @param courseId 课程ID
     * @param courseName 课程名称
     * @param semester 学期
     * @param minScore 最低分数
     * @param maxScore 最高分数
     * @return 成绩列表
     */
    @GetMapping
    public ResponseResult<PageResult<GradeEntity>> getGrades(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(required = false) Long studentId,
            @RequestParam(required = false) String studentName,
            @RequestParam(required = false) Long courseId,
            @RequestParam(required = false) String courseName,
            @RequestParam(required = false) String semester,
            @RequestParam(required = false) Double minScore,
            @RequestParam(required = false) Double maxScore) {

        // 使用 MyBatis-Plus 的分页插件
        Page<GradeEntity> gradePage = new Page<>(page, pageSize);
        // 这里简化处理，实际应该根据条件构建查询

        // 临时返回空列表
        List<GradeEntity> grades = gradeService.list();
        PageResult<GradeEntity> pageResult = PageResult.build(grades, page, pageSize, grades.size());

        return ResponseResult.success(pageResult);
    }

    /**
     * 获取成绩详情
     * @param id 成绩ID
     * @return 成绩详情
     */
    @GetMapping("/{id}")
    public ResponseResult<GradeEntity> getGrade(@PathVariable Long id) {
        GradeEntity gradeEntity = gradeService.getById(id);
        if (gradeEntity == null) {
            return ResponseResult.fail(404, "成绩不存在");
        }
        return ResponseResult.success(gradeEntity);
    }

    /**
     * 创建成绩
     * @param gradeEntity 成绩实体
     * @return 创建结果
     */
    @PostMapping
    public ResponseResult<GradeEntity> createGrade(@RequestBody GradeEntity gradeEntity) {
        boolean created = gradeService.createGrade(gradeEntity);
        if (!created) {
            return ResponseResult.fail("创建成绩失败");
        }
        return ResponseResult.success("创建成绩成功", gradeEntity);
    }

    /**
     * 更新成绩
     * @param id 成绩ID
     * @param gradeEntity 成绩实体
     * @return 更新结果
     */
    @PutMapping("/{id}")
    public ResponseResult<GradeEntity> updateGrade(@PathVariable Long id, @RequestBody GradeEntity gradeEntity) {
        gradeEntity.setId(id);
        boolean updated = gradeService.updateGrade(gradeEntity);
        if (!updated) {
            return ResponseResult.fail("更新成绩失败");
        }
        return ResponseResult.success("更新成绩成功", gradeEntity);
    }

    /**
     * 删除成绩
     * @param id 成绩ID
     * @return 删除结果
     */
    @DeleteMapping("/{id}")
    public ResponseResult<?> deleteGrade(@PathVariable Long id) {
        boolean deleted = gradeService.deleteGrade(id);
        if (!deleted) {
            return ResponseResult.fail("删除成绩失败");
        }
        return ResponseResult.success("删除成绩成功");
    }

    /**
     * 批量删除成绩
     * @param ids 成绩ID列表
     * @return 删除结果
     */
    @DeleteMapping("/batch")
    public ResponseResult<?> batchDeleteGrades(@RequestBody Map<String, List<Long>> ids) {
        List<Long> gradeIds = ids.get("ids");
        if (gradeIds == null || gradeIds.isEmpty()) {
            return ResponseResult.fail(400, "成绩ID列表不能为空");
        }
        boolean deleted = gradeService.batchDeleteGrades(gradeIds);
        if (!deleted) {
            return ResponseResult.fail("批量删除成绩失败");
        }
        return ResponseResult.success("批量删除成绩成功");
    }

    /**
     * 获取成绩统计
     * @param courseId 课程ID
     * @param semester 学期
     * @return 成绩统计信息
     */
    @GetMapping("/statistics")
    public ResponseResult<Map<String, Object>> getGradeStatistics(
            @RequestParam(required = false) Long courseId,
            @RequestParam(required = false) String semester) {
        Map<String, Object> statistics = gradeService.getGradeStatistics(courseId, semester);
        return ResponseResult.success(statistics);
    }

    /**
     * 导入成绩
     * @param file 上传的文件
     * @return 导入结果
     */
    @PostMapping("/import")
    public ResponseResult<Map<String, Integer>> importGrades(@RequestParam("file") MultipartFile file) {
        // 这里简化处理，实际应该解析 Excel 文件

        // 临时返回成功结果
        Map<String, Integer> result = Map.of("success", 50, "failed", 2);
        return ResponseResult.success("导入成功", result);
    }

    /**
     * 导出成绩
     * @param response HTTP 响应
     * @param studentId 学生ID
     * @param courseId 课程ID
     * @param semester 学期
     * @throws IOException IO 异常
     */
    @GetMapping("/export")
    public void exportGrades(HttpServletResponse response,
                             @RequestParam(required = false) Long studentId,
                             @RequestParam(required = false) Long courseId,
                             @RequestParam(required = false) String semester) throws IOException {
        // 这里简化处理，实际应该生成 Excel 文件并下载

        // 临时返回空响应
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setHeader("Content-Disposition", "attachment; filename=grades.xlsx");
        response.getOutputStream().flush();
    }
}
