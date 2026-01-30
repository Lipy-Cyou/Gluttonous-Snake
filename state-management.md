# 学生管理系统状态管理方案设计

## 1. 状态管理架构

### 1.1 整体架构

采用 Pinia 作为状态管理库，按功能模块划分状态，实现模块化管理。状态管理架构如下：

```
store/
├── index.ts              # 状态管理入口
└── modules/              # 模块化状态
    ├── user.ts           # 用户状态
    ├── student.ts        # 学生状态
    ├── teacher.ts        # 教师状态
    ├── course.ts         # 课程状态
    ├── grade.ts          # 成绩状态
    ├── attendance.ts     # 考勤状态
    ├── dashboard.ts      # 仪表盘状态
    └── system.ts         # 系统状态
```

### 1.2 核心概念

1. **State**：存储状态数据
2. **Getters**：计算派生状态
3. **Actions**：异步操作和业务逻辑
4. **Plugins**：状态持久化、日志等

## 2. 状态管理模块设计

### 2.1 用户状态 (user.ts)

```typescript
import { defineStore } from 'pinia'
import { ref, computed } from 'vue'
import type { UserInfo } from '@/types'
import { loginApi, logoutApi, getUserInfoApi } from '@/api/modules/user'

export const useUserStore = defineStore('user', () => {
  // State
  const userInfo = ref<UserInfo | null>(null)
  const token = ref<string>('')
  const loading = ref<boolean>(false)
  const error = ref<string>('')

  // Getters
  const isAuthenticated = computed(() => !!token.value)
  const username = computed(() => userInfo.value?.name || '')
  const userRole = computed(() => userInfo.value?.role || '')

  // Actions
  async function login(username: string, password: string) {
    loading.value = true
    error.value = ''
    try {
      const response = await loginApi({ username, password })
      token.value = response.token
      await getUserInfo()
      return response
    } catch (err: any) {
      error.value = err.message || '登录失败'
      throw err
    } finally {
      loading.value = false
    }
  }

  async function logout() {
    try {
      await logoutApi()
    } catch (err) {
      console.error('Logout error:', err)
    } finally {
      userInfo.value = null
      token.value = ''
    }
  }

  async function getUserInfo() {
    loading.value = true
    try {
      const response = await getUserInfoApi()
      userInfo.value = response
      return response
    } catch (err: any) {
      error.value = err.message || '获取用户信息失败'
      throw err
    } finally {
      loading.value = false
    }
  }

  function setToken(newToken: string) {
    token.value = newToken
  }

  return {
    // State
    userInfo,
    token,
    loading,
    error,
    // Getters
    isAuthenticated,
    username,
    userRole,
    // Actions
    login,
    logout,
    getUserInfo,
    setToken
  }
})
```

### 2.2 学生状态 (student.ts)

