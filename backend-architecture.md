# 学生管理系统后端架构设计

## 1. 技术栈选型

| 分类 | 技术 | 版本 | 选型理由 |
| :--- | :--- | :--- | :--- |
| 基础框架 | Spring Boot | 3.2.0 | 快速构建、自动配置、内嵌容器，简化开发流程 |
| 安全框架 | Spring Security | 6.2.0 | 提供完整的认证和授权机制，支持JWT |
| 持久层框架 | MyBatis-Plus | 3.5.5 | 简化MyBatis开发，提供代码生成、分页等功能 |
| 数据库 | MySQL | 8.0 | 成熟稳定的关系型数据库，适合存储结构化数据 |
| 缓存 | Redis | 7.0+ | 用于缓存热点数据和管理Session/Token |
| API文档 | Swagger3 | 2.2.0 | 自动生成API文档，方便前端对接 |
| 工具库 | Lombok | 1.18.30 | 简化代码，减少样板代码 |
| 验证框架 | Spring Validation | 3.2.0 | 提供请求参数验证功能 |
| 日志框架 | Log4j2 | 2.20.0 | 提供更灵活的日志配置和更高的性能 |

## 2. 架构设计

### 2.1 分层架构

```
┌─────────────────────────┐
│        控制层           │
│    (Controller)         │
├─────────────────────────┤
│        服务层           │
│     (Service)           │
├─────────────────────────┤
│       业务逻辑层         │
│   (Business Logic)      │
├─────────────────────────┤
│        数据访问层        │
│   (Repository/Mapper)   │
├─────────────────────────┤
│        数据模型层        │
│     (Entity/Model)      │
└─────────────────────────┘
```

### 2.2 模块划分

| 模块 | 职责 | 对应前端需求 |
| :--- | :--- | :--- |
| auth | 认证和授权 | 登录、登出、获取用户信息 |
| user | 用户管理 | 用户CRUD、角色分配 |
| student | 学生管理 | 学生CRUD、导入导出 |
| teacher | 教师管理 | 教师CRUD、导入导出 |
| course | 课程管理 | 课程CRUD、课程选择 |
| grade | 成绩管理 | 成绩CRUD、统计分析 |
| attendance | 考勤管理 | 考勤记录、统计分析 |
| dashboard | 仪表盘 | 系统概览、统计数据 |
| system | 系统管理 | 角色管理、权限管理 |

### 2.3 核心流程图

#### 登录认证流程

```mermaid
sequenceDiagram
    participant Client as 前端
    participant Server as 后端
    participant Redis as Redis缓存
    participant DB as 数据库

    Client->>Server: POST /api/auth/login (username, password)
    Server->>DB: SELECT * FROM user WHERE username = ?
    alt 用户存在且密码正确
        DB-->>Server: 返回用户信息
        Server->>Server: 生成JWT Token
        Server->>Redis: 存储Token (key: token, value: userInfo, expire: 7天)
        Server-->>Client: 200 OK { "code": 200, "message": "登录成功", "data": { "token": "...", "user": {...} } }
    else 用户不存在或密码错误
        DB-->>Server: 返回空
        Server-->>Client: 401 Unauthorized { "code": 401, "message": "用户名或密码错误", "data": null }
    end
```

#### API请求权限验证流程

```mermaid
sequenceDiagram
    participant Client as 前端
    participant Server as 后端
    participant Redis as Redis缓存
    participant DB as 数据库

    Client->>Server: 请求API (带Authorization Header)
    Server->>Server: 提取Token
    alt Token不存在
        Server-->>Client: 401 Unauthorized { "code": 401, "message": "未授权", "data": null }
    else Token存在
        Server->>Redis: 验证Token是否有效
        alt Token有效
            Redis-->>Server: 返回用户信息
            Server->>Server: 检查用户权限
            alt 有权限
                Server->>DB: 执行业务操作
                DB-->>Server: 返回数据
                Server-->>Client: 200 OK { "code": 200, "message": "成功", "data": {...} }
            else 无权限
                Server-->>Client: 403 Forbidden { "code": 403, "message": "无权限", "data": null }
            end
        else Token无效或过期
            Redis-->>Server: 返回空
            Server-->>Client: 401 Unauthorized { "code": 401, "message": "Token已过期", "data": null }
        end
    end
```

