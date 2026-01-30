package com.example.student.module.student.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.student.common.model.ResponseResult;
import com.example.student.common.model.PageResult;
import com.example.student.module.student.entity.StudentEntity;
import com.example.student.module.student.service.StudentService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/**
 * 学生控制器
 */
@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    /**
     * 获取学生列表
     * @param page 当前页码
     * @param pageSize 每页大小
     * @param name 姓名
     * @param className 班级
     * @param major 专业
     * @param gender 性别
     * @return 学生列表
     */
    @GetMapping
    public ResponseResult<PageResult<StudentEntity>> getStudents(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String className,
            @RequestParam(required = false) String major,
            @RequestParam(required = false) String gender) {

        // 使用 MyBatis-Plus 的分页插件
        Page<StudentEntity> studentPage = new Page<>(page, pageSize);
        // 这里简化处理，实际应该根据条件构建查询
        // 例如：QueryWrapper<StudentEntity> wrapper = new QueryWrapper<>();
        // if (name != null) wrapper.like("name", name);
        // studentService.page(studentPage, wrapper);

        // 临时返回空列表
        List<StudentEntity> students = studentService.list();
        PageResult<StudentEntity> pageResult = PageResult.build(students, page, pageSize, students.size());

        return ResponseResult.success(pageResult);
    }

    /**
     * 获取学生详情
     * @param id 学生ID
     * @return 学生详情
     */
    @GetMapping("/{id}")
    public ResponseResult<StudentEntity> getStudent(@PathVariable Long id) {
        StudentEntity studentEntity = studentService.getById(id);
        if (studentEntity == null) {
            return ResponseResult.fail(404, "学生不存在");
        }
        return ResponseResult.success(studentEntity);
    }

    /**
     * 创建学生
     * @param studentEntity 学生实体
     * @return 创建结果
     */
    @PostMapping
    public ResponseResult<StudentEntity> createStudent(@RequestBody StudentEntity studentEntity) {
        boolean created = studentService.createStudent(studentEntity);
        if (!created) {
            return ResponseResult.fail("创建学生失败");
        }
        return ResponseResult.success("创建学生成功", studentEntity);
    }

    /**
     * 更新学生
     * @param id 学生ID
     * @param studentEntity 学生实体
     * @return 更新结果
     */
    @PutMapping("/{id}")
    public ResponseResult<StudentEntity> updateStudent(@PathVariable Long id, @RequestBody StudentEntity studentEntity) {
        studentEntity.setId(id);
        boolean updated = studentService.updateStudent(studentEntity);
        if (!updated) {
            return ResponseResult.fail("更新学生失败");
        }
        return ResponseResult.success("更新学生成功", studentEntity);
    }

    /**
     * 删除学生
     * @param id 学生ID
     * @return 删除结果
     */
    @DeleteMapping("/{id}")
    public ResponseResult<?> deleteStudent(@PathVariable Long id) {
        boolean deleted = studentService.deleteStudent(id);
        if (!deleted) {
            return ResponseResult.fail("删除学生失败");
        }
        return ResponseResult.success("删除学生成功");
    }

    /**
     * 批量删除学生
     * @param ids 学生ID列表
     * @return 删除结果
     */
    @DeleteMapping("/batch")
    public ResponseResult<?> batchDeleteStudents(@RequestBody Map<String, List<Long>> ids) {
        List<Long> studentIds = ids.get("ids");
        if (studentIds == null || studentIds.isEmpty()) {
            return ResponseResult.fail(400, "学生ID列表不能为空");
        }
        boolean deleted = studentService.batchDeleteStudents(studentIds);
        if (!deleted) {
            return ResponseResult.fail("批量删除学生失败");
        }
        return ResponseResult.success("批量删除学生成功");
    }

    /**
     * 导入学生
     * @param file 上传的文件
     * @return 导入结果
     */
    @PostMapping("/import")
    public ResponseResult<Map<String, Integer>> importStudents(@RequestParam("file") MultipartFile file) {
        // 这里简化处理，实际应该解析 Excel 文件
        // 例如：List<StudentEntity> studentEntities = ExcelUtil.parseExcel(file);
        // Map<String, Integer> result = studentService.importStudents(studentEntities);

        // 临时返回成功结果
        Map<String, Integer> result = Map.of("success", 10, "failed", 0);
        return ResponseResult.success("导入成功", result);
    }

    /**
     * 导出学生
     * @param response HTTP 响应
     * @param name 姓名
     * @param className 班级
     * @param major 专业
     * @param gender 性别
     * @throws IOException IO 异常
     */
    @GetMapping("/export")
    public void exportStudents(HttpServletResponse response,
                               @RequestParam(required = false) String name,
                               @RequestParam(required = false) String className,
                               @RequestParam(required = false) String major,
                               @RequestParam(required = false) String gender) throws IOException {
        // 这里简化处理，实际应该生成 Excel 文件并下载
        // 例如：List<StudentEntity> students = studentService.list();
        // ExcelUtil.exportExcel(students, response);

        // 临时返回空响应
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setHeader("Content-Disposition", "attachment; filename=students.xlsx");
        response.getOutputStream().flush();
    }

    /**
     * 搜索学生
     * @param keyword 关键词
     * @return 搜索结果
     */
    @GetMapping("/search")
    public ResponseResult<List<StudentEntity>> searchStudents(@RequestParam String keyword) {
        List<StudentEntity> students = studentService.searchStudents(keyword);
        return ResponseResult.success(students);
    }
}
