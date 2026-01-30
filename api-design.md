# 学生管理系统API接口封装设计

## 1. API接口架构

### 1.1 整体架构

采用 Axios 作为网络请求库，按功能模块划分 API 接口，实现模块化管理。API 接口架构如下：

```
api/
├── index.ts              # API 接口入口
├── request.ts            # 网络请求封装
└── modules/              # 模块化接口
    ├── user.ts           # 用户接口
    ├── student.ts        # 学生接口
    ├── teacher.ts        # 教师接口
    ├── course.ts         # 课程接口
    ├── grade.ts          # 成绩接口
    ├── attendance.ts     # 考勤接口
    ├── dashboard.ts      # 仪表盘接口
    └── system.ts         # 系统接口
```

### 1.2 核心概念

1. **Request**：基础网络请求封装
2. **Interceptor**：请求/响应拦截器
3. **Module**：模块化 API 接口
4. **Type**：TypeScript 类型定义
5. **Error Handling**：错误处理机制

## 2. 网络请求封装

### 2.1 基础请求封装 (request.ts)

```typescript
import axios from 'axios'
import type { AxiosInstance, AxiosRequestConfig, AxiosResponse } from 'axios'
import type { ApiResponse, PaginatedResponse } from '@/types'

// API响应类型
interface ApiResponseWrapper<T = any> {
  code: number
  message: string
  data: T
}

// 分页响应类型
interface PaginatedResponseWrapper<T = any> {
  code: number
  message: string
  data: {
    list: T[]
    page: number
    pageSize: number
    total: number
  }
}

// 请求配置类型
export interface RequestConfig extends AxiosRequestConfig {
  // 自定义配置
  showLoading?: boolean
  showError?: boolean
  loadingText?: string
}

// 网络请求类
class Request {
  private instance: AxiosInstance

  constructor(config: AxiosRequestConfig) {
    // 创建axios实例
    this.instance = axios.create(config)

    // 配置请求拦截器
    this.setupInterceptors()
  }

  // 设置拦截器
  private setupInterceptors() {
    // 请求拦截器
    this.instance.interceptors.request.use(
      (config) => {
        // 添加认证token
        const token = localStorage.getItem('token')
        if (token) {
          config.headers.Authorization = `Bearer ${token}`
        }

        // 添加请求时间戳
        config.headers['X-Request-Time'] = new Date().toISOString()

        return config
      },
      (error) => {
        return Promise.reject(error)
      }
    )

    // 响应拦截器
    this.instance.interceptors.response.use(
      (response: AxiosResponse) => {
        // 处理响应数据
        const data = response.data

        // 检查响应状态
        if (data.code !== 200) {
          // 错误处理
          console.error('API Error:', data.message)
          return Promise.reject(new Error(data.message || '请求失败'))
        }

        return data
      },
      (error) => {
        // 处理网络错误
        if (error.response) {
          // 服务器返回错误状态码
          const status = error.response.status
          
          switch (status) {
            case 401:
              // 未授权，跳转到登录页
              window.location.href = '/login'
              break
            case 403:
              // 禁止访问
              console.error('禁止访问')
              break
            case 404:
              // 资源不存在
              console.error('资源不存在')
              break
            case 500:
              // 服务器错误
              console.error('服务器错误')
              break
            default:
              console.error('请求失败:', error.response.data.message || '未知错误')
          }
        } else if (error.request) {
          // 请求已发送但没有收到响应
          console.error('网络错误，请检查网络连接')
        } else {
          // 请求配置错误
          console.error('请求配置错误:', error.message)
        }

        return Promise.reject(error)
      }
    )
  }

  // 基础请求方法
  async request<T = any>(config: RequestConfig): Promise<T> {
    try {
      const response = await this.instance.request<ApiResponseWrapper<T>>(config)
      return response.data
    } catch (error) {
      throw error
    }
  }

  // GET请求
  async get<T = any>(url: string, params?: any, config?: RequestConfig): Promise<T> {
    return this.request<T>({
      ...config,
      method: 'GET',
      url,
      params
    })
  }

  // POST请求
  async post<T = any>(url: string, data?: any, config?: RequestConfig): Promise<T> {
    return this.request<T>({
      ...config,
      method: 'POST',
      url,
      data
    })
  }

  // PUT请求
  async put<T = any>(url: string, data?: any, config?: RequestConfig): Promise<T> {
    return this.request<T>({
      ...config,
      method: 'PUT',
      url,
      data
    })
  }

  // DELETE请求
  async delete<T = any>(url: string, params?: any, config?: RequestConfig): Promise<T> {
    return this.request<T>({
      ...config,
      method: 'DELETE',
      url,
      params
    })
  }

  // 上传文件
  async upload<T = any>(url: string, file: File, config?: RequestConfig): Promise<T> {
    const formData = new FormData()
    formData.append('file', file)

    return this.request<T>({
      ...config,
      method: 'POST',
      url,
      data: formData,
      headers: {
        'Content-Type': 'multipart/form-data',
        ...config?.headers
      }
    })
  }

  // 下载文件
  async download(url: string, params?: any, config?: RequestConfig): Promise<Blob> {
    const response = await this.instance.request({
      ...config,
      method: 'GET',
      url,
      params,
      responseType: 'blob'
    })

    return response.data
  }
}

// 创建请求实例
const request = new Request({
  baseURL: import.meta.env.VITE_API_BASE_URL,
  timeout: 10000,
  headers: {
    'Content-Type': 'application/json'
  }
})

export default request
```

