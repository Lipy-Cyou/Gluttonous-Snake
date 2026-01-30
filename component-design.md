# 学生管理系统组件体系设计

## 1. 组件分类

### 1.1 布局组件

| 组件名称 | 路径 | 功能描述 |
| :--- | :--- | :--- |
| `AppLayout` | `src/components/layout/AppLayout.vue` | 应用主布局，包含侧边栏和顶部导航 |
| `Sidebar` | `src/components/layout/Sidebar.vue` | 侧边栏组件，包含导航菜单 |
| `TopBar` | `src/components/layout/TopBar.vue` | 顶部导航栏，包含用户信息和操作 |
| `PageContainer` | `src/components/layout/PageContainer.vue` | 页面容器，包含页面标题和内容区域 |

### 1.2 通用组件

| 组件名称 | 路径 | 功能描述 |
| :--- | :--- | :--- |
| `BaseButton` | `src/components/common/BaseButton.vue` | 基础按钮组件 |
| `BaseInput` | `src/components/common/BaseInput.vue` | 基础输入框组件 |
| `BaseSelect` | `src/components/common/BaseSelect.vue` | 基础选择器组件 |
| `BaseTable` | `src/components/common/BaseTable.vue` | 基础表格组件 |
| `BaseForm` | `src/components/common/BaseForm.vue` | 基础表单组件 |
| `BaseDialog` | `src/components/common/BaseDialog.vue` | 基础对话框组件 |
| `BasePagination` | `src/components/common/BasePagination.vue` | 基础分页组件 |
| `BaseLoading` | `src/components/common/BaseLoading.vue` | 基础加载组件 |
| `BaseMessage` | `src/components/common/BaseMessage.vue` | 基础消息提示组件 |
| `BaseConfirm` | `src/components/common/BaseConfirm.vue` | 基础确认对话框组件 |

### 1.3 业务组件

| 组件名称 | 路径 | 功能描述 |
| :--- | :--- | :--- |
| `StudentCard` | `src/components/business/StudentCard.vue` | 学生信息卡片组件 |
| `StudentForm` | `src/components/business/StudentForm.vue` | 学生信息表单组件 |
| `TeacherCard` | `src/components/business/TeacherCard.vue` | 教师信息卡片组件 |
| `TeacherForm` | `src/components/business/TeacherForm.vue` | 教师信息表单组件 |
| `CourseCard` | `src/components/business/CourseCard.vue` | 课程信息卡片组件 |
| `CourseForm` | `src/components/business/CourseForm.vue` | 课程信息表单组件 |
| `GradeTable` | `src/components/business/GradeTable.vue` | 成绩表格组件 |
| `AttendanceTable` | `src/components/business/AttendanceTable.vue` | 考勤表格组件 |
| `DashboardStats` | `src/components/business/DashboardStats.vue` | 仪表盘统计组件 |
| `ChartComponent` | `src/components/business/ChartComponent.vue` | 图表组件 |

## 2. 组件设计详情

### 2.1 布局组件

#### 2.1.1 AppLayout

```vue
<template>
  <div class="app-layout">
    <!-- 侧边栏 -->
    <Sidebar 
      :menu-list="menuList" 
      :current-path="currentPath"
      @menu-click="handleMenuClick"
    />
    
    <!-- 主内容区 -->
    <div class="main-container">
      <!-- 顶部导航栏 -->
      <TopBar 
        :user-info="userInfo"
        @logout="handleLogout"
      />
      
      <!-- 页面内容 -->
      <PageContainer>
        <slot></slot>
      </PageContainer>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, computed } from 'vue'
import { useRoute } from 'vue-router'
import Sidebar from './Sidebar.vue'
import TopBar from './TopBar.vue'
import PageContainer from './PageContainer.vue'

// Props
const props = defineProps<{
  menuList?: Array<{
    id: string
    name: string
    path: string
    icon?: string
    children?: Array<{
      id: string
      name: string
      path: string
    }>
  }>
}>()

// Emits
const emit = defineEmits<{
  (e: 'menu-click', path: string): void
  (e: 'logout'): void
}>()

// 路由
const route = useRoute()
const currentPath = computed(() => route.path)

// 用户信息（从 store 获取）
const userInfo = ref({
  name: '管理员',
  avatar: '',
  role: 'admin'
})

// 处理菜单点击
const handleMenuClick = (path: string) => {
  emit('menu-click', path)
}

// 处理登出
const handleLogout = () => {
  emit('logout')
}
</script>

<style lang="scss" scoped>
.app-layout {
  display: flex;
  height: 100vh;
  overflow: hidden;
  
  .main-container {
    flex: 1;
    display: flex;
    flex-direction: column;
    overflow: hidden;
  }
}
</style>
```

