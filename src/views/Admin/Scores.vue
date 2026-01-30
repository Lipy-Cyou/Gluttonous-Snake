<template>
  <div class="scores-management">
    <h2 class="page-title">成绩管理</h2>
    <!-- 操作栏 -->
    <div class="action-bar">
      <el-button type="primary" @click="handleAddScore">
        <el-icon><i-ep-plus /></el-icon>
        录入成绩
      </el-button>
      <el-input
        v-model="searchQuery"
        placeholder="搜索学生姓名或课程名称"
        class="search-input"
        prefix-icon="el-icon-search"
      />
    </div>
    <!-- 成绩列表 -->
    <el-card class="scores-card">
      <el-table :data="filteredScores" style="width: 100%">
        <el-table-column prop="studentId" label="学号" width="120" />
        <el-table-column prop="studentName" label="学生姓名" width="120" />
        <el-table-column prop="courseId" label="课程号" width="120" />
        <el-table-column prop="courseName" label="课程名称" width="200" />
        <el-table-column prop="score" label="成绩" width="80">
          <template #default="scope">
            <span :class="getScoreClass(scope.row.score)">
              {{ scope.row.score }}
            </span>
          </template>
        </el-table-column>
        <el-table-column prop="semester" label="学期" width="150" />
        <el-table-column label="操作" width="150" fixed="right">
          <template #default="scope">
            <el-button size="small" @click="handleEditScore(scope.row)">
              编辑
            </el-button>
            <el-button size="small" type="danger" @click="handleDeleteScore(scope.row.id)">
              删除
            </el-button>
          </template>
        </el-table-column>
      </el-table>
      <!-- 分页 -->
      <div class="pagination">
        <el-pagination
          v-model:current-page="currentPage"
          v-model:page-size="pageSize"
          :page-sizes="[10, 20, 50, 100]"
          layout="total, sizes, prev, pager, next, jumper"
          :total="filteredScores.length"
        />
      </div>
    </el-card>

    <!-- 成绩分析图表 -->
    <div class="charts-container">
      <el-card class="chart-card">
        <template #header>
          <div class="card-header">
            <span>成绩分布统计</span>
          </div>
        </template>
        <div class="chart" ref="scoreDistChartRef"></div>
      </el-card>
    </div>

    <!-- 添加/编辑成绩对话框 -->
    <el-dialog
      v-model="dialogVisible"
      :title="dialogTitle"
      width="500px"
    >
      <el-form :model="scoreForm" :rules="rules" ref="scoreFormRef" label-width="80px">
        <el-form-item label="学号" prop="studentId">
          <el-input v-model="scoreForm.studentId" />
        </el-form-item>
        <el-form-item label="学生姓名" prop="studentName">
          <el-input v-model="scoreForm.studentName" />
        </el-form-item>
        <el-form-item label="课程号" prop="courseId">
          <el-input v-model="scoreForm.courseId" />
        </el-form-item>
        <el-form-item label="课程名称" prop="courseName">
          <el-input v-model="scoreForm.courseName" />
        </el-form-item>
        <el-form-item label="成绩" prop="score">
          <el-input-number v-model="scoreForm.score" :min="0" :max="100" />
        </el-form-item>
        <el-form-item label="学期" prop="semester">
          <el-input v-model="scoreForm.semester" />
        </el-form-item>
      </el-form>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="dialogVisible = false">取消</el-button>
          <el-button type="primary" @click="handleSubmit">确定</el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import * as echarts from 'echarts'

// 模拟成绩数据
const scores = ref([
  {
    id: 1,
    studentId: '2023001',
    studentName: '张三',
    courseId: 'CS101',
    courseName: '计算机基础',
    score: 95,
    semester: '2023-2024学年第一学期'
  },
  {
    id: 2,
    studentId: '2023001',
    studentName: '张三',
    courseId: 'MA101',
    courseName: '高等数学',
    score: 88,
    semester: '2023-2024学年第一学期'
  },
  {
    id: 3,
    studentId: '2023002',
    studentName: '李四',
    courseId: 'CS101',
    courseName: '计算机基础',
    score: 92,
    semester: '2023-2024学年第一学期'
  },
  {
    id: 4,
    studentId: '2023002',
    studentName: '李四',
    courseId: 'MA101',
    courseName: '高等数学',
    score: 76,
    semester: '2023-2024学年第一学期'
  },
  {
    id: 5,
    studentId: '2023003',
    studentName: '王五',
    courseId: 'CS101',
    courseName: '计算机基础',
    score: 85,
    semester: '2023-2024学年第一学期'
  }
])

const searchQuery = ref('')
const currentPage = ref(1)
const pageSize = ref(10)

// 计算过滤后的成绩列表
const filteredScores = computed(() => {
  if (!searchQuery.value) {
    return scores.value
  }
  return scores.value.filter(score => 
    score.studentName.includes(searchQuery.value) || 
    score.courseName.includes(searchQuery.value)
  )
})

