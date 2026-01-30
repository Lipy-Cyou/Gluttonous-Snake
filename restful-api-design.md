# 学生管理系统RESTful API接口设计

## 1. 设计原则

### 1.1 RESTful规范

- **资源命名**：使用名词复数表示资源集合，如 `/students`、`/courses`
- **HTTP方法**：使用标准HTTP方法表示操作类型
  - `GET`：获取资源
  - `POST`：创建资源
  - `PUT`：更新资源
  - `DELETE`：删除资源
- **状态码**：使用标准HTTP状态码表示响应状态
- **过滤与排序**：使用查询参数实现资源过滤、排序和分页
- **版本控制**：在URL中包含API版本号，如 `/api/v1/students`

### 1.2 响应格式

所有API响应使用统一的JSON格式：

```json
{
  "code": 200,
  "message": "成功",
  "data": {}
}
```

- **code**：响应状态码，对应HTTP状态码
- **message**：响应消息，描述操作结果
- **data**：响应数据，根据接口类型返回不同结构

## 2. API接口设计

### 2.1 认证相关API

| API路径 | 方法 | 模块/文件 | 类型 | 功能描述 | 请求体 (JSON) | 成功响应 (200 OK) |
| :--- | :--- | :--- | :--- | :--- | :--- | :--- |
| `/api/v1/auth/login` | `POST` | `auth` | `Router` | 用户登录 | `{"username": "admin", "password": "123456", "remember": true}` | `{"code": 200, "message": "登录成功", "data": {"token": "...", "user": {...}}}` |
| `/api/v1/auth/logout` | `POST` | `auth` | `Router` | 用户登出 | N/A | `{"code": 200, "message": "登出成功", "data": {}}` |
| `/api/v1/auth/info` | `GET` | `auth` | `Router` | 获取用户信息 | N/A | `{"code": 200, "message": "获取成功", "data": {"id": "1", "username": "admin", "name": "管理员", "role": "admin", ...}}` |
| `/api/v1/auth/refresh` | `POST` | `auth` | `Router` | 刷新令牌 | N/A | `{"code": 200, "message": "刷新成功", "data": {"token": "..."}}` |
| `/api/v1/auth/reset-password` | `POST` | `auth` | `Router` | 重置密码 | `{"oldPassword": "123456", "newPassword": "654321"}` | `{"code": 200, "message": "密码重置成功", "data": {}}` |

### 2.2 学生管理API

| API路径 | 方法 | 模块/文件 | 类型 | 功能描述 | 请求体 (JSON) | 成功响应 (200 OK) |
| :--- | :--- | :--- | :--- | :--- | :--- | :--- |
| `/api/v1/students` | `GET` | `student` | `Router` | 获取学生列表 | N/A (查询参数: page, pageSize, name, className, major, gender) | `{"code": 200, "message": "获取成功", "data": {"list": [...], "page": 1, "pageSize": 10, "total": 100}}` |
| `/api/v1/students/:id` | `GET` | `student` | `Router` | 获取学生详情 | N/A | `{"code": 200, "message": "获取成功", "data": {"id": "1", "name": "张三", "gender": "male", "age": 18, ...}}` |
| `/api/v1/students` | `POST` | `student` | `Router` | 创建学生 | `{"name": "李四", "gender": "male", "age": 18, "className": "高一(1)班", "major": "计算机科学", "phone": "13800138000"}` | `{"code": 200, "message": "创建成功", "data": {"id": "2", "name": "李四", ...}}` |
| `/api/v1/students/:id` | `PUT` | `student` | `Router` | 更新学生 | `{"name": "李四", "age": 19, "phone": "13800138001"}` | `{"code": 200, "message": "更新成功", "data": {"id": "2", "name": "李四", "age": 19, ...}}` |
| `/api/v1/students/:id` | `DELETE` | `student` | `Router` | 删除学生 | N/A | `{"code": 200, "message": "删除成功", "data": {}}` |
| `/api/v1/students/batch` | `DELETE` | `student` | `Router` | 批量删除学生 | `{"ids": ["1", "2", "3"]}` | `{"code": 200, "message": "批量删除成功", "data": {}}` |
| `/api/v1/students/import` | `POST` | `student` | `Router` | 导入学生 | `multipart/form-data` (file) | `{"code": 200, "message": "导入成功", "data": {"success": 10, "failed": 0}}` |
| `/api/v1/students/export` | `GET` | `student` | `Router` | 导出学生 | N/A (查询参数: name, className, major) | 文件流 (Excel) |
| `/api/v1/students/search` | `GET` | `student` | `Router` | 搜索学生 | N/A (查询参数: keyword) | `{"code": 200, "message": "搜索成功", "data": [{"id": "1", "name": "张三", ...}, ...]}` |