## 3. 数据库设计

### 3.1 核心数据表

#### 用户表 (`user`)

| 字段名 | 数据类型 | 约束 | 描述 |
| :--- | :--- | :--- | :--- |
| `id` | `BIGINT` | `PRIMARY KEY, AUTO_INCREMENT` | 用户ID |
| `username` | `VARCHAR(50)` | `UNIQUE, NOT NULL` | 用户名 |
| `password` | `VARCHAR(100)` | `NOT NULL` | 密码（加密存储） |
| `name` | `VARCHAR(50)` | `NOT NULL` | 真实姓名 |
| `role` | `VARCHAR(20)` | `NOT NULL` | 角色（admin/teacher/student） |
| `email` | `VARCHAR(100)` | `UNIQUE` | 邮箱 |
| `phone` | `VARCHAR(20)` | `UNIQUE` | 手机号 |
| `status` | `TINYINT` | `DEFAULT 1` | 状态（1:启用, 0:禁用） |
| `create_time` | `DATETIME` | `DEFAULT CURRENT_TIMESTAMP` | 创建时间 |
| `update_time` | `DATETIME` | `DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP` | 更新时间 |

#### 学生表 (`student`)

| 字段名 | 数据类型 | 约束 | 描述 |
| :--- | :--- | :--- | :--- |
| `id` | `BIGINT` | `PRIMARY KEY, AUTO_INCREMENT` | 学生ID |
| `user_id` | `BIGINT` | `UNIQUE, NOT NULL, FOREIGN KEY REFERENCES user(id)` | 关联用户ID |
| `student_no` | `VARCHAR(20)` | `UNIQUE, NOT NULL` | 学号 |
| `gender` | `VARCHAR(10)` | `NOT NULL` | 性别 |
| `age` | `INT` | | 年龄 |
| `birthday` | `DATE` | | 出生日期 |
| `className` | `VARCHAR(50)` | `NOT NULL` | 班级 |
| `major` | `VARCHAR(50)` | `NOT NULL` | 专业 |
| `department` | `VARCHAR(50)` | `NOT NULL` | 院系 |
| `enrollment_date` | `DATE` | | 入学日期 |
| `graduation_date` | `DATE` | | 毕业日期 |
| `address` | `VARCHAR(200)` | | 地址 |
| `create_time` | `DATETIME` | `DEFAULT CURRENT_TIMESTAMP` | 创建时间 |
| `update_time` | `DATETIME` | `DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP` | 更新时间 |

#### 教师表 (`teacher`)

| 字段名 | 数据类型 | 约束 | 描述 |
| :--- | :--- | :--- | :--- |
| `id` | `BIGINT` | `PRIMARY KEY, AUTO_INCREMENT` | 教师ID |
| `user_id` | `BIGINT` | `UNIQUE, NOT NULL, FOREIGN KEY REFERENCES user(id)` | 关联用户ID |
| `teacher_no` | `VARCHAR(20)` | `UNIQUE, NOT NULL` | 工号 |
| `gender` | `VARCHAR(10)` | `NOT NULL` | 性别 |
| `age` | `INT` | | 年龄 |
| `title` | `VARCHAR(50)` | | 职称 |
| `department` | `VARCHAR(50)` | `NOT NULL` | 院系 |
| `specialty` | `VARCHAR(100)` | | 专业特长 |
| `create_time` | `DATETIME` | `DEFAULT CURRENT_TIMESTAMP` | 创建时间 |
| `update_time` | `DATETIME` | `DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP` | 更新时间 |

#### 课程表 (`course`)