// 成绩分布图表
const scoreDistChartRef = ref(null)

onMounted(() => {
  // 初始化成绩分布图表
  const scoreDistChart = echarts.init(scoreDistChartRef.value)
  const scoreDistOption = {
    tooltip: {
      trigger: 'axis',
      axisPointer: {
        type: 'shadow'
      }
    },
    grid: {
      left: '3%',
      right: '4%',
      bottom: '3%',
      containLabel: true
    },
    xAxis: {
      type: 'category',
      data: ['优秀(90-100)', '良好(80-89)', '中等(70-79)', '及格(60-69)', '不及格(0-59)']
    },
    yAxis: {
      type: 'value'
    },
    series: [
      {
        name: '人数',
        type: 'bar',
        data: [2, 2, 1, 0, 0]
      }
    ]
  }
  scoreDistChart.setOption(scoreDistOption)

  // 响应式调整
  window.addEventListener('resize', () => {
    scoreDistChart.resize()
  })
})

// 获取成绩等级样式
const getScoreClass = (score) => {
  if (score >= 90) return 'score-excellent'
  if (score >= 80) return 'score-good'
  if (score >= 70) return 'score-average'
  if (score >= 60) return 'score-pass'
  return 'score-fail'
}

// 对话框相关
const dialogVisible = ref(false)
const dialogTitle = ref('录入成绩')
const isEdit = ref(false)
const scoreFormRef = ref(null)

const scoreForm = ref({
  id: 0,
  studentId: '',
  studentName: '',
  courseId: '',
  courseName: '',
  score: 0,
  semester: ''
})

const rules = {
  studentId: [
    { required: true, message: '请输入学号', trigger: 'blur' }
  ],
  studentName: [
    { required: true, message: '请输入学生姓名', trigger: 'blur' }
  ],
  courseId: [
    { required: true, message: '请输入课程号', trigger: 'blur' }
  ],
  courseName: [
    { required: true, message: '请输入课程名称', trigger: 'blur' }
  ],
  score: [
    { required: true, message: '请输入成绩', trigger: 'blur' }
  ],
  semester: [
    { required: true, message: '请输入学期', trigger: 'blur' }
  ]
}

// 处理添加成绩
const handleAddScore = () => {
  dialogTitle.value = '录入成绩'
  isEdit.value = false
  scoreForm.value = {
    id: 0,
    studentId: '',
    studentName: '',
    courseId: '',
    courseName: '',
    score: 0,
    semester: ''
  }
  dialogVisible.value = true
}

// 处理编辑成绩
const handleEditScore = (score) => {
  dialogTitle.value = '编辑成绩'
  isEdit.value = true
  scoreForm.value = { ...score }
  dialogVisible.value = true
}

// 处理删除成绩
const handleDeleteScore = (id) => {
  ElMessage.confirm('确定要删除该成绩记录吗？', '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(() => {
    const index = scores.value.findIndex(score => score.id === id)
    if (index !== -1) {
      scores.value.splice(index, 1)
      ElMessage.success('删除成功')
    }
  }).catch(() => {
    // 取消删除
  })
}

// 处理提交
const handleSubmit = async () => {
  await scoreFormRef.value.validate((valid) => {
    if (valid) {
      if (isEdit.value) {
        // 编辑成绩
        const index = scores.value.findIndex(score => score.id === scoreForm.value.id)
        if (index !== -1) {
          scores.value[index] = { ...scoreForm.value }
          ElMessage.success('编辑成功')
        }
      } else {
        // 添加成绩
        const newScore = {
          ...scoreForm.value,
          id: scores.value.length + 1
        }
        scores.value.push(newScore)
        ElMessage.success('录入成功')
      }
      dialogVisible.value = false
    }
  })
}
</script>

<style scoped>
.scores-management {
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
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}

.search-input {
  width: 300px;
}

.scores-card {
  border-radius: 8px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.08);
  margin-bottom: 20px;
}

.pagination {
  margin-top: 20px;
  display: flex;
  justify-content: flex-end;
}

.charts-container {
  margin-top: 20px;
}

.chart-card {
  border-radius: 8px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.08);
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.chart {
  width: 100%;
  height: 300px;
}

.dialog-footer {
  width: 100%;
  display: flex;
  justify-content: flex-end;
}

/* 成绩等级样式 */
.score-excellent {
  color: #67c23a;
  font-weight: bold;
}

.score-good {
  color: #409eff;
  font-weight: bold;
}

.score-average {
  color: #e6a23c;
  font-weight: bold;
}

.score-pass {
  color: #909399;
  font-weight: bold;
}

.score-fail {
  color: #f56c6c;
  font-weight: bold;
}

@media (max-width: 768px) {
  .action-bar {
    flex-direction: column;
    align-items: flex-start;
  }
  
  .search-input {
    width: 100%;
    margin-top: 10px;
  }
}
</style>