### 2.2 API接口入口 (index.ts)

```typescript
import request from './request'
import * as userApi from './modules/user'
import * as studentApi from './modules/student'
import * as teacherApi from './modules/teacher'
import * as courseApi from './modules/course'
import * as gradeApi from './modules/grade'
import * as attendanceApi from './modules/attendance'
import * as dashboardApi from './modules/dashboard'
import * as systemApi from './modules/system'

// API接口导出
export {
  request,
  userApi,
  studentApi,
  teacherApi,
  courseApi,
  gradeApi,
  attendanceApi,
  dashboardApi,
  systemApi
}

export default {
  request,
  user: userApi,
  student: studentApi,
  teacher: teacherApi,
  course: courseApi,
  grade: gradeApi,
  attendance: attendanceApi,
  dashboard: dashboardApi,
  system: systemApi
}
```

## 3. 模块化API接口

### 3.1 用户接口 (user.ts)

```typescript
import request from '../request'
import type { UserInfo, LoginParams } from '@/types'

// 登录
export const loginApi = (params: LoginParams) => {
  return request.post<{ token: string; user: UserInfo }>('/api/auth/login', params)
}

// 登出
export const logoutApi = () => {
  return request.post('/api/auth/logout')
}

// 获取用户信息
export const getUserInfoApi = () => {
  return request.get<UserInfo>('/api/auth/info')
}

// 更新用户信息
export const updateUserInfoApi = (data: Partial<UserInfo>) => {
  return request.put<UserInfo>('/api/auth/update', data)
}

// 重置密码
export const resetPasswordApi = (params: { oldPassword: string; newPassword: string }) => {
  return request.post('/api/auth/reset-password', params)
}
```

### 3.2 学生接口 (student.ts)