| 字段名 | 数据类型 | 约束 | 描述 |
| :--- | :--- | :--- | :--- |
| `id` | `BIGINT` | `PRIMARY KEY, AUTO_INCREMENT` | 课程ID |
| `course_code` | `VARCHAR(20)` | `UNIQUE, NOT NULL` | 课程代码 |
| `course_name` | `VARCHAR(100)` | `NOT NULL` | 课程名称 |
| `credit` | `DECIMAL(3,1)` | `NOT NULL` | 学分 |
| `hours` | `INT` | `NOT NULL` | 课时 |
| `teacher_id` | `BIGINT` | `NOT NULL, FOREIGN KEY REFERENCES teacher(id)` | 授课教师ID |
| `department` | `VARCHAR(50)` | `NOT NULL` | 所属院系 |
| `description` | `TEXT` | | 课程描述 |
| `status` | `TINYINT` | `DEFAULT 1` | 状态（1:启用, 0:禁用） |
| `create_time` | `DATETIME` | `DEFAULT CURRENT_TIMESTAMP` | 创建时间 |
| `update_time` | `DATETIME` | `DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP` | 更新时间 |

#### 成绩表 (`grade`)

| 字段名 | 数据类型 | 约束 | 描述 |
| :--- | :--- | :--- | :--- |
| `id` | `BIGINT` | `PRIMARY KEY, AUTO_INCREMENT` | 成绩ID |
| `student_id` | `BIGINT` | `NOT NULL, FOREIGN KEY REFERENCES student(id)` | 学生ID |
| `course_id` | `BIGINT` | `NOT NULL, FOREIGN KEY REFERENCES course(id)` | 课程ID |
| `semester` | `VARCHAR(20)` | `NOT NULL` | 学期 |
| `score` | `DECIMAL(5,2)` | `NOT NULL` | 分数 |
| `grade_level` | `VARCHAR(10)` | | 等级（优秀、良好、及格、不及格） |
| `comment` | `TEXT` | | 评语 |
| `create_time` | `DATETIME` | `DEFAULT CURRENT_TIMESTAMP` | 创建时间 |
| `update_time` | `DATETIME` | `DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP` | 更新时间 |

#### 考勤表 (`attendance`)

| 字段名 | 数据类型 | 约束 | 描述 |
| :--- | :--- | :--- | :--- |
| `id` | `BIGINT` | `PRIMARY KEY, AUTO_INCREMENT` | 考勤ID |
| `student_id` | `BIGINT` | `NOT NULL, FOREIGN KEY REFERENCES student(id)` | 学生ID |
| `course_id` | `BIGINT` | `NOT NULL, FOREIGN KEY REFERENCES course(id)` | 课程ID |
| `date` | `DATE` | `NOT NULL` | 考勤日期 |
| `status` | `VARCHAR(10)` | `NOT NULL` | 状态（present:出勤, absent:缺勤, late:迟到, excused:请假） |
| `comment` | `TEXT` | | 备注 |
| `create_time` | `DATETIME` | `DEFAULT CURRENT_TIMESTAMP` | 创建时间 |
| `update_time` | `DATETIME` | `DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP` | 更新时间 |

#### 角色表 (`role`)

| 字段名 | 数据类型 | 约束 | 描述 |
| :--- | :--- | :--- | :--- |
| `id` | `BIGINT` | `PRIMARY KEY, AUTO_INCREMENT` | 角色ID |
| `role_code` | `VARCHAR(20)` | `UNIQUE, NOT NULL` | 角色代码 |
| `role_name` | `VARCHAR(50)` | `NOT NULL` | 角色名称 |
| `description` | `TEXT` | | 角色描述 |
| `create_time` | `DATETIME` | `DEFAULT CURRENT_TIMESTAMP` | 创建时间 |
| `update_time` | `DATETIME` | `DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP` | 更新时间 |

#### 权限表 (`permission`)

| 字段名 | 数据类型 | 约束 | 描述 |
| :--- | :--- | :--- | :--- |
| `id` | `BIGINT` | `PRIMARY KEY, AUTO_INCREMENT` | 权限ID |
| `perm_code` | `VARCHAR(50)` | `UNIQUE, NOT NULL` | 权限代码 |
| `perm_name` | `VARCHAR(100)` | `NOT NULL` | 权限名称 |
| `description` | `TEXT` | | 权限描述 |
| `create_time` | `DATETIME` | `DEFAULT CURRENT_TIMESTAMP` | 创建时间 |
| `update_time` | `DATETIME` | `DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP` | 更新时间 |

#### 角色权限关联表 (`role_permission`)