```typescript
import { defineStore } from 'pinia'
import { ref, computed } from 'vue'
import type { Student, StudentQueryParams, Pagination } from '@/types'
import { 
  getStudentsApi, 
  getStudentApi, 
  createStudentApi, 
  updateStudentApi, 
  deleteStudentApi,
  importStudentsApi,
  exportStudentsApi
} from '@/api/modules/student'

export const useStudentStore = defineStore('student', () => {
  // State
  const students = ref<Student[]>([])
  const currentStudent = ref<Student | null>(null)
  const pagination = ref<Pagination>({
    currentPage: 1,
    pageSize: 10,
    total: 0
  })
  const loading = ref<boolean>(false)
  const error = ref<string>('')
  const queryParams = ref<StudentQueryParams>({})

  // Getters
  const totalStudents = computed(() => pagination.value.total)
  const studentList = computed(() => students.value)
  const hasStudents = computed(() => students.value.length > 0)

  // Actions
  async function getStudents(params?: StudentQueryParams) {
    loading.value = true
    error.value = ''
    try {
      const query = { ...queryParams.value, ...params }
      const response = await getStudentsApi(query)
      students.value = response.data
      pagination.value = {
        currentPage: response.page,
        pageSize: response.pageSize,
        total: response.total
      }
      queryParams.value = query
      return response
    } catch (err: any) {
      error.value = err.message || '获取学生列表失败'
      throw err
    } finally {
      loading.value = false
    }
  }

  async function getStudent(id: string) {
    loading.value = true
    try {
      const response = await getStudentApi(id)
      currentStudent.value = response
      return response
    } catch (err: any) {
      error.value = err.message || '获取学生信息失败'
      throw err
    } finally {
      loading.value = false
    }
  }

  async function createStudent(data: Omit<Student, 'id'>) {
    loading.value = true
    try {
      const response = await createStudentApi(data)
      await getStudents() // 重新获取列表
      return response
    } catch (err: any) {
      error.value = err.message || '创建学生失败'
      throw err
    } finally {
      loading.value = false
    }
  }

  async function updateStudent(id: string, data: Partial<Student>) {
    loading.value = true
    try {
      const response = await updateStudentApi(id, data)
      await getStudents() // 重新获取列表
      return response
    } catch (err: any) {
      error.value = err.message || '更新学生信息失败'
      throw err
    } finally {
      loading.value = false
    }
  }

  async function deleteStudent(id: string) {
    loading.value = true
    try {
      const response = await deleteStudentApi(id)
      await getStudents() // 重新获取列表
      return response
    } catch (err: any) {
      error.value = err.message || '删除学生失败'
      throw err
    } finally {
      loading.value = false
    }
  }

  async function importStudents(file: File) {
    loading.value = true
    try {
      const formData = new FormData()
      formData.append('file', file)
      const response = await importStudentsApi(formData)
      await getStudents() // 重新获取列表
      return response
    } catch (err: any) {
      error.value = err.message || '导入学生失败'
      throw err
    } finally {
      loading.value = false
    }
  }

  async function exportStudents(params?: StudentQueryParams) {
    try {
      const query = { ...queryParams.value, ...params }
      const response = await exportStudentsApi(query)
      // 处理导出文件
      const blob = new Blob([response], { type: 'application/vnd.openxmlformats-officedocument.spreadsheetml.sheet' })
      const url = URL.createObjectURL(blob)
      const link = document.createElement('a')
      link.href = url
      link.download = `students_${new Date().toISOString().split('T')[0]}.xlsx`
      link.click()
      URL.revokeObjectURL(url)
      return response
    } catch (err: any) {
      error.value = err.message || '导出学生失败'
      throw err
    }
  }

  function resetQueryParams() {
    queryParams.value = {}
    pagination.value = {
      currentPage: 1,
      pageSize: 10,
      total: 0
    }
  }

  return {
    // State
    students,
    currentStudent,
    pagination,
    loading,
    error,
    queryParams,
    // Getters
    totalStudents,
    studentList,
    hasStudents,
    // Actions
    getStudents,
    getStudent,
    createStudent,
    updateStudent,
    deleteStudent,
    importStudents,
    exportStudents,
    resetQueryParams
  }
})
```

### 2.3 课程状态 (course.ts)