### 2.3 课程管理API

| API路径 | 方法 | 模块/文件 | 类型 | 功能描述 | 请求体 (JSON) | 成功响应 (200 OK) |
| :--- | :--- | :--- | :--- | :--- | :--- | :--- |
| `/api/v1/courses` | `GET` | `course` | `Router` | 获取课程列表 | N/A (查询参数: page, pageSize, name, code, department, teacherId) | `{"code": 200, "message": "获取成功", "data": {"list": [...], "page": 1, "pageSize": 10, "total": 50}}` |
| `/api/v1/courses/:id` | `GET` | `course` | `Router` | 获取课程详情 | N/A | `{"code": 200, "message": "获取成功", "data": {"id": "1", "name": "高等数学", "code": "MATH101", ...}}` |
| `/api/v1/courses` | `POST` | `course` | `Router` | 创建课程 | `{"name": "线性代数", "code": "MATH102", "credit": 4, "department": "数学学院", "teacherId": "1"}` | `{"code": 200, "message": "创建成功", "data": {"id": "2", "name": "线性代数", ...}}` |
| `/api/v1/courses/:id` | `PUT` | `course` | `Router` | 更新课程 | `{"name": "线性代数", "credit": 3, "teacherId": "2"}` | `{"code": 200, "message": "更新成功", "data": {"id": "2", "name": "线性代数", "credit": 3, ...}}` |
| `/api/v1/courses/:id` | `DELETE` | `course` | `Router` | 删除课程 | N/A | `{"code": 200, "message": "删除成功", "data": {}}` |
| `/api/v1/courses/batch` | `DELETE` | `course` | `Router` | 批量删除课程 | `{"ids": ["1", "2", "3"]}` | `{"code": 200, "message": "批量删除成功", "data": {}}` |
| `/api/v1/courses/options` | `GET` | `course` | `Router` | 获取课程选择列表 | N/A | `{"code": 200, "message": "获取成功", "data": [{"value": "1", "label": "高等数学"}, ...]}` |
| `/api/v1/courses/:id/students` | `GET` | `course` | `Router` | 获取课程学生列表 | N/A (查询参数: page, pageSize) | `{"code": 200, "message": "获取成功", "data": {"list": [...], "page": 1, "pageSize": 10, "total": 30}}` |

### 2.4 成绩管理API

| API路径 | 方法 | 模块/文件 | 类型 | 功能描述 | 请求体 (JSON) | 成功响应 (200 OK) |
| :--- | :--- | :--- | :--- | :--- | :--- | :--- |
| `/api/v1/grades` | `GET` | `grade` | `Router` | 获取成绩列表 | N/A (查询参数: page, pageSize, studentId, studentName, courseId, courseName, semester, minScore, maxScore) | `{"code": 200, "message": "获取成功", "data": {"list": [...], "page": 1, "pageSize": 10, "total": 200}}` |
| `/api/v1/grades/:id` | `GET` | `grade` | `Router` | 获取成绩详情 | N/A | `{"code": 200, "message": "获取成功", "data": {"id": "1", "studentId": "1", "studentName": "张三", "courseId": "1", "courseName": "高等数学", "score": 95, ...}}` |
| `/api/v1/grades` | `POST` | `grade` | `Router` | 创建成绩 | `{"studentId": "1", "courseId": "1", "score": 95, "semester": "2023-2024-1"}` | `{"code": 200, "message": "创建成功", "data": {"id": "1", "studentId": "1", ...}}` |
| `/api/v1/grades/:id` | `PUT` | `grade` | `Router` | 更新成绩 | `{"score": 98}` | `{"code": 200, "message": "更新成功", "data": {"id": "1", "score": 98, ...}}` |
| `/api/v1/grades/:id` | `DELETE` | `grade` | `Router` | 删除成绩 | N/A | `{"code": 200, "message": "删除成功", "data": {}}` |
| `/api/v1/grades/batch` | `DELETE` | `grade` | `Router` | 批量删除成绩 | `{"ids": ["1", "2", "3"]}` | `{"code": 200, "message": "批量删除成功", "data": {}}` |
| `/api/v1/grades/import` | `POST` | `grade` | `Router` | 导入成绩 | `multipart/form-data` (file) | `{"code": 200, "message": "导入成功", "data": {"success": 50, "failed": 2}}` |
| `/api/v1/grades/export` | `GET` | `grade` | `Router` | 导出成绩 | N/A (查询参数: studentId, courseId, semester) | 文件流 (Excel) |
| `/api/v1/grades/statistics` | `GET` | `grade` | `Router` | 获取成绩统计 | N/A (查询参数: courseId, semester) | `{"code": 200, "message": "获取成功", "data": {"average": 85.5, "passRate": 95, "distribution": {"excellent": 20, "good": 30, "pass": 40, "fail": 10}}}` |
| `/api/v1/students/:studentId/grades` | `GET` | `grade` | `Router` | 获取学生成绩 | N/A (查询参数: semester) | `{"code": 200, "message": "获取成功", "data": [{"courseId": "1", "courseName": "高等数学", "score": 95}, ...]}` |
| `/api/v1/courses/:courseId/grades` | `GET` | `grade` | `Router` | 获取课程成绩 | N/A (查询参数: semester) | `{"code": 200, "message": "获取成功", "data": [{"studentId": "1", "studentName": "张三", "score": 95}, ...]}` |