| 字段名 | 数据类型 | 约束 | 描述 |
| :--- | :--- | :--- | :--- |
| `id` | `BIGINT` | `PRIMARY KEY, AUTO_INCREMENT` | ID |
| `role_id` | `BIGINT` | `NOT NULL, FOREIGN KEY REFERENCES role(id)` | 角色ID |
| `permission_id` | `BIGINT` | `NOT NULL, FOREIGN KEY REFERENCES permission(id)` | 权限ID |
| `create_time` | `DATETIME` | `DEFAULT CURRENT_TIMESTAMP` | 创建时间 |

## 4. API设计

### 4.1 认证相关API

| API路径 | 方法 | 模块 | 功能描述 | 请求体 (JSON) | 成功响应 (200 OK) |
| :--- | :--- | :--- | :--- | :--- | :--- |
| `/api/auth/login` | `POST` | `auth` | 用户登录 | `{"username": "admin", "password": "123456"}` | `{"code": 200, "message": "登录成功", "data": {"token": "...", "user": {...}}}` |
| `/api/auth/logout` | `POST` | `auth` | 用户登出 | N/A | `{"code": 200, "message": "登出成功", "data": null}` |
| `/api/auth/info` | `GET` | `auth` | 获取用户信息 | N/A | `{"code": 200, "message": "获取成功", "data": {"id": 1, "username": "admin", "name": "管理员", "role": "admin", ...}}` |
| `/api/auth/update` | `PUT` | `auth` | 更新用户信息 | `{"name": "新名称", "email": "new@example.com", ...}` | `{"code": 200, "message": "更新成功", "data": {...}}` |
| `/api/auth/reset-password` | `POST` | `auth` | 重置密码 | `{"oldPassword": "123456", "newPassword": "654321"}` | `{"code": 200, "message": "密码重置成功", "data": null}` |

### 4.2 学生管理API

| API路径 | 方法 | 模块 | 功能描述 | 请求体 (JSON) | 成功响应 (200 OK) |
| :--- | :--- | :--- | :--- | :--- | :--- |
| `/api/students` | `GET` | `student` | 获取学生列表 | N/A (Query参数: page, pageSize, name, className, major, gender) | `{"code": 200, "message": "获取成功", "data": {"list": [...], "page": 1, "pageSize": 10, "total": 100}}` |
| `/api/students/{id}` | `GET` | `student` | 获取学生详情 | N/A | `{"code": 200, "message": "获取成功", "data": {...}}` |
| `/api/students` | `POST` | `student` | 创建学生 | `{"studentNo": "2023001", "name": "张三", "gender": "男", "className": "高一(1)班", "major": "计算机科学", ...}` | `{"code": 200, "message": "创建成功", "data": {...}}` |
| `/api/students/{id}` | `PUT` | `student` | 更新学生 | `{"name": "李四", "gender": "男", "className": "高一(2)班", ...}` | `{"code": 200, "message": "更新成功", "data": {...}}` |
| `/api/students/{id}` | `DELETE` | `student` | 删除学生 | N/A | `{"code": 200, "message": "删除成功", "data": null}` |
| `/api/students/batch` | `DELETE` | `student` | 批量删除学生 | `{"ids": [1, 2, 3]}` | `{"code": 200, "message": "批量删除成功", "data": null}` |
| `/api/students/import` | `POST` | `student` | 导入学生 | `multipart/form-data` (file) | `{"code": 200, "message": "导入成功", "data": {"success": 10, "failed": 0}}` |
| `/api/students/export` | `GET` | `student` | 导出学生 | N/A (Query参数: name, className, major, gender) | 文件下载 |
| `/api/students/search` | `GET` | `student` | 搜索学生 | N/A (Query参数: keyword) | `{"code": 200, "message": "搜索成功", "data": [...]}` |

### 4.3 课程管理API

