# 学生管理系统路由设计

## 1. 路由结构

### 1.1 整体结构

采用 Vue Router 4 实现路由管理，按功能模块划分路由，支持嵌套路由和动态路由。路由结构如下：

```
router/
├── index.ts              # 路由配置入口
├── routes.ts             # 路由定义
├── guards.ts             # 路由守卫
└── utils.ts              # 路由工具函数
```

### 1.2 路由模块划分

| 模块 | 路径 | 组件 | 权限要求 |
| :--- | :--- | :--- | :--- |
| 登录 | /login | LoginView | 无 |
| 仪表盘 | /dashboard | DashboardView | 所有角色 |
| 学生管理 | /student | StudentView | 管理员/教师 |
| 学生详情 | /student/:id | StudentDetailView | 管理员/教师 |
| 教师管理 | /teacher | TeacherView | 管理员 |
| 教师详情 | /teacher/:id | TeacherDetailView | 管理员 |
| 课程管理 | /course | CourseView | 管理员/教师 |
| 课程详情 | /course/:id | CourseDetailView | 管理员/教师 |
| 成绩管理 | /grade | GradeView | 管理员/教师 |
| 成绩详情 | /grade/:id | GradeDetailView | 管理员/教师 |
| 考勤管理 | /attendance | AttendanceView | 管理员/教师 |
| 考勤详情 | /attendance/:id | AttendanceDetailView | 管理员/教师 |
| 系统设置 | /system | SystemView | 管理员 |
| 用户管理 | /system/user | UserView | 管理员 |
| 角色管理 | /system/role | RoleView | 管理员 |
| 菜单管理 | /system/menu | MenuView | 管理员 |
| 404 | /:pathMatch(.*)* | NotFoundView | 无 |

## 2. 路由配置

### 2.1 路由定义 (routes.ts)