### 2.5 用户管理API

| API路径 | 方法 | 模块/文件 | 类型 | 功能描述 | 请求体 (JSON) | 成功响应 (200 OK) |
| :--- | :--- | :--- | :--- | :--- | :--- | :--- |
| `/api/v1/users` | `GET` | `user` | `Router` | 获取用户列表 | N/A (查询参数: page, pageSize, username, name, role) | `{"code": 200, "message": "获取成功", "data": {"list": [...], "page": 1, "pageSize": 10, "total": 20}}` |
| `/api/v1/users/:id` | `GET` | `user` | `Router` | 获取用户详情 | N/A | `{"code": 200, "message": "获取成功", "data": {"id": "1", "username": "admin", "name": "管理员", "role": "admin", ...}}` |
| `/api/v1/users` | `POST` | `user` | `Router` | 创建用户 | `{"username": "teacher1", "password": "123456", "name": "王老师", "role": "teacher", "department": "计算机学院"}` | `{"code": 200, "message": "创建成功", "data": {"id": "2", "username": "teacher1", ...}}` |
| `/api/v1/users/:id` | `PUT` | `user` | `Router` | 更新用户 | `{"name": "王教授", "role": "teacher", "department": "计算机学院"}` | `{"code": 200, "message": "更新成功", "data": {"id": "2", "name": "王教授", ...}}` |
| `/api/v1/users/:id` | `DELETE` | `user` | `Router` | 删除用户 | N/A | `{"code": 200, "message": "删除成功", "data": {}}` |
| `/api/v1/users/batch` | `DELETE` | `user` | `Router` | 批量删除用户 | `{"ids": ["2", "3", "4"]}` | `{"code": 200, "message": "批量删除成功", "data": {}}` |
| `/api/v1/users/:id/reset-password` | `POST` | `user` | `Router` | 重置用户密码 | `{"password": "123456"}` | `{"code": 200, "message": "密码重置成功", "data": {}}` |

### 2.6 教师管理API

| API路径 | 方法 | 模块/文件 | 类型 | 功能描述 | 请求体 (JSON) | 成功响应 (200 OK) |
| :--- | :--- | :--- | :--- | :--- | :--- | :--- |
| `/api/v1/teachers` | `GET` | `teacher` | `Router` | 获取教师列表 | N/A (查询参数: page, pageSize, name, department, title) | `{"code": 200, "message": "获取成功", "data": {"list": [...], "page": 1, "pageSize": 10, "total": 30}}` |
| `/api/v1/teachers/:id` | `GET` | `teacher` | `Router` | 获取教师详情 | N/A | `{"code": 200, "message": "获取成功", "data": {"id": "1", "name": "王老师", "department": "计算机学院", "title": "教授", ...}}` |
| `/api/v1/teachers` | `POST` | `teacher` | `Router` | 创建教师 | `{"name": "李老师", "department": "数学学院", "title": "副教授", "phone": "13900139000"}` | `{"code": 200, "message": "创建成功", "data": {"id": "2", "name": "李老师", ...}}` |
| `/api/v1/teachers/:id` | `PUT` | `teacher` | `Router` | 更新教师 | `{"name": "李教授", "title": "教授", "phone": "13900139001"}` | `{"code": 200, "message": "更新成功", "data": {"id": "2", "name": "李教授", ...}}` |
| `/api/v1/teachers/:id` | `DELETE` | `teacher` | `Router` | 删除教师 | N/A | `{"code": 200, "message": "删除成功", "data": {}}` |
| `/api/v1/teachers/batch` | `DELETE` | `teacher` | `Router` | 批量删除教师 | `{"ids": ["1", "2", "3"]}` | `{"code": 200, "message": "批量删除成功", "data": {}}` |
| `/api/v1/teachers/options` | `GET` | `teacher` | `Router` | 获取教师选择列表 | N/A | `{"code": 200, "message": "获取成功", "data": [{"value": "1", "label": "王老师"}, ...]}` |
| `/api/v1/teachers/:id/courses` | `GET` | `teacher` | `Router` | 获取教师课程 | N/A | `{"code": 200, "message": "获取成功", "data": [{"courseId": "1", "courseName": "高等数学"}, ...]}` |