| API路径 | 方法 | 模块 | 功能描述 | 请求体 (JSON) | 成功响应 (200 OK) |
| :--- | :--- | :--- | :--- | :--- | :--- |
| `/api/courses` | `GET` | `course` | 获取课程列表 | N/A (Query参数: page, pageSize, name, code, department, teacherId) | `{"code": 200, "message": "获取成功", "data": {"list": [...], "page": 1, "pageSize": 10, "total": 50}}` |
| `/api/courses/{id}` | `GET` | `course` | 获取课程详情 | N/A | `{"code": 200, "message": "获取成功", "data": {...}}` |
| `/api/courses` | `POST` | `course` | 创建课程 | `{"courseCode": "CS101", "courseName": "计算机基础", "credit": 3.0, "hours": 48, "teacherId": 1, "department": "计算机学院", ...}` | `{"code": 200, "message": "创建成功", "data": {...}}` |
| `/api/courses/{id}` | `PUT` | `course` | 更新课程 | `{"courseName": "计算机基础（修订版）", "credit": 3.5, ...}` | `{"code": 200, "message": "更新成功", "data": {...}}` |
| `/api/courses/{id}` | `DELETE` | `course` | 删除课程 | N/A | `{"code": 200, "message": "删除成功", "data": null}` |
| `/api/courses/batch` | `DELETE` | `course` | 批量删除课程 | `{"ids": [1, 2, 3]}` | `{"code": 200, "message": "批量删除成功", "data": null}` |
| `/api/courses/options` | `GET` | `course` | 获取课程选择列表 | N/A | `{"code": 200, "message": "获取成功", "data": [{"value": "1", "label": "计算机基础"}, ...]}` |

### 4.4 成绩管理API

| API路径 | 方法 | 模块 | 功能描述 | 请求体 (JSON) | 成功响应 (200 OK) |
| :--- | :--- | :--- | :--- | :--- | :--- |
| `/api/grades` | `GET` | `grade` | 获取成绩列表 | N/A (Query参数: page, pageSize, studentId, studentName, courseId, courseName, semester, minScore, maxScore) | `{"code": 200, "message": "获取成功", "data": {"list": [...], "page": 1, "pageSize": 10, "total": 200}}` |
| `/api/grades/{id}` | `GET` | `grade` | 获取成绩详情 | N/A | `{"code": 200, "message": "获取成功", "data": {...}}` |
| `/api/grades` | `POST` | `grade` | 创建成绩 | `{"studentId": 1, "courseId": 1, "semester": "2023-2024-1", "score": 95.5, ...}` | `{"code": 200, "message": "创建成功", "data": {...}}` |
| `/api/grades/{id}` | `PUT` | `grade` | 更新成绩 | `{"score": 98.0, "comment": "优秀", ...}` | `{"code": 200, "message": "更新成功", "data": {...}}` |
| `/api/grades/{id}` | `DELETE` | `grade` | 删除成绩 | N/A | `{"code": 200, "message": "删除成功", "data": null}` |
| `/api/grades/batch` | `DELETE` | `grade` | 批量删除成绩 | `{"ids": [1, 2, 3]}` | `{"code": 200, "message": "批量删除成功", "data": null}` |
| `/api/grades/statistics` | `GET` | `grade` | 获取成绩统计 | N/A (Query参数: courseId, semester) | `{"code": 200, "message": "获取成功", "data": {"average": 85.5, "max": 100, "min": 60, "distribution": [...]}}` |
| `/api/grades/import` | `POST` | `grade` | 导入成绩 | `multipart/form-data` (file) | `{"code": 200, "message": "导入成功", "data": {"success": 50, "failed": 2}}` |
| `/api/grades/export` | `GET` | `grade` | 导出成绩 | N/A (Query参数: studentId, courseId, semester) | 文件下载 |

### 4.5 仪表盘API

| API路径 | 方法 | 模块 | 功能描述 | 请求体 (JSON) | 成功响应 (200 OK) |
| :--- | :--- | :--- | :--- | :--- | :--- |
| `/api/dashboard/stats` | `GET` | `dashboard` | 获取仪表盘统计数据 | N/A | `{"code": 200, "message": "获取成功", "data": {"totalStudents": 1000, "totalTeachers": 50, "totalCourses": 80, "totalGrades": 5000}}` |
| `/api/dashboard/activities` | `GET` | `dashboard` | 获取最近活动 | N/A (Query参数: limit) | `{"code": 200, "message": "获取成功", "data": [{"id": 1, "type": "login", "user": "admin", "message": "管理员登录", "time": "2023-12-01 10:00:00"}, ...]}` |
| `/api/dashboard/overview` | `GET` | `dashboard` | 获取系统概览 | N/A | `{"code": 200, "message": "获取成功", "data": {"systemVersion": "1.0.0", "serverTime": "2023-12-01 10:00:00", "onlineUsers": 5, "databaseStatus": "healthy"}}` |