#### 2.1.2 Sidebar

```vue
<template>
  <div class="sidebar">
    <div class="sidebar-header">
      <h2 class="sidebar-title">学生管理系统</h2>
    </div>
    
    <div class="sidebar-menu">
      <el-menu
        :default-active="currentPath"
        class="el-menu-vertical-demo"
        @select="handleMenuSelect"
      >
        <template v-for="menu in menuList" :key="menu.id">
          <!-- 有子菜单的菜单项 -->
          <el-sub-menu v-if="menu.children && menu.children.length > 0" :index="menu.path">
            <template #title>
              <el-icon v-if="menu.icon"><component :is="menu.icon" /></el-icon>
              <span>{{ menu.name }}</span>
            </template>
            
            <el-menu-item 
              v-for="child in menu.children" 
              :key="child.id" 
              :index="child.path"
            >
              {{ child.name }}
            </el-menu-item>
          </el-sub-menu>
          
          <!-- 无子菜单的菜单项 -->
          <el-menu-item v-else :index="menu.path">
            <el-icon v-if="menu.icon"><component :is="menu.icon" /></el-icon>
            <span>{{ menu.name }}</span>
          </el-menu-item>
        </template>
      </el-menu>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref } from 'vue'

// Props
const props = defineProps<{
  menuList: Array<{
    id: string
    name: string
    path: string
    icon?: string
    children?: Array<{
      id: string
      name: string
      path: string
    }>
  }>
  currentPath: string
}>()

// Emits
const emit = defineEmits<{
  (e: 'menu-click', path: string): void
}>()

// 处理菜单选择
const handleMenuSelect = (index: string) => {
  emit('menu-click', index)
}
</script>

<style lang="scss" scoped>
.sidebar {
  width: 240px;
  height: 100vh;
  background-color: #001529;
  color: #fff;
  display: flex;
  flex-direction: column;
  transition: width 0.3s;
  
  &.collapsed {
    width: 64px;
    
    .sidebar-title {
      font-size: 0;
    }
    
    .el-sub-menu__title span,
    .el-menu-item span {
      display: none;
    }
  }
  
  .sidebar-header {
    height: 64px;
    display: flex;
    align-items: center;
    padding: 0 20px;
    border-bottom: 1px solid rgba(255, 255, 255, 0.1);
  }
  
  .sidebar-title {
    font-size: 18px;
    font-weight: 600;
  }
  
  .sidebar-menu {
    flex: 1;
    overflow-y: auto;
    padding: 20px 0;
    
    .el-menu {
      background-color: transparent;
      border-right: none;
      
      .el-menu-item,
      .el-sub-menu__title {
        color: rgba(255, 255, 255, 0.7);
        height: 48px;
        line-height: 48px;
        margin: 0 10px;
        border-radius: 4px;
        
        &:hover {
          background-color: rgba(255, 255, 255, 0.1);
        }
        
        .el-icon {
          color: rgba(255, 255, 255, 0.7);
        }
      }
      
      .el-menu-item.is-active {
        background-color: #1890ff;
        color: #fff;
        
        .el-icon {
          color: #fff;
        }
      }
      
      .el-sub-menu {
        .el-menu {
          background-color: rgba(0, 0, 0, 0.3);
          
          .el-menu-item {
            margin: 0;
            padding-left: 40px !important;
          }
        }
      }
    }
  }
}
</style>
```