### 2.7 考勤管理API

| API路径 | 方法 | 模块/文件 | 类型 | 功能描述 | 请求体 (JSON) | 成功响应 (200 OK) |
| :--- | :--- | :--- | :--- | :--- | :--- | :--- |
| `/api/v1/attendances` | `GET` | `attendance` | `Router` | 获取考勤列表 | N/A (查询参数: page, pageSize, studentId, studentName, courseId, courseName, date, status) | `{"code": 200, "message": "获取成功", "data": {"list": [...], "page": 1, "pageSize": 10, "total": 100}}` |
| `/api/v1/attendances/:id` | `GET` | `attendance` | `Router` | 获取考勤详情 | N/A | `{"code": 200, "message": "获取成功", "data": {"id": "1", "studentId": "1", "studentName": "张三", "courseId": "1", "courseName": "高等数学", "date": "2023-10-01", "status": "present"}}` |
| `/api/v1/attendances` | `POST` | `attendance` | `Router` | 创建考勤 | `{"studentId": "1", "courseId": "1", "date": "2023-10-01", "status": "present"}` | `{"code": 200, "message": "创建成功", "data": {"id": "1", "studentId": "1", ...}}` |
| `/api/v1/attendances/:id` | `PUT` | `attendance` | `Router` | 更新考勤 | `{"status": "late"}` | `{"code": 200, "message": "更新成功", "data": {"id": "1", "status": "late", ...}}` |
| `/api/v1/attendances/:id` | `DELETE` | `attendance` | `Router` | 删除考勤 | N/A | `{"code": 200, "message": "删除成功", "data": {}}` |
| `/api/v1/attendances/batch` | `POST` | `attendance` | `Router` | 批量创建考勤 | `{"courseId": "1", "date": "2023-10-01", "records": [{"studentId": "1", "status": "present"}, {"studentId": "2", "status": "absent"}]}` | `{"code": 200, "message": "批量创建成功", "data": {"success": 2, "failed": 0}}` |
| `/api/v1/attendances/import` | `POST` | `attendance` | `Router` | 导入考勤 | `multipart/form-data` (file) | `{"code": 200, "message": "导入成功", "data": {"success": 50, "failed": 0}}` |
| `/api/v1/attendances/export` | `GET` | `attendance` | `Router` | 导出考勤 | N/A (查询参数: courseId, date) | 文件流 (Excel) |
| `/api/v1/attendances/statistics` | `GET` | `attendance` | `Router` | 获取考勤统计 | N/A (查询参数: courseId, startDate, endDate) | `{"code": 200, "message": "获取成功", "data": {"total": 50, "present": 45, "absent": 3, "late": 2, "excused": 0}}` |

### 2.8 仪表盘API

