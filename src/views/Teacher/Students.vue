<template>
  <div class="teacher-students">
    <h2 class="page-title">学生管理</h2>
    <!-- 操作栏 -->
    <div class="action-bar">
      <el-input
        v-model="searchQuery"
        placeholder="搜索学生姓名或学号"
        class="search-input"
        prefix-icon="el-icon-search"
      />
    </div>
    <!-- 学生列表 -->
    <el-card class="students-card">
      <el-table :data="filteredStudents" style="width: 100%">
        <el-table-column prop="studentId" label="学号" width="120" />
        <el-table-column prop="name" label="姓名" width="120" />
        <el-table-column prop="gender" label="性别" width="80">
          <template #default="scope">
            {{ scope.row.gender === 'male' ? '男' : '女' }}
          </template>
        </el-table-column>
        <el-table-column prop="age" label="年龄" width="80" />
        <el-table-column prop="department" label="院系" width="150" />
        <el-table-column prop="major" label="专业" width="150" />
        <el-table-column prop="class" label="班级" width="120" />
        <el-table-column prop="email" label="邮箱" />
      </el-table>
      <!-- 分页 -->
      <div class="pagination">
        <el-pagination
          v-model:current-page="currentPage"
          v-model:page-size="pageSize"
          :page-sizes="[10, 20, 50, 100]"
          layout="total, sizes, prev, pager, next, jumper"
          :total="filteredStudents.length"
        />
      </div>
    </el-card>
  </div>
</template>

<script setup>
import { ref, computed } from 'vue'

const searchQuery = ref('')
const currentPage = ref(1)
const pageSize = ref(10)

// 模拟学生数据
const students = ref([
  {
    id: 1,
    studentId: '2023001',
    name: '张三',
    gender: 'male',
    age: 20,
    department: '计算机学院',
    major: '计算机科学与技术',
    class: '计科2301',
    email: 'zhangsan@example.com'
  },
  {
    id: 2,
    studentId: '2023002',
    name: '李四',
    gender: 'female',
    age: 19,
    department: '计算机学院',
    major: '软件工程',
    class: '软工2302',
    email: 'lisi@example.com'
  },
  {
    id: 3,
    studentId: '2023003',
    name: '王五',
    gender: 'male',
    age: 21,
    department: '电子工程学院',
    major: '电子信息工程',
    class: '电信2301',
    email: 'wangwu@example.com'
  },
  {
    id: 4,
    studentId: '2023004',
    name: '赵六',
    gender: 'male',
    age: 20,
    department: '计算机学院',
    major: '计算机科学与技术',
    class: '计科2301',
    email: 'zhaoliu@example.com'
  },
  {
    id: 5,
    studentId: '2023005',
    name: '钱七',
    gender: 'female',
    age: 19,
    department: '计算机学院',
    major: '计算机科学与技术',
    class: '计科2301',
    email: 'qianqi@example.com'
  }
])

// 计算过滤后的学生列表
const filteredStudents = computed(() => {
  if (!searchQuery.value) {
    return students.value
  }
  return students.value.filter(student => 
    student.name.includes(searchQuery.value) || 
    student.studentId.includes(searchQuery.value)
  )
})
</script>

<style scoped>
.teacher-students {
  width: 100%;
  height: 100%;
}

.page-title {
  font-size: 20px;
  font-weight: 600;
  color: #303133;
  margin-bottom: 20px;
}

.action-bar {
  display: flex;
  justify-content: flex-end;
  margin-bottom: 20px;
}

.search-input {
  width: 300px;
}

.students-card {
  border-radius: 8px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.08);
}

.pagination {
  margin-top: 20px;
  display: flex;
  justify-content: flex-end;
}

@media (max-width: 768px) {
  .action-bar {
    justify-content: flex-start;
  }
  
  .search-input {
    width: 100%;
  }
}
</style>
