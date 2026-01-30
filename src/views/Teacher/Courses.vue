<template>
  <div class="teacher-courses">
    <h2 class="page-title">课程管理</h2>
    <!-- 课程列表 -->
    <el-card class="courses-card">
      <el-table :data="courses" style="width: 100%">
        <el-table-column prop="courseId" label="课程号" width="120" />
        <el-table-column prop="name" label="课程名称" width="200" />
        <el-table-column prop="credit" label="学分" width="80" />
        <el-table-column prop="hours" label="课时" width="80" />
        <el-table-column prop="semester" label="学期" width="150" />
        <el-table-column prop="studentCount" label="学生人数" width="100" />
        <el-table-column label="操作" width="200" fixed="right">
          <template #default="scope">
            <el-button size="small" @click="handleViewCourse(scope.row)">
              查看详情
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

// 模拟课程数据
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

// 处理查看课程详情
const handleViewCourse = (course) => {
  console.log('查看课程详情:', course)
}

// 处理录入成绩
const handleEnterScores = (course) => {
  router.push('/teacher/scores')
}
</script>

<style scoped>
.teacher-courses {
  width: 100%;
  height: 100%;
}

.page-title {
  font-size: 20px;
  font-weight: 600;
  color: #303133;
  margin-bottom: 20px;
}

.courses-card {
  border-radius: 8px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.08);
}
</style>