#### 2.1.3 TopBar

```vue
<template>
  <div class="top-bar">
    <!-- 左侧 -->
    <div class="top-bar-left">
      <el-button 
        type="text" 
        icon="Menu" 
        @click="handleToggleSidebar"
        class="sidebar-toggle"
      />
      <div class="breadcrumb" v-if="breadcrumb">
        <el-breadcrumb separator="/">
          <el-breadcrumb-item 
            v-for="item in breadcrumb" 
            :key="item.path"
            :to="item.path"
          >
            {{ item.name }}
          </el-breadcrumb-item>
        </el-breadcrumb>
      </div>
    </div>
    
    <!-- 右侧 -->
    <div class="top-bar-right">
      <!-- 通知 -->
      <el-dropdown trigger="click" @command="handleNotificationClick">
        <el-button type="text" icon="Bell">
          <el-badge :value="notificationCount" class="notification-badge" />
        </el-button>
        <template #dropdown>
          <el-dropdown-menu>
            <el-dropdown-item 
              v-for="notification in notifications" 
              :key="notification.id"
              :command="notification.id"
            >
              <div class="notification-item">
                <div class="notification-title">{{ notification.title }}</div>
                <div class="notification-time">{{ notification.time }}</div>
              </div>
            </el-dropdown-item>
          </el-dropdown-menu>
        </template>
      </el-dropdown>
      
      <!-- 用户信息 -->
      <el-dropdown trigger="click" @command="handleUserMenuClick">
        <div class="user-info">
          <el-avatar :size="32" :src="userInfo.avatar || defaultAvatar" />
          <span class="user-name">{{ userInfo.name }}</span>
          <el-icon class="el-icon--right"><ArrowDown /></el-icon>
        </div>
        <template #dropdown>
          <el-dropdown-menu>
            <el-dropdown-item command="profile">个人中心</el-dropdown-item>
            <el-dropdown-item command="settings">设置</el-dropdown-item>
            <el-dropdown-item divided command="logout">退出登录</el-dropdown-item>
          </el-dropdown-menu>
        </template>
      </el-dropdown>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref } from 'vue'
import { ArrowDown } from '@element-plus/icons-vue'

// Props
const props = defineProps<{
  userInfo: {
    name: string
    avatar?: string
    role: string
  }
  breadcrumb?: Array<{
    name: string
    path: string
  }>
}>()

// Emits
const emit = defineEmits<{
  (e: 'toggle-sidebar'): void
  (e: 'logout'): void
  (e: 'profile'): void
  (e: 'settings'): void
}>()

// 默认头像
const defaultAvatar = 'https://cube.elemecdn.com/3/7c/3ea6beec64369c2642b92c6726f1epng.png'

// 通知数据
const notificationCount = ref(3)
const notifications = ref([
  { id: 1, title: '新的学生注册', time: '10分钟前' },
  { id: 2, title: '教师请假申请', time: '30分钟前' },
  { id: 3, title: '系统更新提醒', time: '1小时前' }
])

// 处理切换侧边栏
const handleToggleSidebar = () => {
  emit('toggle-sidebar')
}

// 处理通知点击
const handleNotificationClick = (command: string) => {
  console.log('Notification clicked:', command)
}

// 处理用户菜单点击
const handleUserMenuClick = (command: string) => {
  switch (command) {
    case 'profile':
      emit('profile')
      break
    case 'settings':
      emit('settings')
      break
    case 'logout':
      emit('logout')
      break
  }
}
</script>

<style lang="scss" scoped>
.top-bar {
  height: 64px;
  background-color: #fff;
  border-bottom: 1px solid #e8e8e8;
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 0 20px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.09);
  
  .top-bar-left {
    display: flex;
    align-items: center;
    gap: 20px;
    
    .sidebar-toggle {
      font-size: 18px;
      color: #666;
    }
    
    .breadcrumb {
      font-size: 14px;
    }
  }
  
  .top-bar-right {
    display: flex;
    align-items: center;
    gap: 20px;
    
    .notification-badge {
      transform: translate(-50%, -50%);
    }
    
    .user-info {
      display: flex;
      align-items: center;
      gap: 8px;
      cursor: pointer;
      
      .user-name {
        font-size: 14px;
        color: #333;
      }
    }
  }
}
</style>
```