```typescript
import { defineStore } from 'pinia'
import { ref, computed } from 'vue'
import type { Course, CourseQueryParams, Pagination } from '@/types'
import { 
  getCoursesApi, 
  getCourseApi, 
  createCourseApi, 
  updateCourseApi, 
  deleteCourseApi
} from '@/api/modules/course'

export const useCourseStore = defineStore('course', () => {
  // State
  const courses = ref<Course[]>([])
  const currentCourse = ref<Course | null>(null)
  const pagination = ref<Pagination>({
    currentPage: 1,
    pageSize: 10,
    total: 0
  })
  const loading = ref<boolean>(false)
  const error = ref<string>('')
  const queryParams = ref<CourseQueryParams>({})

  // Getters
  const totalCourses = computed(() => pagination.value.total)
  const courseList = computed(() => courses.value)
  const hasCourses = computed(() => courses.value.length > 0)

  // Actions
  async function getCourses(params?: CourseQueryParams) {
    loading.value = true
    error.value = ''
    try {
      const query = { ...queryParams.value, ...params }
      const response = await getCoursesApi(query)
      courses.value = response.data
      pagination.value = {
        currentPage: response.page,
        pageSize: response.pageSize,
        total: response.total
      }
      queryParams.value = query
      return response
    } catch (err: any) {
      error.value = err.message || '获取课程列表失败'
      throw err
    } finally {
      loading.value = false
    }
  }

  async function getCourse(id: string) {
    loading.value = true
    try {
      const response = await getCourseApi(id)
      currentCourse.value = response
      return response
    } catch (err: any) {
      error.value = err.message || '获取课程信息失败'
      throw err
    } finally {
      loading.value = false
    }
  }

  async function createCourse(data: Omit<Course, 'id'>) {
    loading.value = true
    try {
      const response = await createCourseApi(data)
      await getCourses() // 重新获取列表
      return response
    } catch (err: any) {
      error.value = err.message || '创建课程失败'
      throw err
    } finally {
      loading.value = false
    }
  }

  async function updateCourse(id: string, data: Partial<Course>) {
    loading.value = true
    try {
      const response = await updateCourseApi(id, data)
      await getCourses() // 重新获取列表
      return response
    } catch (err: any) {
      error.value = err.message || '更新课程信息失败'
      throw err
    } finally {
      loading.value = false
    }
  }

  async function deleteCourse(id: string) {
    loading.value = true
    try {
      const response = await deleteCourseApi(id)
      await getCourses() // 重新获取列表
      return response
    } catch (err: any) {
      error.value = err.message || '删除课程失败'
      throw err
    } finally {
      loading.value = false
    }
  }

  function resetQueryParams() {
    queryParams.value = {}
    pagination.value = {
      currentPage: 1,
      pageSize: 10,
      total: 0
    }
  }

  return {
    // State
    courses,
    currentCourse,
    pagination,
    loading,
    error,
    queryParams,
    // Getters
    totalCourses,
    courseList,
    hasCourses,
    // Actions
    getCourses,
    getCourse,
    createCourse,
    updateCourse,
    deleteCourse,
    resetQueryParams
  }
})
```

### 2.4 成绩状态 (grade.ts)