| API路径 | 方法 | 模块/文件 | 类型 | 功能描述 | 请求体 (JSON) | 成功响应 (200 OK) |
| :--- | :--- | :--- | :--- | :--- | :--- | :--- |
| `/api/v1/dashboard/stats` | `GET` | `dashboard` | `Router` | 获取仪表盘统计数据 | N/A | `{"code": 200, "message": "获取成功", "data": {"studentCount": 1000, "courseCount": 50, "teacherCount": 30, "userCount": 20}}` |
| `/api/v1/dashboard/activities` | `GET` | `dashboard` | `Router` | 获取最近活动 | N/A (查询参数: limit) | `{"code": 200, "message": "获取成功", "data": [{"id": "1", "type": "login", "user": "admin", "action": "用户登录", "time": "2023-10-01 10:00:00"}, ...]}` |
| `/api/v1/dashboard/overview` | `GET` | `dashboard` | `Router` | 获取系统概览 | N/A | `{"code": 200, "message": "获取成功", "data": {"version": "1.0.0", "onlineUsers": 5, "diskUsage": "75%", "memoryUsage": "45%"}}` |
| `/api/v1/dashboard/grade-distribution` | `GET` | `dashboard` | `Router` | 获取成绩分布 | N/A (查询参数: semester) | `{"code": 200, "message": "获取成功", "data": {"excellent": 20, "good": 30, "pass": 40, "fail": 10}}` |

### 2.9 系统管理API

| API路径 | 方法 | 模块/文件 | 类型 | 功能描述 | 请求体 (JSON) | 成功响应 (200 OK) |
| :--- | :--- | :--- | :--- | :--- | :--- | :--- |
| `/api/v1/system/settings` | `GET` | `system` | `Router` | 获取系统设置 | N/A | `{"code": 200, "message": "获取成功", "data": {"systemName": "学生管理系统", "version": "1.0.0", "logo": "..."}}` |
| `/api/v1/system/settings` | `PUT` | `system` | `Router` | 更新系统设置 | `{"systemName": "学生管理系统", "logo": "..."}` | `{"code": 200, "message": "更新成功", "data": {"systemName": "学生管理系统", ...}}` |
| `/api/v1/system/logs` | `GET` | `system` | `Router` | 获取系统日志 | N/A (查询参数: page, pageSize, type, keyword) | `{"code": 200, "message": "获取成功", "data": {"list": [...], "page": 1, "pageSize": 10, "total": 1000}}` |
| `/api/v1/system/logs/clear` | `POST` | `system` | `Router` | 清空系统日志 | `{"days": 30}` | `{"code": 200, "message": "清空成功", "data": {"deleted": 500}}` |
| `/api/v1/system/backup` | `POST` | `system` | `Router` | 备份系统数据 | N/A | `{"code": 200, "message": "备份成功", "data": {"fileName": "backup_20231001.sql", "size": "10MB"}}` |
| `/api/v1/system/restore` | `POST` | `system` | `Router` | 恢复系统数据 | `multipart/form-data` (file) | `{"code": 200, "message": "恢复成功", "data": {}}` |
| `/api/v1/system/info` | `GET` | `system` | `Router` | 获取系统信息 | N/A | `{"code": 200, "message": "获取成功", "data": {"os": "Linux", "nodeVersion": "14.17.0", "database": "MySQL 8.0", "uptime": "7 days"}}` |

## 3. 数据模型设计

### 3.1 用户模型 (User)

| 字段名 | 数据类型 | 约束 | 描述 |
| :--- | :--- | :--- | :--- |
| `id` | `String` | `PK` | 用户ID |
| `username` | `String` | `Unique, Not Null` | 用户名 |
| `password` | `String` | `Not Null` | 密码（加密存储） |
| `name` | `String` | `Not Null` | 姓名 |
| `role` | `String` | `Not Null` | 角色 (admin, teacher, student) |
| `email` | `String` | `Unique` | 邮箱 |
| `phone` | `String` | | 电话 |
| `avatar` | `String` | | 头像 |
| `status` | `String` | `Not Null` | 状态 (active, inactive) |
| `createdAt` | `DateTime` | `Not Null` | 创建时间 |
| `updatedAt` | `DateTime` | `Not Null` | 更新时间 |

### 3.2 学生模型 (Student)

| 字段名 | 数据类型 | 约束 | 描述 |
| :--- | :--- | :--- | :--- |
| `id` | `String` | `PK` | 学生ID |
| `name` | `String` | `Not Null` | 姓名 |
| `gender` | `String` | `Not Null` | 性别 (male, female) |
| `age` | `Number` | `Not Null` | 年龄 |
| `className` | `String` | `Not Null` | 班级 |
| `major` | `String` | `Not Null` | 专业 |
| `studentId` | `String` | `Unique, Not Null` | 学号 |
| `email` | `String` | `Unique` | 邮箱 |
| `phone` | `String` | | 电话 |
| `address` | `String` | | 地址 |
| `status` | `String` | `Not Null` | 状态 (active, inactive) |
| `createdAt` | `DateTime` | `Not Null` | 创建时间 |
| `updatedAt` | `DateTime` | `Not Null` | 更新时间 |