#### 2.1.4 PageContainer

```vue
<template>
  <div class="page-container">
    <!-- 页面标题 -->
    <div class="page-header" v-if="showHeader">
      <h1 class="page-title">{{ title }}</h1>
      <div class="page-actions" v-if="$slots.actions">
        <slot name="actions"></slot>
      </div>
    </div>
    
    <!-- 页面内容 -->
    <div class="page-content">
      <slot></slot>
    </div>
  </div>
</template>

<script setup lang="ts">
// Props
const props = defineProps<{
  title?: string
  showHeader?: boolean
}>()

// 默认值
const { title = '', showHeader = true } = props
</script>

<style lang="scss" scoped>
.page-container {
  flex: 1;
  display: flex;
  flex-direction: column;
  padding: 20px;
  overflow-y: auto;
  background-color: #f5f7fa;
  
  .page-header {
    display: flex;
    justify-content: space-between;
    align-items: center;
    margin-bottom: 20px;
    padding-bottom: 12px;
    border-bottom: 1px solid #e8e8e8;
    
    .page-title {
      font-size: 18px;
      font-weight: 600;
      color: #303133;
      margin: 0;
    }
    
    .page-actions {
      display: flex;
      gap: 10px;
    }
  }
  
  .page-content {
    flex: 1;
    background-color: #fff;
    border-radius: 4px;
    padding: 20px;
    box-shadow: 0 2px 4px rgba(0, 0, 0, 0.05);
  }
}
</style>
```

### 2.2 通用组件

#### 2.2.1 BaseButton

```vue
<template>
  <el-button
    :type="type"
    :size="size"
    :plain="plain"
    :round="round"
    :circle="circle"
    :disabled="disabled"
    :loading="loading"
    :icon="icon"
    @click="handleClick"
    :class="customClass"
  >
    <slot></slot>
  </el-button>
</template>

<script setup lang="ts">
import type { ButtonProps } from 'element-plus'

// Props
const props = defineProps<{
  type?: ButtonProps['type']
  size?: ButtonProps['size']
  plain?: boolean
  round?: boolean
  circle?: boolean
  disabled?: boolean
  loading?: boolean
  icon?: string
  customClass?: string
}>()

// Emits
const emit = defineEmits<{
  (e: 'click', event: MouseEvent): void
}>()

// 处理点击事件
const handleClick = (event: MouseEvent) => {
  emit('click', event)
}
</script>

<style lang="scss" scoped>
/* 可根据需要添加自定义样式 */
</style>
```

#### 2.2.2 BaseTable