```typescript
import { defineStore } from 'pinia'
import { ref, computed } from 'vue'
import type { Grade, GradeQueryParams, Pagination } from '@/types'
import { 
  getGradesApi, 
  getGradeApi, 
  createGradeApi, 
  updateGradeApi, 
  deleteGradeApi,
  getGradeStatisticsApi
} from '@/api/modules/grade'

export const useGradeStore = defineStore('grade', () => {
  // State
  const grades = ref<Grade[]>([])
  const currentGrade = ref<Grade | null>(null)
  const statistics = ref<any>(null)
  const pagination = ref<Pagination>({
    currentPage: 1,
    pageSize: 10,
    total: 0
  })
  const loading = ref<boolean>(false)
  const error = ref<string>('')
  const queryParams = ref<GradeQueryParams>({})

  // Getters
  const totalGrades = computed(() => pagination.value.total)
  const gradeList = computed(() => grades.value)
  const hasGrades = computed(() => grades.value.length > 0)
  const averageScore = computed(() => {
    if (!grades.value.length) return 0
    const sum = grades.value.reduce((acc, grade) => acc + grade.score, 0)
    return (sum / grades.value.length).toFixed(2)
  })

  // Actions
  async function getGrades(params?: GradeQueryParams) {
    loading.value = true
    error.value = ''
    try {
      const query = { ...queryParams.value, ...params }
      const response = await getGradesApi(query)
      grades.value = response.data
      pagination.value = {
        currentPage: response.page,
        pageSize: response.pageSize,
        total: response.total
      }
      queryParams.value = query
      return response
    } catch (err: any) {
      error.value = err.message || '获取成绩列表失败'
      throw err
    } finally {
      loading.value = false
    }
  }

  async function getGrade(id: string) {
    loading.value = true
    try {
      const response = await getGradeApi(id)
      currentGrade.value = response
      return response
    } catch (err: any) {
      error.value = err.message || '获取成绩信息失败'
      throw err
    } finally {
      loading.value = false
    }
  }

  async function createGrade(data: Omit<Grade, 'id'>) {
    loading.value = true
    try {
      const response = await createGradeApi(data)
      await getGrades() // 重新获取列表
      return response
    } catch (err: any) {
      error.value = err.message || '创建成绩失败'
      throw err
    } finally {
      loading.value = false
    }
  }

  async function updateGrade(id: string, data: Partial<Grade>) {
    loading.value = true
    try {
      const response = await updateGradeApi(id, data)
      await getGrades() // 重新获取列表
      return response
    } catch (err: any) {
      error.value = err.message || '更新成绩信息失败'
      throw err
    } finally {
      loading.value = false
    }
  }

  async function deleteGrade(id: string) {
    loading.value = true
    try {
      const response = await deleteGradeApi(id)
      await getGrades() // 重新获取列表
      return response
    } catch (err: any) {
      error.value = err.message || '删除成绩失败'
      throw err
    } finally {
      loading.value = false
    }
  }

  async function getGradeStatistics(params?: any) {
    loading.value = true
    try {
      const response = await getGradeStatisticsApi(params)
      statistics.value = response
      return response
    } catch (err: any) {
      error.value = err.message || '获取成绩统计失败'
      throw err
    } finally {
      loading.value = false
    }
  }

  function resetQueryParams() {
    queryParams.value = {}
    pagination.value = {
      currentPage: 1,
      pageSize: 10,
      total: 0
    }
  }

  return {
    // State
    grades,
    currentGrade,
    statistics,
    pagination,
    loading,
    error,
    queryParams,
    // Getters
    totalGrades,
    gradeList,
    hasGrades,
    averageScore,
    // Actions
    getGrades,
    getGrade,
    createGrade,
    updateGrade,
    deleteGrade,
    getGradeStatistics,
    resetQueryParams
  }
})
```

### 2.5 仪表盘状态 (dashboard.ts)

```typescript
import { defineStore } from 'pinia'
import { ref, computed } from 'vue'
import { getDashboardStatsApi, getRecentActivitiesApi } from '@/api/modules/dashboard'

export const useDashboardStore = defineStore('dashboard', () => {
  // State
  const stats = ref({
    totalStudents: 0,
    totalTeachers: 0,
    totalCourses: 0,
    totalGrades: 0,
    attendanceRate: 0,
    averageScore: 0
  })
  const recentActivities = ref<any[]>([])
  const loading = ref<boolean>(false)
  const error = ref<string>('')

  // Getters
  const formattedStats = computed(() => [
    {
      key: 'totalStudents',
      label: '学生总数',
      value: stats.value.totalStudents,
      icon: 'User',
      color: 'primary'
    },
    {
      key: 'totalTeachers',
      label: '教师总数',
      value: stats.value.totalTeachers,
      icon: 'Avatar',
      color: 'success'
    },
    {
      key: 'totalCourses',
      label: '课程总数',
      value: stats.value.totalCourses,
      icon: 'Document',
      color: 'warning'
    },
    {
      key: 'attendanceRate',
      label: '出勤率',
      value: `${stats.value.attendanceRate}%`,
      icon: 'Check',
      color: 'danger'
    }
  ])

  // Actions
  async function getDashboardStats() {
    loading.value = true
    error.value = ''
    try {
      const response = await getDashboardStatsApi()
      stats.value = response
      return response
    } catch (err: any) {
      error.value = err.message || '获取仪表盘统计失败'
      throw err
    } finally {
      loading.value = false
    }
  }

  async function getRecentActivities() {
    loading.value = true
    try {
      const response = await getRecentActivitiesApi()
      recentActivities.value = response
      return response
    } catch (err: any) {
      error.value = err.message || '获取最近活动失败'
      throw err
    } finally {
      loading.value = false
    }
  }

  async function refreshDashboard() {
    await Promise.all([
      getDashboardStats(),
      getRecentActivities()
    ])
  }

  return {
    // State
    stats,
    recentActivities,
    loading,
    error,
    // Getters
    formattedStats,
    // Actions
    getDashboardStats,
    getRecentActivities,
    refreshDashboard
  }
})
```