### 3.3 教师模型 (Teacher)

| 字段名 | 数据类型 | 约束 | 描述 |
| :--- | :--- | :--- | :--- |
| `id` | `String` | `PK` | 教师ID |
| `name` | `String` | `Not Null` | 姓名 |
| `gender` | `String` | `Not Null` | 性别 (male, female) |
| `age` | `Number` | `Not Null` | 年龄 |
| `department` | `String` | `Not Null` | 部门 |
| `title` | `String` | `Not Null` | 职称 |
| `teacherId` | `String` | `Unique, Not Null` | 工号 |
| `email` | `String` | `Unique` | 邮箱 |
| `phone` | `String` | | 电话 |
| `status` | `String` | `Not Null` | 状态 (active, inactive) |
| `createdAt` | `DateTime` | `Not Null` | 创建时间 |
| `updatedAt` | `DateTime` | `Not Null` | 更新时间 |

### 3.4 课程模型 (Course)

| 字段名 | 数据类型 | 约束 | 描述 |
| :--- | :--- | :--- | :--- |
| `id` | `String` | `PK` | 课程ID |
| `name` | `String` | `Not Null` | 课程名称 |
| `code` | `String` | `Unique, Not Null` | 课程代码 |
| `credit` | `Number` | `Not Null` | 学分 |
| `department` | `String` | `Not Null` | 开课部门 |
| `teacherId` | `String` | `FK` | 授课教师ID |
| `teacherName` | `String` | `Not Null` | 授课教师姓名 |
| `description` | `String` | | 课程描述 |
| `status` | `String` | `Not Null` | 状态 (active, inactive) |
| `createdAt` | `DateTime` | `Not Null` | 创建时间 |
| `updatedAt` | `DateTime` | `Not Null` | 更新时间 |

### 3.5 成绩模型 (Grade)

| 字段名 | 数据类型 | 约束 | 描述 |
| :--- | :--- | :--- | :--- |
| `id` | `String` | `PK` | 成绩ID |
| `studentId` | `String` | `FK, Not Null` | 学生ID |
| `studentName` | `String` | `Not Null` | 学生姓名 |
| `courseId` | `String` | `FK, Not Null` | 课程ID |
| `courseName` | `String` | `Not Null` | 课程名称 |
| `score` | `Number` | `Not Null` | 分数 |
| `semester` | `String` | `Not Null` | 学期 |
| `createdAt` | `DateTime` | `Not Null` | 创建时间 |
| `updatedAt` | `DateTime` | `Not Null` | 更新时间 |

### 3.6 考勤模型 (Attendance)

| 字段名 | 数据类型 | 约束 | 描述 |
| :--- | :--- | :--- | :--- |
| `id` | `String` | `PK` | 考勤ID |
| `studentId` | `String` | `FK, Not Null` | 学生ID |
| `studentName` | `String` | `Not Null` | 学生姓名 |
| `courseId` | `String` | `FK, Not Null` | 课程ID |
| `courseName` | `String` | `Not Null` | 课程名称 |
| `date` | `Date` | `Not Null` | 考勤日期 |
| `status` | `String` | `Not Null` | 状态 (present, absent, late, excused) |
| `remark` | `String` | | 备注 |
| `createdAt` | `DateTime` | `Not Null` | 创建时间 |
| `updatedAt` | `DateTime` | `Not Null` | 更新时间 |

### 3.7 系统设置模型 (SystemSetting)

| 字段名 | 数据类型 | 约束 | 描述 |
| :--- | :--- | :--- | :--- |
| `id` | `String` | `PK` | 设置ID |
| `key` | `String` | `Unique, Not Null` | 设置键 |
| `value` | `String` | `Not Null` | 设置值 |
| `description` | `String` | | 描述 |
| `createdAt` | `DateTime` | `Not Null` | 创建时间 |
| `updatedAt` | `DateTime` | `Not Null` | 更新时间 |

### 3.8 系统日志模型 (SystemLog)

| 字段名 | 数据类型 | 约束 | 描述 |
| :--- | :--- | :--- | :--- |
| `id` | `String` | `PK` | 日志ID |
| `type` | `String` | `Not Null` | 日志类型 (login, operation, error) |
| `user` | `String` | | 操作用户 |
| `action` | `String` | `Not Null` | 操作描述 |
| `ip` | `String` | | 操作IP |
| `userAgent` | `String` | | 用户代理 |
| `details` | `String` | | 详细信息 |
| `createdAt` | `DateTime` | `Not Null` | 创建时间 |