```typescript
import request from '../request'
import type { Student, StudentQueryParams, PaginatedResponse } from '@/types'

// 获取学生列表
export const getStudentsApi = (params?: StudentQueryParams) => {
  return request.get<PaginatedResponse<Student>>('/api/students', params)
}

// 获取学生详情
export const getStudentApi = (id: string) => {
  return request.get<Student>(`/api/students/${id}`)
}

// 创建学生
export const createStudentApi = (data: Omit<Student, 'id'>) => {
  return request.post<Student>('/api/students', data)
}

// 更新学生
export const updateStudentApi = (id: string, data: Partial<Student>) => {
  return request.put<Student>(`/api/students/${id}`, data)
}

// 删除学生
export const deleteStudentApi = (id: string) => {
  return request.delete(`/api/students/${id}`)
}

// 批量删除学生
export const batchDeleteStudentsApi = (ids: string[]) => {
  return request.delete('/api/students/batch', { ids })
}

// 导入学生
export const importStudentsApi = (formData: FormData) => {
  return request.post('/api/students/import', formData, {
    headers: {
      'Content-Type': 'multipart/form-data'
    }
  })
}

// 导出学生
export const exportStudentsApi = (params?: StudentQueryParams) => {
  return request.get<Blob>('/api/students/export', params, {
    responseType: 'blob'
  })
}

// 搜索学生
export const searchStudentsApi = (keyword: string) => {
  return request.get<Student[]>('/api/students/search', { keyword })
}
```

### 3.3 课程接口 (course.ts)

```typescript
import request from '../request'
import type { Course, CourseQueryParams, PaginatedResponse } from '@/types'

// 获取课程列表
export const getCoursesApi = (params?: CourseQueryParams) => {
  return request.get<PaginatedResponse<Course>>('/api/courses', params)
}

// 获取课程详情
export const getCourseApi = (id: string) => {
  return request.get<Course>(`/api/courses/${id}`)
}

// 创建课程
export const createCourseApi = (data: Omit<Course, 'id'>) => {
  return request.post<Course>('/api/courses', data)
}

// 更新课程
export const updateCourseApi = (id: string, data: Partial<Course>) => {
  return request.put<Course>(`/api/courses/${id}`, data)
}

// 删除课程
export const deleteCourseApi = (id: string) => {
  return request.delete(`/api/courses/${id}`)
}

// 批量删除课程
export const batchDeleteCoursesApi = (ids: string[]) => {
  return request.delete('/api/courses/batch', { ids })
}

// 获取课程选择列表
export const getCourseOptionsApi = () => {
  return request.get<Array<{ value: string; label: string }>>('/api/courses/options')
}
```

### 3.4 成绩接口 (grade.ts)

```typescript
import request from '../request'
import type { Grade, GradeQueryParams, PaginatedResponse } from '@/types'

// 获取成绩列表
export const getGradesApi = (params?: GradeQueryParams) => {
  return request.get<PaginatedResponse<Grade>>('/api/grades', params)
}

// 获取成绩详情
export const getGradeApi = (id: string) => {
  return request.get<Grade>(`/api/grades/${id}`)
}

// 创建成绩
export const createGradeApi = (data: Omit<Grade, 'id'>) => {
  return request.post<Grade>('/api/grades', data)
}

// 更新成绩
export const updateGradeApi = (id: string, data: Partial<Grade>) => {
  return request.put<Grade>(`/api/grades/${id}`, data)
}

// 删除成绩
export const deleteGradeApi = (id: string) => {
  return request.delete(`/api/grades/${id}`)
}

// 批量删除成绩
export const batchDeleteGradesApi = (ids: string[]) => {
  return request.delete('/api/grades/batch', { ids })
}

// 获取成绩统计
export const getGradeStatisticsApi = (params?: { courseId?: string; semester?: string }) => {
  return request.get('/api/grades/statistics', params)
}

// 导入成绩
export const importGradesApi = (formData: FormData) => {
  return request.post('/api/grades/import', formData, {
    headers: {
      'Content-Type': 'multipart/form-data'
    }
  })
}

// 导出成绩
export const exportGradesApi = (params?: GradeQueryParams) => {
  return request.get<Blob>('/api/grades/export', params, {
    responseType: 'blob'
  })
}
```

### 3.5 仪表盘接口 (dashboard.ts)