## 3. 状态管理配置

### 3.1 状态管理入口 (index.ts)

```typescript
import { createPinia } from 'pinia'
import piniaPluginPersistedstate from 'pinia-plugin-persistedstate'

const pinia = createPinia()

// 配置状态持久化
pinia.use(piniaPluginPersistedstate({
  key: 'student-management-system',
  storage: localStorage,
  paths: ['user.token', 'user.userInfo']
}))

export default pinia
```

### 3.2 类型定义 (types/index.ts)

```typescript
// 用户类型
export interface UserInfo {
  id: string
  name: string
  username: string
  role: string
  avatar?: string
  phone?: string
  email?: string
}

// 学生类型
export interface Student {
  id: string
  name: string
  gender: 'male' | 'female'
  age: number
  className: string
  major: string
  phone: string
  email?: string
  avatar?: string
  createdAt: string
  updatedAt: string
}

export interface StudentQueryParams {
  page?: number
  pageSize?: number
  name?: string
  className?: string
  major?: string
  gender?: 'male' | 'female'
}

// 教师类型
export interface Teacher {
  id: string
  name: string
  gender: 'male' | 'female'
  age: number
  title: string
  department: string
  phone: string
  email?: string
  avatar?: string
  createdAt: string
  updatedAt: string
}

export interface TeacherQueryParams {
  page?: number
  pageSize?: number
  name?: string
  department?: string
  title?: string
}

// 课程类型
export interface Course {
  id: string
  name: string
  code: string
  credit: number
  hours: number
  teacherId: string
  teacherName?: string
  department: string
  description?: string
  createdAt: string
  updatedAt: string
}

export interface CourseQueryParams {
  page?: number
  pageSize?: number
  name?: string
  code?: string
  department?: string
  teacherId?: string
}

// 成绩类型
export interface Grade {
  id: string
  studentId: string
  studentName?: string
  courseId: string
  courseName?: string
  score: number
  semester: string
  createdAt: string
  updatedAt: string
}

export interface GradeQueryParams {
  page?: number
  pageSize?: number
  studentId?: string
  studentName?: string
  courseId?: string
  courseName?: string
  semester?: string
  minScore?: number
  maxScore?: number
}

// 考勤类型
export interface Attendance {
  id: string
  studentId: string
  studentName?: string
  courseId: string
  courseName?: string
  date: string
  status: 'present' | 'absent' | 'late' | 'excused'
  reason?: string
  createdAt: string
  updatedAt: string
}

export interface AttendanceQueryParams {
  page?: number
  pageSize?: number
  studentId?: string
  studentName?: string
  courseId?: string
  courseName?: string
  date?: string
  status?: 'present' | 'absent' | 'late' | 'excused'
}

// 分页类型
export interface Pagination {
  currentPage: number
  pageSize: number
  total: number
}

// API 响应类型
export interface ApiResponse<T = any> {
  code: number
  message: string
  data: T
}

export interface PaginatedResponse<T = any> {
  data: T[]
  page: number
  pageSize: number
  total: number
}
```

## 4. 状态持久化方案

### 4.1 持久化配置