## 5. 安全设计

### 5.1 认证机制

- **JWT认证**：使用JSON Web Token进行无状态认证
- **密码加密**：使用BCrypt对密码进行加密存储
- **Token管理**：
  - Token有效期：7天
  - Token存储：Redis缓存
  - Token刷新：支持Token自动刷新

### 5.2 授权机制

- **基于角色的访问控制（RBAC）**：
  - 角色：admin（管理员）、teacher（教师）、student（学生）
  - 权限：细粒度权限控制，如 student:view, student:add, student:edit, student:delete 等

- **权限验证**：
  - 方法级权限控制：使用 `@PreAuthorize` 注解
  - 路径级权限控制：使用 Spring Security 配置
  - 动态权限验证：支持运行时权限检查

### 5.3 安全防护

- **XSS防护**：对输入输出进行转义处理
- **SQL注入防护**：使用MyBatis-Plus的参数化查询
- **CSRF防护**：实现CSRF Token验证
- **请求限流**：使用Redis实现请求速率限制
- **敏感信息保护**：
  - 密码加密存储
  - Token传输使用HTTPS
  - 敏感字段脱敏处理

## 6. 性能优化

### 6.1 数据库优化

- **索引优化**：为常用查询字段创建索引
- **SQL优化**：使用MyBatis-Plus的查询构建器，避免复杂SQL
- **连接池**：使用HikariCP连接池，优化数据库连接管理
- **分表分库**：对于大数据量的表，考虑分表分库

### 6.2 缓存优化

- **Redis缓存**：
  - 热点数据缓存：如用户信息、课程信息
  - 统计数据缓存：如仪表盘数据
  - Session/Token管理：使用Redis存储会话信息

- **多级缓存**：
  - 本地缓存：使用Caffeine缓存
  - 分布式缓存：使用Redis缓存

### 6.3 API优化

- **响应压缩**：启用Gzip压缩
- **批量操作**：支持批量CRUD操作
- **分页查询**：优化分页查询性能
- **异步处理**：对于耗时操作，使用异步处理

### 6.4 代码优化

- **懒加载**：使用懒加载减少不必要的数据加载
- **DTO模式**：使用DTO（数据传输对象）减少数据传输量
- **并行处理**：对于独立的任务，使用并行处理

## 7. 部署与监控

### 7.1 部署方案

- **容器化**：使用Docker容器化部署
- **编排**：使用Kubernetes进行容器编排
- **CI/CD**：配置GitLab CI或Jenkins实现持续集成和部署
- **环境管理**：
  - 开发环境
  - 测试环境
  - 生产环境

### 7.2 监控方案

- **日志监控**：使用ELK Stack（Elasticsearch + Logstash + Kibana）
- **应用监控**：使用Spring Boot Actuator + Prometheus + Grafana
- **数据库监控**：使用MySQL监控工具
- **告警机制**：配置邮件、短信告警

### 7.3 运维工具

- **配置中心**：使用Nacos或Consul
- **服务发现**：使用Eureka或Consul
- **分布式追踪**：使用Sleuth + Zipkin

## 8. 技术实现细节

### 8.1 项目结构

```
student-management-system/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── example/
│   │   │           └── student/
│   │   │               ├── common/
│   │   │               │   ├── annotation/
│   │   │               │   ├── config/
│   │   │               │   ├── constant/
│   │   │               │   ├── exception/
│   │   │               │   ├── handler/
│   │   │               │   ├── model/
│   │   │               │   ├── security/
│   │   │               │   └── util/
│   │   │               ├── module/
│   │   │               │   ├── auth/
│   │   │               │   ├── user/
│   │   │               │   ├── student/
│   │   │               │   ├── teacher/
│   │   │               │   ├── course/
│   │   │               │   ├── grade/
│   │   │               │   ├── attendance/
│   │   │               │   ├── dashboard/
│   │   │               │   └── system/
│   │   │               └── Application.java
│   │   └── resources/
│   │       ├── application.yml
│   │       ├── application-dev.yml
│   │       ├── application-test.yml
│   │       ├── application-prod.yml
│   │       └── mapper/
│   └── test/
├── pom.xml
├── Dockerfile
├── docker-compose.yml
└── .gitignore
```

