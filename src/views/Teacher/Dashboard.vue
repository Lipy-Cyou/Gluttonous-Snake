<template>
  <div class="teacher-dashboard">
    <h2 class="page-title">首页</h2>
    <!-- 个人信息卡片 -->
    <el-card class="profile-card">
      <div class="profile-content">
        <el-avatar :size="80" icon="el-icon-user" class="profile-avatar" />
        <div class="profile-info">
          <h3 class="profile-name">教师</h3>
          <p class="profile-detail">工号：T2023001</p>
          <p class="profile-detail">院系：计算机学院</p>
          <p class="profile-detail">职称：教授</p>
        </div>
      </div>
    </el-card>
    <!-- 统计卡片 -->
    <div class="stats-cards">
      <el-card class="stat-card">
        <div class="stat-content">
          <div class="stat-info">
            <p class="stat-label">教授课程</p>
            <h3 class="stat-value">{{ taughtCourses }}</h3>
          </div>
          <div class="stat-icon course-icon">
            <el-icon><i-ep-document /></el-icon>
          </div>
        </div>
      </el-card>
      <el-card class="stat-card">
        <div class="stat-content">
          <div class="stat-info">
            <p class="stat-label">学生人数</p>
            <h3 class="stat-value">{{ studentCount }}</h3>
          </div>
          <div class="stat-icon student-icon">
            <el-icon><i-ep-user /></el-icon>
          </div>
        </div>
      </el-card>
      <el-card class="stat-card">
        <div class="stat-content">
          <div class="stat-info">
            <p class="stat-label">已录入成绩</p>
            <h3 class="stat-value">{{ scoredStudents }}</h3>
          </div>
          <div class="stat-icon score-icon">
            <el-icon><i-ep-data-analysis /></el-icon>
          </div>
        </div>
      </el-card>
      <el-card class="stat-card">
        <div class="stat-content">
          <div class="stat-info">
            <p class="stat-label">平均成绩</p>
            <h3 class="stat-value">{{ averageScore }}</h3>
          </div>
          <div class="stat-icon avg-icon">
            <el-icon><i-ep-medal /></el-icon>
          </div>
        </div>
      </el-card>
    </div>
    <!-- 课程列表 -->
    <el-card class="courses-card">
      <template #header>
        <div class="card-header">
          <span>教授课程</span>
        </div>
      </template>
      <el-table :data="courses" style="width: 100%">
        <el-table-column prop="courseId" label="课程号" width="120" />
        <el-table-column prop="name" label="课程名称" width="200" />
        <el-table-column prop="credit" label="学分" width="80" />
        <el-table-column prop="hours" label="课时" width="80" />
        <el-table-column prop="semester" label="学期" width="150" />
        <el-table-column prop="studentCount" label="学生人数" width="100" />
        <el-table-column label="操作" width="150" fixed="right">
          <template #default="scope">
            <el-button size="small" @click="handleViewCourse(scope.row)">
              查看
            </el-button>
            <el-button size="small" type="primary" @click="handleEnterScores(scope.row)">
              录入成绩
            </el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'

const router = useRouter()

// 模拟数据
const taughtCourses = 4
const studentCount = 120
const scoredStudents = 95
const averageScore = 85.5

const courses = ref([
  {
    id: 1,
    courseId: 'CS101',
    name: '计算机基础',
    credit: 3,
    hours: 48,
    semester: '2023-2024学年第一学期',
    studentCount: 30
  },
  {
    id: 2,
    courseId: 'CS102',
    name: '程序设计基础',
    credit: 4,
    hours: 64,
    semester: '2023-2024学年第一学期',
    studentCount: 25
  },
  {
    id: 3,
    courseId: 'CS201',
    name: '数据结构',
    credit: 4,
    hours: 64,
    semester: '2023-2024学年第二学期',
    studentCount: 28
  },
  {
    id: 4,
    courseId: 'CS202',
    name: '操作系统',
    credit: 4,
    hours: 64,
    semester: '2023-2024学年第二学期',
    studentCount: 37
  }
])

// 处理查看课程
const handleViewCourse = (course) => {
  // 跳转到课程详情页面
  console.log('查看课程:', course)
}

// 处理录入成绩
const handleEnterScores = (course) => {
  // 跳转到成绩录入页面
  router.push('/teacher/scores')
}
</script>

<style scoped>
.teacher-dashboard {
  width: 100%;
  height: 100%;
}

.page-title {
  font-size: 20px;
  font-weight: 600;
  color: #303133;
  margin-bottom: 20px;
}

.profile-card {
  border-radius: 8px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.08);
  margin-bottom: 20px;
}

.profile-content {
  display: flex;
  align-items: center;
  padding: 20px;
}

.profile-avatar {
  margin-right: 30px;
}

.profile-name {
  font-size: 20px;
  font-weight: 600;
  color: #303133;
  margin-bottom: 10px;
}

.profile-detail {
  font-size: 14px;
  color: #606266;
  margin-bottom: 5px;
}

.stats-cards {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
  gap: 20px;
  margin-bottom: 30px;
}

.stat-card {
  border-radius: 8px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.08);
}

.stat-content {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 20px;
}

.stat-info {
  flex: 1;
}

.stat-label {
  font-size: 14px;
  color: #909399;
  margin-bottom: 10px;
}

.stat-value {
  font-size: 24px;
  font-weight: 600;
  color: #303133;
  margin: 0;
}

.stat-icon {
  width: 50px;
  height: 50px;
  border-radius: 50%;
  display: flex;
  justify-content: center;
  align-items: center;
  font-size: 24px;
}

.course-icon {
  background-color: #f0f9eb;
  color: #67c23a;
}

.student-icon {
  background-color: #ecf5ff;
  color: #409eff;
}

.score-icon {
  background-color: #fdf6ec;
  color: #e6a23c;
}

.avg-icon {
  background-color: #fef0f0;
  color: #f56c6c;
}

.courses-card {
  border-radius: 8px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.08);
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

@media (max-width: 768px) {
  .profile-content {
    flex-direction: column;
    text-align: center;
  }
  
  .profile-avatar {
    margin-right: 0;
    margin-bottom: 20px;
  }
  
  .stats-cards {
    grid-template-columns: 1fr;
  }
}
</style>