```vue
<template>
  <div class="base-table">
    <el-table
      :data="data"
      :height="height"
      :max-height="maxHeight"
      :stripe="stripe"
      :border="border"
      :fit="fit"
      :highlight-current-row="highlightCurrentRow"
      :current-row-key="currentRowKey"
      :row-key="rowKey"
      :empty-text="emptyText"
      @current-change="handleCurrentChange"
      @selection-change="handleSelectionChange"
      @row-click="handleRowClick"
      @row-dblclick="handleRowDblclick"
    >
      <!-- 多选框 -->
      <el-table-column
        v-if="showSelection"
        type="selection"
        width="55"
        :reserve-selection="reserveSelection"
      />
      
      <!-- 序号 -->
      <el-table-column
        v-if="showIndex"
        type="index"
        width="50"
        :label="indexLabel"
        :index="indexMethod"
      />
      
      <!-- 自定义列 -->
      <slot></slot>
      
      <!-- 操作列 -->
      <el-table-column
        v-if="showAction"
        :label="actionLabel"
        :width="actionWidth"
        fixed="right"
      >
        <template #default="scope">
          <slot name="action" :row="scope.row" :index="scope.$index"></slot>
        </template>
      </el-table-column>
    </el-table>
    
    <!-- 分页 -->
    <div class="table-pagination" v-if="showPagination">
      <BasePagination
        :current-page="pagination.currentPage"
        :page-size="pagination.pageSize"
        :total="pagination.total"
        :page-sizes="pagination.pageSizes"
        :layout="pagination.layout"
        @size-change="handleSizeChange"
        @current-change="handleCurrentChange"
      />
    </div>
  </div>
</template>

<script setup lang="ts">
import { computed } from 'vue'
import type { TableProps } from 'element-plus'
import BasePagination from './BasePagination.vue'

// Props
const props = defineProps<{
  data: Array<any>
  height?: string | number
  maxHeight?: string | number
  stripe?: boolean
  border?: boolean
  fit?: boolean
  highlightCurrentRow?: boolean
  currentRowKey?: TableProps['currentRowKey']
  rowKey?: TableProps['rowKey']
  emptyText?: string
  showSelection?: boolean
  reserveSelection?: boolean
  showIndex?: boolean
  indexLabel?: string
  indexMethod?: (index: number) => number
  showAction?: boolean
  actionLabel?: string
  actionWidth?: string | number
  showPagination?: boolean
  pagination?: {
    currentPage: number
    pageSize: number
    total: number
    pageSizes?: number[]
    layout?: string
  }
}>()

// Emits
const emit = defineEmits<{
  (e: 'current-change', currentRow: any, oldCurrentRow: any): void
  (e: 'selection-change', selection: any[]): void
  (e: 'row-click', row: any, column: any, event: any): void
  (e: 'row-dblclick', row: any, column: any, event: any): void
  (e: 'size-change', size: number): void
  (e: 'page-change', current: number): void
}>()

// 默认值
const pagination = computed(() => ({
  currentPage: 1,
  pageSize: 10,
  total: 0,
  pageSizes: [10, 20, 50, 100],
  layout: 'total, sizes, prev, pager, next, jumper',
  ...props.pagination
}))

// 处理当前行变化
const handleCurrentChange = (currentRow: any, oldCurrentRow: any) => {
  emit('current-change', currentRow, oldCurrentRow)
}

// 处理选择变化
const handleSelectionChange = (selection: any[]) => {
  emit('selection-change', selection)
}

// 处理行点击
const handleRowClick = (row: any, column: any, event: any) => {
  emit('row-click', row, column, event)
}

// 处理行双击
const handleRowDblclick = (row: any, column: any, event: any) => {
  emit('row-dblclick', row, column, event)
}

// 处理页码变化
const handleCurrentChange = (current: number) => {
  emit('page-change', current)
}

// 处理每页大小变化
const handleSizeChange = (size: number) => {
  emit('size-change', size)
}
</script>

<style lang="scss" scoped>
.base-table {
  width: 100%;
  
  .table-pagination {
    margin-top: 20px;
    display: flex;
    justify-content: flex-end;
  }
}
</style>
```

### 2.3 业务组件

#### 2.3.1 StudentCard