### 8.2 核心配置

#### application.yml

```yaml
spring:
  application:
    name: student-management-system
  datasource:
    url: jdbc:mysql://localhost:3306/student_management?useUnicode=true&characterEncoding=utf8&useSSL=false&serverTimezone=Asia/Shanghai
    username: root
    password: root
    driver-class-name: com.mysql.cj.jdbc.Driver
    type: com.zaxxer.hikari.HikariDataSource
    hikari:
      minimum-idle: 5
      maximum-pool-size: 20
      connection-timeout: 30000
      idle-timeout: 600000
      max-lifetime: 1800000
  redis:
    host: localhost
    port: 6379
    password:
    database: 0
    timeout: 10000
  security:
    oauth2:
      resourceserver:
        jwt:
          jwk-set-uri: http://localhost:8080/oauth2/jwks
  mvc:
    pathmatch:
      matching-strategy: ant_path_matcher
  jackson:
    date-format: yyyy-MM-dd HH:mm:ss
    time-zone: Asia/Shanghai

mybatis-plus:
  mapper-locations: classpath:mapper/**/*.xml
  type-aliases-package: com.example.student.module.*.entity
  global-config:
    db-config:
      id-type: auto
      logic-delete-value: 1
      logic-not-delete-value: 0
  configuration:
    log-impl: org.apache.ibatis.logging.stdout.StdOutImpl
    map-underscore-to-camel-case: true

server:
  port: 8080
  servlet:
    context-path: /
  compression:
    enabled: true
    mime-types: application/json,application/xml,text/html,text/xml,text/plain

logging:
  level:
    root: info
    com.example.student: debug
  config: classpath:log4j2.xml

jwt:
  secret: your-secret-key
  expire: 604800
  refresh-expire: 1209600

swagger:
  enabled: true
  title: 学生管理系统API
  description: 学生管理系统后端API文档
  version: 1.0.0
  base-package: com.example.student.module
  contact:
    name: 开发团队
    email: dev@example.com
```

### 8.3 核心类设计

#### 认证相关

- **JwtTokenProvider**：JWT令牌生成和验证
- **JwtAuthenticationFilter**：JWT认证过滤器
- **SecurityConfig**：Spring Security配置

#### 通用模块

- **ResponseResult**：统一响应结果
- **GlobalExceptionHandler**：全局异常处理器
- **PageResult**：分页响应结果
- **BaseController**：基础控制器
- **BaseService**：基础服务

#### 业务模块

- **StudentController**：学生管理控制器
- **StudentService**：学生管理服务
- **StudentMapper**：学生管理数据访问
- **StudentEntity**：学生实体

## 9. 扩展性设计

### 9.1 模块化设计

- **功能模块化**：按功能划分模块，如学生管理、课程管理等
- **依赖管理**：使用Maven依赖管理，便于模块间依赖控制
- **接口隔离**：使用接口隔离原则，便于模块扩展

### 9.2 插件化设计

- **事件机制**：使用Spring的事件机制，支持插件扩展
- **钩子函数**：提供钩子函数，支持自定义处理逻辑
- **配置化**：使用配置文件管理系统参数，支持动态配置

### 9.3 微服务架构

- **服务拆分**：按功能拆分微服务，如认证服务、用户服务、学生服务等
- **服务通信**：使用Feign或RestTemplate进行服务间通信
- **服务治理**：使用Eureka或Consul进行服务注册和发现

## 10. 总结

本后端架构设计基于Spring Boot、Spring Security、MyBatis-Plus等主流技术栈，实现了学生管理系统的核心功能。架构采用分层设计，模块划分清晰，代码结构合理，具有良好的可扩展性和可维护性。

系统支持用户认证与授权、学生管理、教师管理、课程管理、成绩管理、考勤管理等功能，满足前端项目的需求。同时，系统还提供了完善的安全防护、性能优化和监控方案，确保系统的安全性、可靠性和高性能。

通过本架构设计，可以构建一个功能完整、性能优异、安全可靠的学生管理系统后端服务，为前端应用提供稳定的API支持。