```typescript
import type { RouteRecordRaw } from 'vue-router'

// 路由定义
export const routes: Array<RouteRecordRaw> = [
  {
    path: '/',
    redirect: '/dashboard'
  },
  {
    path: '/login',
    name: 'Login',
    component: () => import('@/views/login/Login.vue'),
    meta: {
      title: '登录',
      requiresAuth: false,
      layout: 'blank'
    }
  },
  {
    path: '/dashboard',
    name: 'Dashboard',
    component: () => import('@/views/dashboard/Dashboard.vue'),
    meta: {
      title: '仪表盘',
      requiresAuth: true,
      roles: ['admin', 'teacher', 'student'],
      icon: 'Dashboard'
    }
  },
  {
    path: '/student',
    name: 'Student',
    component: () => import('@/views/student/Student.vue'),
    meta: {
      title: '学生管理',
      requiresAuth: true,
      roles: ['admin', 'teacher'],
      icon: 'User'
    },
    children: [
      {
        path: 'add',
        name: 'StudentAdd',
        component: () => import('@/views/student/StudentForm.vue'),
        meta: {
          title: '添加学生',
          requiresAuth: true,
          roles: ['admin', 'teacher']
        }
      },
      {
        path: ':id',
        name: 'StudentDetail',
        component: () => import('@/views/student/StudentDetail.vue'),
        meta: {
          title: '学生详情',
          requiresAuth: true,
          roles: ['admin', 'teacher']
        }
      },
      {
        path: ':id/edit',
        name: 'StudentEdit',
        component: () => import('@/views/student/StudentForm.vue'),
        meta: {
          title: '编辑学生',
          requiresAuth: true,
          roles: ['admin', 'teacher']
        }
      }
    ]
  },
  {
    path: '/teacher',
    name: 'Teacher',
    component: () => import('@/views/teacher/Teacher.vue'),
    meta: {
      title: '教师管理',
      requiresAuth: true,
      roles: ['admin'],
      icon: 'Avatar'
    },
    children: [
      {
        path: 'add',
        name: 'TeacherAdd',
        component: () => import('@/views/teacher/TeacherForm.vue'),
        meta: {
          title: '添加教师',
          requiresAuth: true,
          roles: ['admin']
        }
      },
      {
        path: ':id',
        name: 'TeacherDetail',
        component: () => import('@/views/teacher/TeacherDetail.vue'),
        meta: {
          title: '教师详情',
          requiresAuth: true,
          roles: ['admin']
        }
      },
      {
        path: ':id/edit',
        name: 'TeacherEdit',
        component: () => import('@/views/teacher/TeacherForm.vue'),
        meta: {
          title: '编辑教师',
          requiresAuth: true,
          roles: ['admin']
        }
      }
    ]
  },
  {
    path: '/course',
    name: 'Course',
    component: () => import('@/views/course/Course.vue'),
    meta: {
      title: '课程管理',
      requiresAuth: true,
      roles: ['admin', 'teacher'],
      icon: 'Document'
    },
    children: [
      {
        path: 'add',
        name: 'CourseAdd',
        component: () => import('@/views/course/CourseForm.vue'),
        meta: {
          title: '添加课程',
          requiresAuth: true,
          roles: ['admin', 'teacher']
        }
      },
      {
        path: ':id',
        name: 'CourseDetail',
        component: () => import('@/views/course/CourseDetail.vue'),
        meta: {
          title: '课程详情',
          requiresAuth: true,
          roles: ['admin', 'teacher']
        }
      },
      {
        path: ':id/edit',
        name: 'CourseEdit',
        component: () => import('@/views/course/CourseForm.vue'),
        meta: {
          title: '编辑课程',
          requiresAuth: true,
          roles: ['admin', 'teacher']
        }
      }
    ]
  },
  {
    path: '/grade',
    name: 'Grade',
    component: () => import('@/views/grade/Grade.vue'),
    meta: {
      title: '成绩管理',
      requiresAuth: true,
      roles: ['admin', 'teacher'],
      icon: 'DataAnalysis'
    },
    children: [
      {
        path: 'add',
        name: 'GradeAdd',
        component: () => import('@/views/grade/GradeForm.vue'),
        meta: {
          title: '添加成绩',
          requiresAuth: true,
          roles: ['admin', 'teacher']
        }
      },
      {
        path: ':id',
        name: 'GradeDetail',
        component: () => import('@/views/grade/GradeDetail.vue'),
        meta: {
          title: '成绩详情',
          requiresAuth: true,
          roles: ['admin', 'teacher']
        }
      },
      {
        path: ':id/edit',
        name: 'GradeEdit',
        component: () => import('@/views/grade/GradeForm.vue'),
        meta: {
          title: '编辑成绩',
          requiresAuth: true,
          roles: ['admin', 'teacher']
        }
      },
      {
        path: 'statistics',
        name: 'GradeStatistics',
        component: () => import('@/views/grade/GradeStatistics.vue'),
        meta: {
          title: '成绩统计',
          requiresAuth: true,
          roles: ['admin', 'teacher']
        }
      }
    ]
  },
  {
    path: '/attendance',
    name: 'Attendance',
    component: () => import('@/views/attendance/Attendance.vue'),
    meta: {
      title: '考勤管理',
      requiresAuth: true,
      roles: ['admin', 'teacher'],
      icon: 'Check'
    },
    children: [
      {
        path: 'add',
        name: 'AttendanceAdd',
        component: () => import('@/views/attendance/AttendanceForm.vue'),
        meta: {
          title: '添加考勤',
          requiresAuth: true,
          roles: ['admin', 'teacher']
        }
      },
      {
        path: ':id',
        name: 'AttendanceDetail',
        component: () => import('@/views/attendance/AttendanceDetail.vue'),
        meta: {
          title: '考勤详情',
          requiresAuth: true,
          roles: ['admin', 'teacher']
        }
      },
      {
        path: ':id/edit',
        name: 'AttendanceEdit',
        component: () => import('@/views/attendance/AttendanceForm.vue'),
        meta: {
          title: '编辑考勤',
          requiresAuth: true,
          roles: ['admin', 'teacher']
        }
      }
    ]
  },
  {
    path: '/system',
    name: 'System',
    component: () => import('@/views/system/System.vue'),
    meta: {
      title: '系统设置',
      requiresAuth: true,
      roles: ['admin'],
      icon: 'Setting'
    },
    children: [
      {
        path: 'user',
        name: 'SystemUser',
        component: () => import('@/views/system/User.vue'),
        meta: {
          title: '用户管理',
          requiresAuth: true,
          roles: ['admin']
        }
      },
      {
        path: 'role',
        name: 'SystemRole',
        component: () => import('@/views/system/Role.vue'),
        meta: {
          title: '角色管理',
          requiresAuth: true,
          roles: ['admin']
        }
      },
      {
        path: 'menu',
        name: 'SystemMenu',
        component: () => import('@/views/system/Menu.vue'),
        meta: {
          title: '菜单管理',
          requiresAuth: true,
          roles: ['admin']
        }
      },
      {
        path: 'config',
        name: 'SystemConfig',
        component: () => import('@/views/system/Config.vue'),
        meta: {
          title: '系统配置',
          requiresAuth: true,
          roles: ['admin']
        }
      }
    ]
  },
  {
    path: '/:pathMatch(.*)*',
    name: 'NotFound',
    component: () => import('@/views/error/NotFound.vue'),
    meta: {
      title: '404',
      requiresAuth: false,
      layout: 'blank'
    }
  }
]
```