```vue
<template>
  <el-card class="student-card" :body-style="{ padding: '0' }">
    <div class="student-header" :style="{ backgroundColor: headerColor }">
      <el-avatar :size="60" :src="student.avatar || defaultAvatar" class="student-avatar" />
      <h3 class="student-name">{{ student.name }}</h3>
      <div class="student-id">{{ student.id }}</div>
    </div>
    
    <div class="student-body">
      <div class="student-info">
        <div class="info-item">
          <span class="info-label">性别：</span>
          <span class="info-value">{{ student.gender === 'male' ? '男' : '女' }}</span>
        </div>
        <div class="info-item">
          <span class="info-label">年龄：</span>
          <span class="info-value">{{ student.age }}</span>
        </div>
        <div class="info-item">
          <span class="info-label">班级：</span>
          <span class="info-value">{{ student.className }}</span>
        </div>
        <div class="info-item">
          <span class="info-label">专业：</span>
          <span class="info-value">{{ student.major }}</span>
        </div>
        <div class="info-item">
          <span class="info-label">联系方式：</span>
          <span class="info-value">{{ student.phone }}</span>
        </div>
      </div>
      
      <div class="student-actions">
        <el-button 
          v-for="action in actions" 
          :key="action.key"
          type="text"
          size="small"
          @click="handleAction(action.key, student)"
        >
          {{ action.label }}
        </el-button>
      </div>
    </div>
  </el-card>
</template>

<script setup lang="ts">
// Props
const props = defineProps<{
  student: {
    id: string
    name: string
    gender: 'male' | 'female'
    age: number
    className: string
    major: string
    phone: string
    avatar?: string
  }
  headerColor?: string
  actions?: Array<{
    key: string
    label: string
  }>
}>()

// Emits
const emit = defineEmits<{
  (e: 'action', key: string, student: any): void
}>()

// 默认值
const defaultAvatar = 'https://cube.elemecdn.com/3/7c/3ea6beec64369c2642b92c6726f1epng.png'
const actions = props.actions || [
  { key: 'view', label: '查看' },
  { key: 'edit', label: '编辑' },
  { key: 'delete', label: '删除' }
]

// 处理操作
const handleAction = (key: string, student: any) => {
  emit('action', key, student)
}
</script>

<style lang="scss" scoped>
.student-card {
  width: 100%;
  border-radius: 8px;
  overflow: hidden;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
  transition: all 0.3s;
  
  &:hover {
    transform: translateY(-4px);
    box-shadow: 0 4px 16px 0 rgba(0, 0, 0, 0.15);
  }
  
  .student-header {
    background-color: #1890ff;
    color: #fff;
    padding: 20px;
    text-align: center;
    
    .student-avatar {
      margin-bottom: 12px;
    }
    
    .student-name {
      font-size: 18px;
      font-weight: 600;
      margin: 0 0 4px 0;
    }
    
    .student-id {
      font-size: 14px;
      opacity: 0.8;
    }
  }
  
  .student-body {
    padding: 16px;
    
    .student-info {
      margin-bottom: 16px;
      
      .info-item {
        margin-bottom: 8px;
        
        .info-label {
          font-size: 14px;
          color: #606266;
          margin-right: 8px;
        }
        
        .info-value {
          font-size: 14px;
          color: #303133;
        }
      }
    }
    
    .student-actions {
      border-top: 1px solid #ebeef5;
      padding-top: 12px;
      display: flex;
      justify-content: space-around;
    }
  }
}
</style>
```

#### 2.3.2 DashboardStats

