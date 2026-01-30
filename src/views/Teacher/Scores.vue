<template>
  <div class="teacher-scores">
    <h2 class="page-title">成绩录入</h2>
    <!-- 课程选择 -->
    <div class="course-selector">
      <el-select v-model="selectedCourse" placeholder="请选择课程">
        <el-option 
          v-for="course in courses" 
          :key="course.id" 
          :label="course.name" 
          :value="course"
        />
      </el-select>
    </div>
    <!-- 成绩录入表格 -->
    <el-card class="scores-card">
      <el-table :data="students" style="width: 100%">
        <el-table-column prop="studentId" label="学号" width="120" />
        <el-table-column prop="name" label="姓名" width="120" />
        <el-table-column prop="score" label="成绩">
          <template #default="scope">
            <el-input-number 
              v-model="scope.row.score" 
              :min="0" 
              :max="100" 
              @change="handleScoreChange(scope.row)"
            />
          </template>
        </el-table-column>
        <el-table-column prop="grade" label="等级" width="80">
          <template #default="scope">
            <el-tag :type="getGradeType(scope.row.grade)">
              {{ scope.row.grade }}
            </el-tag>
          </template>
        </el-table-column>
      </el-table>
      <!-- 提交按钮 -->
      <div class="submit-button">
        <el-button type="primary" @click="handleSubmit">提交成绩</el-button>
      </div>
    </el-card>
  </div>
</template>

<script setup>
import { ref, computed, watch } from 'vue'
import { ElMessage } from 'element-plus'

const selectedCourse = ref(null)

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
  }
])

// 模拟学生数据
const students = ref([
  {
    id: 1,
    studentId: '2023001',
    name: '张三',
    score: 95,
    grade: '优秀'
  },
  {
    id: 2,
    studentId: '2023002',
    name: '李四',
    score: 88,
    grade: '良好'
  },
  {
    id: 3,
    studentId: '2023003',
    name: '王五',
    score: 92,
    grade: '优秀'
  },
  {
    id: 4,
    studentId: '2023004',
    name: '赵六',
    score: 85,
    grade: '良好'
  },
  {
    id: 5,
    studentId: '2023005',
    name: '钱七',
    score: 90,
    grade: '优秀'
  }
])

// 监听成绩变化，自动计算等级
const handleScoreChange = (student) => {
  student.grade = getGrade(student.score)
}

// 根据成绩获取等级
const getGrade = (score) => {
  if (score >= 90) return '优秀'
  if (score >= 80) return '良好'
  if (score >= 70) return '中等'
  if (score >= 60) return '及格'
  return '不及格'
}

// 获取等级标签类型
const getGradeType = (grade) => {
  switch (grade) {
    case '优秀': return 'success'
    case '良好': return 'primary'
    case '中等': return 'warning'
    case '及格': return 'info'
    case '不及格': return 'danger'
    default: return ''
  }
}

// 处理提交成绩
const handleSubmit = () => {
  ElMessage.success('成绩提交成功')
}
</script>

<style scoped>
.teacher-scores {
  width: 100%;
  height: 100%;
}

.page-title {
  font-size: 20px;
  font-weight: 600;
  color: #303133;
  margin-bottom: 20px;
}

.course-selector {
  margin-bottom: 20px;
  width: 300px;
}

.scores-card {
  border-radius: 8px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.08);
}

.submit-button {
  margin-top: 20px;
  display: flex;
  justify-content: flex-end;
}
</style>