### 2.2 路由配置入口 (index.ts)

```typescript
import { createRouter, createWebHistory } from 'vue-router'
import { routes } from './routes'
import { setupGuards } from './guards'

// 创建路由实例
const router = createRouter({
  history: createWebHistory(),
  routes,
  scrollBehavior(to, from, savedPosition) {
    if (savedPosition) {
      return savedPosition
    } else {
      return { top: 0 }
    }
  }
})

// 设置路由守卫
setupGuards(router)

export default router
```

## 3. 路由守卫

### 3.1 守卫配置 (guards.ts)

```typescript
import type { Router } from 'vue-router'
import { useUserStore } from '@/store/modules/user'

// 路由守卫配置
export function setupGuards(router: Router) {
  // 全局前置守卫
  router.beforeEach((to, from, next) => {
    // 设置页面标题
    document.title = `${to.meta.title || '学生管理系统'} - 学生管理系统`

    // 不需要认证的路由
    if (!to.meta.requiresAuth) {
      next()
      return
    }

    // 检查是否登录
    const userStore = useUserStore()
    const isAuthenticated = userStore.isAuthenticated

    if (!isAuthenticated) {
      // 未登录，跳转到登录页
      next({
        path: '/login',
        query: { redirect: to.fullPath }
      })
      return
    }

    // 检查权限
    const requiredRoles = to.meta.roles as string[]
    if (requiredRoles && requiredRoles.length > 0) {
      const userRole = userStore.userRole
      const hasPermission = requiredRoles.includes(userRole)

      if (!hasPermission) {
        // 无权限，跳转到403页面
        next({
          path: '/403'
        })
        return
      }
    }

    // 有权限，继续导航
    next()
  })

  // 全局后置守卫
  router.afterEach((to, from) => {
    // 可以在这里添加页面访问日志
    console.log(`Navigate from ${from.fullPath} to ${to.fullPath}`)
  })

  // 全局解析守卫
  router.beforeResolve((to, from, next) => {
    // 可以在这里处理异步组件的加载
    next()
  })
}
```

### 3.2 权限控制

权限控制基于角色进行，通过路由元信息中的 `roles` 属性定义允许访问的角色。系统支持以下角色：

- **admin**：管理员，拥有所有权限
- **teacher**：教师，拥有部分管理权限
- **student**：学生，仅拥有查看权限

权限控制流程：

1. 检查用户是否登录
2. 检查用户角色是否在路由允许的角色列表中
3. 如果无权限，跳转到403页面

## 4. 路由工具函数

### 4.1 路由工具 (utils.ts)

```typescript
import type { RouteRecordRaw } from 'vue-router'
import { useRouter, useRoute } from 'vue-router'
import { useUserStore } from '@/store/modules/user'

// 获取当前路由
export function useCurrentRoute() {
  const route = useRoute()
  return route
}

// 获取路由实例
export function useAppRouter() {
  const router = useRouter()
  return router
}

// 导航到指定路由
export function navigateTo(path: string, query?: Record<string, any>) {
  const router = useRouter()
  router.push({ path, query })
}

// 替换当前路由
export function replaceRoute(path: string, query?: Record<string, any>) {
  const router = useRouter()
  router.replace({ path, query })
}

// 返回到上一页
export function goBack() {
  const router = useRouter()
  router.back()
}

// 获取路由参数
export function getRouteParam(key: string) {
  const route = useRoute()
  return route.params[key]
}

// 获取路由查询参数
export function getRouteQuery(key: string) {
  const route = useRoute()
  return route.query[key]
}

// 生成面包屑数据
export function generateBreadcrumb(route: any) {
  const breadcrumb = []
  let currentRoute = route

  while (currentRoute) {
    breadcrumb.unshift({
      name: currentRoute.meta.title,
      path: currentRoute.path
    })
    currentRoute = currentRoute.parent
  }

  return breadcrumb
}

// 根据角色过滤路由
export function filterRoutesByRole(routes: RouteRecordRaw[], role: string): RouteRecordRaw[] {
  return routes.filter(route => {
    // 检查路由是否有权限要求
    if (!route.meta?.roles || route.meta.roles.includes(role)) {
      // 递归过滤子路由
      if (route.children && route.children.length > 0) {
        route.children = filterRoutesByRole(route.children, role)
      }
      return true
    }
    return false
  })
}

// 获取当前用户可访问的路由
export function getAccessibleRoutes() {
  const userStore = useUserStore()
  const role = userStore.userRole
  const routes = require('./routes').routes
  return filterRoutesByRole(routes, role)
}

// 检查路由是否可访问
export function isRouteAccessible(routeName: string): boolean {
  const accessibleRoutes = getAccessibleRoutes()
  
  function checkRoute(routes: RouteRecordRaw[]): boolean {
    for (const route of routes) {
      if (route.name === routeName) {
        return true
      }
      if (route.children && route.children.length > 0) {
        if (checkRoute(route.children)) {
          return true
        }
      }
    }
    return false
  }

  return checkRoute(accessibleRoutes)
}
```