使用 `pinia-plugin-persistedstate` 插件实现状态持久化，主要持久化用户相关状态：

```typescript
// store/index.ts
import { createPinia } from 'pinia'
import piniaPluginPersistedstate from 'pinia-plugin-persistedstate'

const pinia = createPinia()

pinia.use(piniaPluginPersistedstate({
  key: 'student-management-system',
  storage: localStorage,
  paths: ['user.token', 'user.userInfo']
}))

export default pinia
```

### 4.2 模块级持久化

对于需要持久化的模块，可以在模块定义时配置：

```typescript
// store/modules/user.ts
export const useUserStore = defineStore('user', () => {
  // ...
}, {
  persist: {
    key: 'user',
    storage: localStorage,
    paths: ['token', 'userInfo']
  }
})
```

## 5. 状态管理最佳实践

### 5.1 基本原则

1. **单一数据源**：应用的状态应该集中管理，避免分散的状态
2. **状态不可变**：状态更新应该通过 Actions 进行，避免直接修改状态
3. **模块化**：按功能模块划分状态，提高代码可维护性
4. **类型安全**：使用 TypeScript 为状态添加类型定义
5. **异步操作**：异步操作应该放在 Actions 中处理

### 5.2 使用建议

1. **组件中使用**：
   ```typescript
   import { useUserStore } from '@/store/modules/user'
   
   const userStore = useUserStore()
   
   // 获取状态
   const isAuthenticated = userStore.isAuthenticated
   
   // 调用 Action
   await userStore.login(username, password)
   ```

2. **组合式 API 中使用**：
   ```typescript
   import { computed } from 'vue'
   import { useUserStore } from '@/store/modules/user'
   
   const userStore = useUserStore()
   const username = computed(() => userStore.username)
   ```

3. **异步操作处理**：
   ```typescript
   // 组件中
   const handleLogin = async () => {
     try {
       await userStore.login(username.value, password.value)
       // 登录成功处理
     } catch (error) {
       // 错误处理
     }
   }
   ```

4. **状态重置**：
   ```typescript
   // 退出登录时重置状态
   const handleLogout = async () => {
     await userStore.logout()
     // 其他清理操作
   }
   ```

### 5.3 性能优化

1. **按需获取**：只获取当前页面需要的状态
2. **缓存策略**：对于不经常变化的数据，可以添加缓存
3. **防抖节流**：对于频繁触发的操作，使用防抖或节流
4. **批量更新**：对于多个状态的更新，使用批量操作
5. **计算属性**：使用 Getters 缓存派生状态

## 6. 状态管理的调试

### 6.1 开发工具

使用 Vue DevTools 进行状态管理调试，可以：

1. 查看当前状态
2. 追踪状态变化
3. 调试 Actions
4. 时间旅行（查看状态历史）

### 6.2 日志记录

可以添加日志插件，记录状态变化：

```typescript
// store/index.ts
pinia.use(({ store }) => {
  store.$subscribe((mutation, state) => {
    console.log(`[${store.$id}] mutation:`, mutation)
    console.log(`[${store.$id}] state:`, state)
  })
})
```

## 7. 总结

本状态管理方案基于 Pinia 实现，具有以下特点：

1. **模块化**：按功能模块划分状态，提高代码可维护性
2. **类型安全**：使用 TypeScript 为状态添加类型定义
3. **异步处理**：在 Actions 中处理异步操作
4. **状态持久化**：配置关键状态的持久化存储
5. **计算派生状态**：使用 Getters 处理派生状态
6. **性能优化**：通过按需获取、缓存等策略优化性能
7. **调试友好**：支持 Vue DevTools 调试和日志记录

通过这套状态管理方案，可以实现：

- 全局状态的集中管理
- 组件间的高效通信
- 异步操作的统一处理
- 状态变化的可追踪性
- 应用状态的持久化

为学生管理系统提供一个稳定、高效、可维护的状态管理基础。