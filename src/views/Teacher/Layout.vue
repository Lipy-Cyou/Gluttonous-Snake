<template>
  <div class="teacher-layout">
    <!-- 顶部导航栏 -->
    <header class="teacher-header">
      <div class="header-left">
        <h1>学生管理系统</h1>
      </div>
      <div class="header-right">
        <el-dropdown>
          <span class="user-info">
            <el-avatar :size="32" icon="el-icon-user" />
            <span class="username">教师</span>
          </span>
          <template #dropdown>
            <el-dropdown-menu>
              <el-dropdown-item>个人中心</el-dropdown-item>
              <el-dropdown-item @click="handleLogout">退出登录</el-dropdown-item>
            </el-dropdown-menu>
          </template>
        </el-dropdown>
      </div>
    </header>
    <!-- 主体内容 -->
    <div class="teacher-body">
      <!-- 左侧导航 -->
      <aside class="teacher-sidebar">
        <el-menu
          :default-active="activeMenu"
          class="sidebar-menu"
          router
        >
          <el-menu-item index="/teacher/dashboard">
            <template #title>
              <el-icon><i-ep-home /></el-icon>
              <span>首页</span>
            </template>
          </el-menu-item>
          <el-menu-item index="/teacher/courses">
            <template #title>
              <el-icon><i-ep-document /></el-icon>
              <span>课程管理</span>
            </template>
          </el-menu-item>
          <el-menu-item index="/teacher/scores">
            <template #title>
              <el-icon><i-ep-data-analysis /></el-icon>
              <span>成绩录入</span>
            </template>
          </el-menu-item>
          <el-menu-item index="/teacher/students">
            <template #title>
              <el-icon><i-ep-user /></el-icon>
              <span>学生管理</span>
            </template>
          </el-menu-item>
        </el-menu>
      </aside>
      <!-- 右侧内容 -->
      <main class="teacher-content">
        <router-view />
      </main>
    </div>
  </div>
</template>

<script setup>
import { ref, computed } from 'vue'
import { useRouter, useRoute } from 'vue-router'

const router = useRouter()
const route = useRoute()

const activeMenu = computed(() => {
  return route.path
})

const handleLogout = () => {
  router.push('/login')
}
</script>

<style scoped>
.teacher-layout {
  display: flex;
  flex-direction: column;
  height: 100vh;
  overflow: hidden;
}

.teacher-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  height: 60px;
  padding: 0 20px;
  background-color: #fff;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
  z-index: 100;
}

.header-left h1 {
  font-size: 20px;
  font-weight: 600;
  color: #303133;
}

.header-right {
  display: flex;
  align-items: center;
}

.user-info {
  display: flex;
  align-items: center;
  cursor: pointer;
}

.username {
  margin-left: 10px;
  font-size: 14px;
  color: #303133;
}

.teacher-body {
  display: flex;
  flex: 1;
  overflow: hidden;
}

.teacher-sidebar {
  width: 200px;
  background-color: #f0f2f5;
  border-right: 1px solid #e4e7ed;
  overflow-y: auto;
}

.sidebar-menu {
  height: 100%;
  border-right: none;
}

.teacher-content {
  flex: 1;
  padding: 20px;
  background-color: #f5f7fa;
  overflow-y: auto;
}
</style>