```vue
<template>
  <div class="dashboard-stats">
    <div 
      v-for="stat in stats" 
      :key="stat.key"
      class="stat-card"
      :class="stat.color"
    >
      <div class="stat-icon">
        <el-icon :size="24"><component :is="stat.icon" /></el-icon>
      </div>
      <div class="stat-content">
        <div class="stat-value">{{ stat.value }}</div>
        <div class="stat-label">{{ stat.label }}</div>
      </div>
      <div class="stat-trend" v-if="stat.trend !== undefined">
        <el-icon :size="16" :class="stat.trend > 0 ? 'trend-up' : 'trend-down'">
          {{ stat.trend > 0 ? 'ArrowUp' : 'ArrowDown' }}
        </el-icon>
        <span :class="stat.trend > 0 ? 'trend-up' : 'trend-down'">
          {{ Math.abs(stat.trend) }}%
        </span>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ArrowUp, ArrowDown } from '@element-plus/icons-vue'

// Props
const props = defineProps<{
  stats: Array<{
    key: string
    label: string
    value: string | number
    icon: string
    color?: 'primary' | 'success' | 'warning' | 'danger'
    trend?: number
  }>
}>()
</script>

<style lang="scss" scoped>
.dashboard-stats {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
  gap: 16px;
  margin-bottom: 24px;
  
  .stat-card {
    background-color: #fff;
    border-radius: 8px;
    padding: 20px;
    display: flex;
    align-items: center;
    box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
    transition: all 0.3s;
    
    &:hover {
      transform: translateY(-4px);
      box-shadow: 0 4px 16px 0 rgba(0, 0, 0, 0.15);
    }
    
    .stat-icon {
      width: 48px;
      height: 48px;
      border-radius: 8px;
      display: flex;
      align-items: center;
      justify-content: center;
      margin-right: 16px;
      
      & + .stat-content {
        flex: 1;
      }
    }
    
    .stat-content {
      flex: 1;
      
      .stat-value {
        font-size: 24px;
        font-weight: 600;
        color: #303133;
        margin-bottom: 4px;
      }
      
      .stat-label {
        font-size: 14px;
        color: #606266;
      }
    }
    
    .stat-trend {
      font-size: 12px;
      
      .trend-up {
        color: #67c23a;
      }
      
      .trend-down {
        color: #f56c6c;
      }
    }
    
    // 颜色变体
    &.primary {
      .stat-icon {
        background-color: rgba(64, 158, 255, 0.1);
        color: #409eff;
      }
    }
    
    &.success {
      .stat-icon {
        background-color: rgba(103, 194, 58, 0.1);
        color: #67c23a;
      }
    }
    
    &.warning {
      .stat-icon {
        background-color: rgba(230, 162, 60, 0.1);
        color: #e6a23c;
      }
    }
    
    &.danger {
      .stat-icon {
        background-color: rgba(245, 108, 108, 0.1);
        color: #f56c6c;
      }
    }
  }
}
</style>
```

## 3. 组件使用规范

### 3.1 组件命名规范

1. **组件名**：使用 PascalCase 命名法，如 `AppLayout`、`StudentCard`
2. **文件名**：使用 kebab-case 命名法，如 `app-layout.vue`、`student-card.vue`
3. **目录结构**：按功能分类组织组件，如 `layout/`、`common/`、`business/`

### 3.2 组件设计原则

1. **单一职责**：每个组件只负责一个功能
2. **可复用性**：设计通用组件时考虑不同场景的使用
3. **可配置性**：通过 props 提供灵活的配置选项
4. **可维护性**：代码结构清晰，注释完善
5. **性能优化**：合理使用 `v-if` 和 `v-show`，避免不必要的渲染

### 3.3 组件通信

1. **Props/Emits**：父组件通过 props 向子组件传递数据，子组件通过 emits 向父组件发送事件
2. **Provide/Inject**：用于深层组件通信
3. **Pinia**：用于全局状态管理
4. **Event Bus**：用于跨组件通信（可选）

### 3.4 组件样式规范

1. **Scoped CSS**：使用 scoped 属性避免样式冲突
2. **BEM 命名**：使用 BEM 命名法组织样式
3. **CSS 变量**：使用 CSS 变量定义主题颜色和尺寸
4. **响应式设计**：考虑不同屏幕尺寸的适配

## 4. 组件库维护

### 4.1 文档管理

1. **组件文档**：为每个组件编写详细的使用文档
2. **示例代码**：提供组件的使用示例
3. **API 说明**：详细说明组件的 props、events、slots 等

### 4.2 测试策略

1. **单元测试**：为每个组件编写单元测试
2. **集成测试**：测试组件之间的交互
3. **视觉测试**：确保组件样式的一致性

### 4.3 版本管理

1. **语义化版本**：遵循语义化版本规范
2. **变更日志**：记录组件的变更历史
3. **向后兼容**：确保组件的向后兼容性

## 5. 总结

本组件体系设计为学生管理系统提供了一套完整、可复用、可维护的组件库。通过合理的组件分类和设计，可以提高开发效率，确保代码质量，为用户提供一致、优质的界面体验。

在实际开发过程中，应根据项目需求和用户反馈，不断优化和扩展组件库，以适应系统的发展和变化。