```typescript
import request from '../request'

// 获取仪表盘统计数据
export const getDashboardStatsApi = () => {
  return request.get({
    url: '/api/dashboard/stats'
  })
}

// 获取最近活动
export const getRecentActivitiesApi = (params?: { limit?: number }) => {
  return request.get('/api/dashboard/activities', params)
}

// 获取系统概览
export const getSystemOverviewApi = () => {
  return request.get('/api/dashboard/overview')
}
```

## 4. TypeScript类型定义

### 4.1 API接口类型 (types/api.ts)

```typescript
// API响应类型
export interface ApiResponse<T = any> {
  code: number
  message: string
  data: T
}

// 分页响应类型
export interface PaginatedResponse<T = any> {
  list: T[]
  page: number
  pageSize: number
  total: number
}

// 登录参数类型
export interface LoginParams {
  username: string
  password: string
  remember?: boolean
}

// 分页查询参数类型
export interface PaginationParams {
  page?: number
  pageSize?: number
  sortBy?: string
  sortOrder?: 'asc' | 'desc'
}

// 学生查询参数类型
export interface StudentQueryParams extends PaginationParams {
  name?: string
  className?: string
  major?: string
  gender?: 'male' | 'female'
}

// 教师查询参数类型
export interface TeacherQueryParams extends PaginationParams {
  name?: string
  department?: string
  title?: string
}

// 课程查询参数类型
export interface CourseQueryParams extends PaginationParams {
  name?: string
  code?: string
  department?: string
  teacherId?: string
}

// 成绩查询参数类型
export interface GradeQueryParams extends PaginationParams {
  studentId?: string
  studentName?: string
  courseId?: string
  courseName?: string
  semester?: string
  minScore?: number
  maxScore?: number
}

// 考勤查询参数类型
export interface AttendanceQueryParams extends PaginationParams {
  studentId?: string
  studentName?: string
  courseId?: string
  courseName?: string
  date?: string
  status?: 'present' | 'absent' | 'late' | 'excused'
}
```

## 5. 错误处理机制

### 5.1 全局错误处理

```typescript
// 全局错误处理函数
export const handleApiError = (error: any): string => {
  if (error.response) {
    // 服务器返回错误
    const { status, data } = error.response
    
    switch (status) {
      case 400:
        return data.message || '请求参数错误'
      case 401:
        return '未授权，请重新登录'
      case 403:
        return '禁止访问'
      case 404:
        return '请求的资源不存在'
      case 408:
        return '请求超时'
      case 429:
        return '请求过于频繁，请稍后再试'
      case 500:
        return '服务器内部错误'
      case 502:
        return '网关错误'
      case 503:
        return '服务不可用'
      case 504:
        return '网关超时'
      default:
        return data.message || `请求失败 (${status})`
    }
  } else if (error.request) {
    // 请求已发送但没有收到响应
    return '网络错误，请检查网络连接'
  } else {
    // 请求配置错误
    return error.message || '请求失败'
  }
}

// 错误提示函数
export const showApiError = (error: any) => {
  const errorMessage = handleApiError(error)
  // 使用 Element Plus 的消息组件显示错误
  ElMessage.error(errorMessage)
  return errorMessage
}
```

### 5.2 接口调用错误处理

```typescript
import { showApiError } from '@/utils/error'
import { studentApi } from '@/api'

// 调用接口并处理错误
async function getStudents() {
  try {
    const response = await studentApi.getStudentsApi()
    // 处理成功响应
    return response
  } catch (error) {
    // 处理错误
    showApiError(error)
    throw error
  }
}
```

## 6. 请求/响应拦截器

### 6.1 自定义拦截器