## 4. 权限控制

### 4.1 角色定义

| 角色 | 描述 | 权限范围 |
| :--- | :--- | :--- |
| `admin` | 系统管理员 | 所有功能 |
| `teacher` | 教师 | 课程管理、成绩管理、考勤管理 |
| `student` | 学生 | 个人信息查看、成绩查询、课程查看 |

### 4.2 权限控制策略

- **基于角色的访问控制 (RBAC)**：根据用户角色限制API访问权限
- **API权限矩阵**：为每个API端点定义允许的角色
- **数据权限**：限制用户只能访问授权范围内的数据
- **操作权限**：限制用户只能执行授权范围内的操作

### 4.3 权限验证流程

1. 用户登录获取JWT令牌
2. 请求API时在Header中携带令牌
3. 服务器验证令牌有效性
4. 从令牌中解析用户角色
5. 检查用户角色是否有权限访问该API
6. 检查用户是否有权限操作请求的数据
7. 允许或拒绝请求

## 5. 安全措施

### 5.1 认证与授权

- **JWT令牌**：使用JSON Web Token进行身份认证
- **密码加密**：使用bcrypt等算法加密存储密码
- **令牌过期**：设置合理的令牌过期时间
- **刷新令牌**：实现令牌刷新机制
- **权限验证**：对每个API请求进行权限验证

### 5.2 数据安全

- **HTTPS**：使用HTTPS协议加密传输数据
- **输入验证**：对所有用户输入进行验证和过滤
- **SQL注入防护**：使用参数化查询或ORM框架
- **XSS防护**：对输出数据进行HTML转义
- **CSRF防护**：实现CSRF令牌验证

### 5.3 请求限制

- **速率限制**：限制API请求频率，防止暴力攻击
- **请求大小限制**：限制请求体大小，防止DoS攻击
- **文件上传限制**：限制上传文件大小和类型

### 5.4 日志与监控

- **操作日志**：记录所有关键操作
- **错误日志**：记录系统错误
- **安全日志**：记录可疑活动
- **性能监控**：监控API响应时间和系统资源使用

## 6. 性能优化

### 6.1 数据库优化

- **索引**：为常用查询字段创建索引
- **查询优化**：优化SQL查询，避免全表扫描
- **分页查询**：使用分页减少数据传输
- **缓存**：缓存热点数据

### 6.2 API优化

- **响应压缩**：使用gzip等压缩响应数据
- **批量操作**：支持批量创建、更新、删除
- **按需加载**：支持字段选择，减少数据传输
- **缓存策略**：实现合理的缓存策略

### 6.3 系统优化

- **连接池**：使用数据库连接池
- **负载均衡**：支持多实例部署
- **异步处理**：对耗时操作使用异步处理
- **资源限制**：合理设置系统资源限制

## 7. 部署与维护

### 7.1 部署方案

- **容器化**：使用Docker容器化部署
- **CI/CD**：实现持续集成和持续部署
- **环境分离**：开发、测试、生产环境分离

### 7.2 监控与告警

- **健康检查**：实现API健康检查端点
- **监控系统**：集成Prometheus、Grafana等监控工具
- **告警机制**：设置合理的告警阈值和通知方式

### 7.3 备份与恢复

- **数据备份**：定期备份数据库
- **配置备份**：备份系统配置
- **灾难恢复**：制定灾难恢复计划

## 8. 总结

本RESTful API接口设计遵循RESTful规范，提供了完整的学生管理系统功能，包括认证、学生管理、课程管理、成绩管理、用户管理、考勤管理、仪表盘和系统管理等模块。设计考虑了安全性、性能、可维护性等因素，为前端和后端的开发提供了清晰的接口规范。

通过本设计，系统可以实现：

- **模块化开发**：按功能模块划分API，便于团队协作
- **前后端分离**：前端通过API与后端交互，实现解耦
- **扩展性**：API设计考虑了未来功能扩展的可能性
- **安全性**：实现了多层次的安全防护措施
- **性能**：通过优化措施提高系统性能
- **可维护性**：清晰的接口设计和文档便于系统维护

本API设计为学生管理系统的开发提供了坚实的基础，确保系统能够满足用户的需求并具有良好的用户体验。