## 5. 路由懒加载

### 5.1 动态导入

使用动态导入实现路由懒加载，减少初始包体积：

```typescript
// 路由组件使用动态导入
component: () => import('@/views/dashboard/Dashboard.vue')
```

### 5.2 代码分割

通过 Vite 的代码分割功能，将不同路由的组件分割到不同的 chunks 中：

```typescript
// vite.config.ts
import { defineConfig } from 'vite'

export default defineConfig({
  build: {
    rollupOptions: {
      output: {
        manualChunks: {
          vendor: ['vue', 'vue-router', 'pinia'],
          element: ['element-plus'],
          echarts: ['echarts'],
          dashboard: ['@/views/dashboard'],
          student: ['@/views/student'],
          teacher: ['@/views/teacher'],
          course: ['@/views/course'],
          grade: ['@/views/grade'],
          attendance: ['@/views/attendance'],
          system: ['@/views/system']
        }
      }
    }
  }
})
```

## 6. 路由元信息

路由元信息用于存储路由相关的额外信息，包括：

| 字段 | 类型 | 说明 |
| :--- | :--- | :--- |
| title | string | 页面标题 |
| requiresAuth | boolean | 是否需要认证 |
| roles | string[] | 允许访问的角色 |
| icon | string | 菜单图标 |
| layout | string | 布局类型 |

示例：

```typescript
meta: {
  title: '仪表盘',
  requiresAuth: true,
  roles: ['admin', 'teacher', 'student'],
  icon: 'Dashboard'
}
```

## 7. 嵌套路由

使用嵌套路由实现复杂页面结构，例如系统设置模块：

```typescript
{
  path: '/system',
  name: 'System',
  component: () => import('@/views/system/System.vue'),
  meta: {
    title: '系统设置',
    requiresAuth: true,
    roles: ['admin'],
    icon: 'Setting'
  },
  children: [
    {
      path: 'user',
      name: 'SystemUser',
      component: () => import('@/views/system/User.vue'),
      meta: {
        title: '用户管理',
        requiresAuth: true,
        roles: ['admin']
      }
    },
    // 其他子路由...
  ]
}
```

## 8. 动态路由

使用动态路由参数实现详情页：

```typescript
{
  path: ':id',
  name: 'StudentDetail',
  component: () => import('@/views/student/StudentDetail.vue'),
  meta: {
    title: '学生详情',
    requiresAuth: true,
    roles: ['admin', 'teacher']
  }
}
```

## 9. 404 和 403 页面

### 9.1 404 页面

当访问不存在的路由时，跳转到 404 页面：

```typescript
{
  path: '/:pathMatch(.*)*',
  name: 'NotFound',
  component: () => import('@/views/error/NotFound.vue'),
  meta: {
    title: '404',
    requiresAuth: false,
    layout: 'blank'
  }
}
```

### 9.2 403 页面

当用户无权限访问某个路由时，跳转到 403 页面：

```typescript
{
  path: '/403',
  name: 'Forbidden',
  component: () => import('@/views/error/Forbidden.vue'),
  meta: {
    title: '403',
    requiresAuth: false,
    layout: 'blank'
  }
}
```

## 10. 路由转场动画

使用 Vue 的 `<transition>` 组件实现路由转场动画：

### 10.1 路由动画组件

```vue
<template>
  <router-view v-slot="{ Component }">
    <transition name="fade" mode="out-in">
      <component :is="Component" />
    </transition>
  </router-view>
</template>

<style lang="scss">
.fade-enter-active,
.fade-leave-active {
  transition: opacity 0.3s ease;
}

.fade-enter-from,
.fade-leave-to {
  opacity: 0;
}
</style>
```