```typescript
import axios from 'axios'

// 创建axios实例
const instance = axios.create({
  baseURL: import.meta.env.VITE_API_BASE_URL,
  timeout: 10000
})

// 请求拦截器
instance.interceptors.request.use(
  (config) => {
    // 添加认证token
    const token = localStorage.getItem('token')
    if (token) {
      config.headers.Authorization = `Bearer ${token}`
    }

    // 添加时间戳，防止缓存
    config.params = {
      ...config.params,
      _t: Date.now()
    }

    return config
  },
  (error) => {
    return Promise.reject(error)
  }
)

// 响应拦截器
instance.interceptors.response.use(
  (response) => {
    const data = response.data

    // 检查响应状态
    if (data.code !== 200) {
      // 错误处理
      return Promise.reject(new Error(data.message || '请求失败'))
    }

    return data
  },
  (error) => {
    // 网络错误处理
    if (error.response?.status === 401) {
      // 未授权，清除token并跳转到登录页
      localStorage.removeItem('token')
      window.location.href = '/login'
    }

    return Promise.reject(error)
  }
)

export default instance
```

## 7. API接口调用示例

### 7.1 基础调用

```typescript
import { studentApi } from '@/api'

// 获取学生列表
async function fetchStudents() {
  try {
    const response = await studentApi.getStudentsApi({
      page: 1,
      pageSize: 10,
      name: '张三'
    })
    console.log('学生列表:', response)
  } catch (error) {
    console.error('获取学生列表失败:', error)
  }
}

// 创建学生
async function createStudent() {
  try {
    const response = await studentApi.createStudentApi({
      name: '李四',
      gender: 'male',
      age: 18,
      className: '高一(1)班',
      major: '计算机科学',
      phone: '13800138000'
    })
    console.log('创建学生成功:', response)
  } catch (error) {
    console.error('创建学生失败:', error)
  }
}
```

### 7.2 在组件中使用

```vue
<template>
  <div class="student-list">
    <el-button type="primary" @click="fetchStudents">获取学生列表</el-button>
    <el-table :data="students">
      <el-table-column prop="name" label="姓名" />
      <el-table-column prop="gender" label="性别" />
      <el-table-column prop="age" label="年龄" />
      <el-table-column prop="className" label="班级" />
      <el-table-column prop="major" label="专业" />
    </el-table>
    <el-pagination
      v-model:current-page="pagination.currentPage"
      v-model:page-size="pagination.pageSize"
      :page-sizes="[10, 20, 50, 100]"
      layout="total, sizes, prev, pager, next, jumper"
      :total="pagination.total"
      @size-change="handleSizeChange"
      @current-change="handleCurrentChange"
    />
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { studentApi } from '@/api'
import type { Student } from '@/types'

const students = ref<Student[]>([])
const pagination = ref({
  currentPage: 1,
  pageSize: 10,
  total: 0
})

// 获取学生列表
async function fetchStudents() {
  try {
    const response = await studentApi.getStudentsApi({
      page: pagination.value.currentPage,
      pageSize: pagination.value.pageSize
    })
    students.value = response.list
    pagination.value.total = response.total
  } catch (error) {
    console.error('获取学生列表失败:', error)
  }
}

// 分页处理
function handleSizeChange(size: number) {
  pagination.value.pageSize = size
  fetchStudents()
}

function handleCurrentChange(current: number) {
  pagination.value.currentPage = current
  fetchStudents()
}

// 组件挂载时获取数据
onMounted(() => {
  fetchStudents()
})
</script>
```

### 7.3 在Store中使用

```typescript
import { defineStore } from 'pinia'
import { ref } from 'vue'
import { studentApi } from '@/api'
import type { Student, StudentQueryParams } from '@/types'

export const useStudentStore = defineStore('student', () => {
  const students = ref<Student[]>([])
  const loading = ref(false)
  const error = ref('')

  async function getStudents(params?: StudentQueryParams) {
    loading.value = true
    error.value = ''
    try {
      const response = await studentApi.getStudentsApi(params)
      students.value = response.list
      return response
    } catch (err: any) {
      error.value = err.message || '获取学生列表失败'
      throw err
    } finally {
      loading.value = false
    }
  }

  return {
    students,
    loading,
    error,
    getStudents
  }
})
```

## 8. 性能优化

### 8.1 请求缓存