### 10.2 不同路由使用不同动画

```vue
<template>
  <router-view v-slot="{ Component, route }">
    <transition :name="getTransitionName(route)" mode="out-in">
      <component :is="Component" />
    </transition>
  </router-view>
</template>

<script setup lang="ts">
import { computed } from 'vue'
import type { RouteLocationNormalized } from 'vue-router'

// 根据路由路径选择不同的动画
function getTransitionName(route: RouteLocationNormalized): string {
  const transitionMap: Record<string, string> = {
    '/dashboard': 'fade',
    '/student': 'slide',
    '/teacher': 'slide',
    '/course': 'slide',
    '/grade': 'slide',
    '/attendance': 'slide',
    '/system': 'zoom'
  }
  
  return transitionMap[route.path.split('/')[1]] || 'fade'
}
</script>

<style lang="scss">
/* 淡入淡出 */
.fade-enter-active,
.fade-leave-active {
  transition: opacity 0.3s ease;
}

.fade-enter-from,
.fade-leave-to {
  opacity: 0;
}

/* 滑动 */
.slide-enter-active,
.slide-leave-active {
  transition: all 0.3s ease;
}

.slide-enter-from {
  transform: translateX(30px);
  opacity: 0;
}

.slide-leave-to {
  transform: translateX(-30px);
  opacity: 0;
}

/* 缩放 */
.zoom-enter-active,
.zoom-leave-active {
  transition: all 0.3s ease;
}

.zoom-enter-from {
  transform: scale(0.9);
  opacity: 0;
}

.zoom-leave-to {
  transform: scale(1.1);
  opacity: 0;
}
</style>
```

## 11. 路由使用示例

### 11.1 导航到指定路由

```typescript
import { navigateTo } from '@/router/utils'

// 导航到学生管理页面
navigateTo('/student')

// 导航到学生详情页
navigateTo(`/student/${studentId}`)

// 带查询参数导航
navigateTo('/grade', { semester: '2023-2024-1' })
```

### 11.2 获取路由参数

```typescript
import { getRouteParam, getRouteQuery } from '@/router/utils'

// 获取路径参数
const studentId = getRouteParam('id')

// 获取查询参数
const semester = getRouteQuery('semester')
```

### 11.3 检查权限

```typescript
import { isRouteAccessible } from '@/router/utils'

// 检查是否可以访问学生管理页面
const canAccessStudent = isRouteAccessible('Student')

// 根据权限显示/隐藏按钮
if (canAccessStudent) {
  // 显示学生管理按钮
}
```

## 12. 性能优化

### 12.1 路由懒加载

使用动态导入实现路由懒加载，减少初始加载时间。

### 12.2 代码分割

通过 Vite 的代码分割功能，将不同路由的组件分割到不同的 chunks 中。

### 12.3 路由缓存

使用 `<keep-alive>` 缓存路由组件，减少重复渲染：

```vue
<template>
  <keep-alive :include="cachedRoutes">
    <router-view />
  </keep-alive>
</template>

<script setup lang="ts">
import { ref } from 'vue'

// 需要缓存的路由组件
const cachedRoutes = ref(['Dashboard', 'Student', 'Course'])
</script>
```

### 12.4 预加载

对于频繁访问的路由，可以使用预加载：

```typescript
// 预加载仪表盘组件
const preloadDashboard = () => import('@/views/dashboard/Dashboard.vue')

// 在合适的时机调用
preloadDashboard()
```

## 13. 总结

本路由设计方案基于 Vue Router 4 实现，具有以下特点：

1. **模块化**：按功能模块划分路由，结构清晰
2. **权限控制**：基于角色的权限控制，确保安全访问
3. **懒加载**：使用动态导入实现路由懒加载，减少初始包体积
4. **代码分割**：通过 Vite 的代码分割功能，优化加载性能
5. **路由守卫**：使用路由守卫实现权限控制和页面标题设置
6. **工具函数**：提供丰富的路由工具函数，简化路由操作
7. **转场动画**：支持路由转场动画，提升用户体验
8. **错误处理**：完善的 404 和 403 页面处理
9. **性能优化**：通过缓存、预加载等方式优化性能

通过这套路由设计方案，可以实现：

- 清晰的路由结构
- 安全的权限控制
- 优秀的性能表现
- 良好的用户体验
- 便捷的路由操作

为学生管理系统提供一个稳定、高效、可维护的路由管理基础。