```typescript
// 简单的请求缓存
const cache: Record<string, { data: any; timestamp: number }> = {}

// 带缓存的请求方法
export async function cachedRequest<T = any>(
  key: string,
  requestFn: () => Promise<T>,
  ttl: number = 5 * 60 * 1000 // 默认缓存5分钟
): Promise<T> {
  // 检查缓存
  const cachedItem = cache[key]
  const now = Date.now()
  
  if (cachedItem && now - cachedItem.timestamp < ttl) {
    return cachedItem.data
  }
  
  // 缓存不存在或已过期，重新请求
  const data = await requestFn()
  
  // 更新缓存
  cache[key] = {
    data,
    timestamp: now
  }
  
  return data
}

// 使用缓存请求
async function getCoursesWithCache() {
  return cachedRequest('courses', () => courseApi.getCoursesApi())
}
```

### 8.2 请求防抖

```typescript
// 防抖函数
export function debounce<T extends (...args: any[]) => any>(
  func: T,
  wait: number
): (...args: Parameters<T>) => Promise<ReturnType<T>> {
  let timeout: ReturnType<typeof setTimeout> | null = null
  
  return async (...args: Parameters<T>) => {
    if (timeout) {
      clearTimeout(timeout)
    }
    
    return new Promise<ReturnType<T>>((resolve) => {
      timeout = setTimeout(async () => {
        const result = await func(...args)
        resolve(result)
      }, wait)
    })
  }
}

// 使用防抖
const debouncedSearch = debounce((keyword: string) => {
  return studentApi.searchStudentsApi(keyword)
}, 300)

// 在输入框中使用
async function handleSearch(keyword: string) {
  const results = await debouncedSearch(keyword)
  // 处理搜索结果
}
```

### 8.3 批量请求

```typescript
// 批量请求函数
export async function batchRequest<T = any>(
  requests: Array<() => Promise<T>>
): Promise<T[]> {
  return Promise.all(requests)
}

// 使用批量请求
async function loadDashboardData() {
  const [stats, activities, overview] = await batchRequest([
    () => dashboardApi.getDashboardStatsApi(),
    () => dashboardApi.getRecentActivitiesApi(),
    () => dashboardApi.getSystemOverviewApi()
  ])
  
  return {
    stats,
    activities,
    overview
  }
}
```

## 9. 安全措施

### 9.1 请求安全

1. **HTTPS**：使用 HTTPS 协议加密传输
2. **Token**：使用 JWT 令牌进行身份认证
3. **CSRF**：添加 CSRF 令牌防止跨站请求伪造
4. **Request Header**：设置合理的请求头

### 9.2 响应安全

1. **CORS**：配置正确的 CORS 策略
2. **Response Header**：设置安全的响应头
3. **Data Sanitization**：对响应数据进行 sanitization

### 9.3 错误处理安全

1. **Error Masking**：生产环境中不暴露详细错误信息
2. **Logging**：记录错误日志但不显示给用户
3. **Rate Limiting**：实现请求速率限制，防止暴力攻击

## 10. 总结

本 API 接口封装设计基于 Axios 实现，具有以下特点：

1. **模块化**：按功能模块划分 API 接口，结构清晰
2. **类型安全**：使用 TypeScript 为接口添加类型定义
3. **错误处理**：完善的错误处理机制，提高系统稳定性
4. **拦截器**：使用请求/响应拦截器处理通用逻辑
5. **性能优化**：实现请求缓存、防抖、批量请求等优化
6. **安全措施**：添加多种安全措施，确保数据传输安全
7. **易用性**：提供简洁的 API 调用方式，降低使用成本

通过这套 API 接口封装方案，可以实现：

- 系统与后端的高效交互
- 统一的错误处理和异常捕获
- 良好的类型提示和代码智能感知
- 优化的网络请求性能
- 安全的数据传输

为学生管理系统提供一个稳定、高效、安全的 API 接口层。