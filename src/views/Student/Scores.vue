<template>
  <div class="student-scores">
    <h2 class="page-title">成绩查询</h2>
    <!-- 学期选择 -->
    <div class="semester-selector">
      <el-select v-model="currentSemester" placeholder="请选择学期">
        <el-option label="全部学期" value="all" />
        <el-option label="2023-2024学年第一学期" value="2023-2024-1" />
        <el-option label="2023-2024学年第二学期" value="2023-2024-2" />
        <el-option label="2024-2025学年第一学期" value="2024-2025-1" />
      </el-select>
    </div>
    <!-- 成绩统计卡片 -->
    <div class="stats-cards">
      <el-card class="stat-card">
        <div class="stat-content">
          <div class="stat-info">
            <p class="stat-label">总课程数</p>
            <h3 class="stat-value">{{ totalCourses }}</h3>
          </div>
          <div class="stat-icon course-icon">
            <el-icon><i-ep-document /></el-icon>
          </div>
        </div>
      </el-card>
      <el-card class="stat-card">
        <div class="stat-content">
          <div class="stat-info">
            <p class="stat-label">平均成绩</p>
            <h3 class="stat-value">{{ averageScore }}</h3>
          </div>
          <div class="stat-icon score-icon">
            <el-icon><i-ep-data-analysis /></el-icon>
          </div>
        </div>
      </el-card>
      <el-card class="stat-card">
        <div class="stat-content">
          <div class="stat-info">
            <p class="stat-label">优秀课程</p>
            <h3 class="stat-value">{{ excellentCourses }}</h3>
          </div>
          <div class="stat-icon excellent-icon">
            <el-icon><i-ep-medal /></el-icon>
          </div>
        </div>
      </el-card>
      <el-card class="stat-card">
        <div class="stat-content">
          <div class="stat-info">
            <p class="stat-label">已获学分</p>
            <h3 class="stat-value">{{ earnedCredits }}</h3>
          </div>
          <div class="stat-icon credit-icon">
            <el-icon><i-ep-coin /></el-icon>
          </div>
        </div>
      </el-card>
    </div>
    <!-- 成绩列表 -->
    <el-card class="scores-card">
      <el-table :data="filteredScores" style="width: 100%">
        <el-table-column prop="courseId" label="课程号" width="120" />
        <el-table-column prop="courseName" label="课程名称" width="200" />
        <el-table-column prop="credit" label="学分" width="80" />
        <el-table-column prop="score" label="成绩" width="80">
          <template #default="scope">
            <span :class="getScoreClass(scope.row.score)">
              {{ scope.row.score }}
            </span>
          </template>
        </el-table-column>
        <el-table-column prop="grade" label="等级" width="80">
          <template #default="scope">
            <el-tag :type="getGradeType(scope.row.grade)">
              {{ scope.row.grade }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="semester" label="学期" width="150" />
      </el-table>
    </el-card>
    <!-- 成绩分析图表 -->
    <div class="charts-container">
      <el-card class="chart-card">
        <template #header>
          <div class="card-header">
            <span>成绩分布</span>
          </div>
        </template>
        <div class="chart" ref="scoreDistChartRef"></div>
      </el-card>
      <el-card class="chart-card">
        <template #header>
          <div class="card-header">
            <span>学期成绩趋势</span>
          </div>
        </template>
        <div class="chart" ref="scoreTrendChartRef"></div>
      </el-card>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import * as echarts from 'echarts'

const currentSemester = ref('all')

// 模拟成绩数据
const scores = ref([
  {
    id: 1,
    courseId: 'CS101',
    courseName: '计算机基础',
    credit: 3,
    score: 95,
    grade: '优秀',
    semester: '2023-2024学年第一学期'
  },
  {
    id: 2,
    courseId: 'MA101',
    courseName: '高等数学',
    credit: 4,
    score: 88,
    grade: '良好',
    semester: '2023-2024学年第一学期'
  },
  {
    id: 3,
    courseId: 'EN101',
    courseName: '大学英语',
    credit: 4,
    score: 92,
    grade: '优秀',
    semester: '2023-2024学年第一学期'
  },
  {
    id: 4,
    courseId: 'PH101',
    courseName: '大学物理',
    credit: 3,
    score: 85,
    grade: '良好',
    semester: '2023-2024学年第一学期'
  },
  {
    id: 5,
    courseId: 'CS102',
    courseName: '程序设计基础',
    credit: 4,
    score: 90,
    grade: '优秀',
    semester: '2023-2024学年第二学期'
  }
])

// 计算过滤后的成绩列表
const filteredScores = computed(() => {
  if (currentSemester.value === 'all') {
    return scores.value
  }
  return scores.value.filter(score => score.semester.includes(currentSemester.value))
})

// 计算统计数据
const totalCourses = computed(() => filteredScores.value.length)

const averageScore = computed(() => {
  if (filteredScores.value.length === 0) return 0
  const sum = filteredScores.value.reduce((acc, score) => acc + score.score, 0)
  return (sum / filteredScores.value.length).toFixed(1)
})

const excellentCourses = computed(() => {
  return filteredScores.value.filter(score => score.score >= 90).length
})

const earnedCredits = computed(() => {
  return filteredScores.value.reduce((acc, score) => acc + score.credit, 0)
})

// 获取成绩等级样式
const getScoreClass = (score) => {
  if (score >= 90) return 'score-excellent'
  if (score >= 80) return 'score-good'
  if (score >= 70) return 'score-average'
  if (score >= 60) return 'score-pass'
  return 'score-fail'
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

// 图表引用
const scoreDistChartRef = ref(null)
const scoreTrendChartRef = ref(null)

onMounted(() => {
  // 初始化成绩分布图表
  const scoreDistChart = echarts.init(scoreDistChartRef.value)
  const scoreDistOption = {
    tooltip: {
      trigger: 'item'
    },
    legend: {
      top: '5%',
      left: 'center'
    },
    series: [
      {
        name: '成绩分布',
        type: 'pie',
        radius: ['40%', '70%'],
        avoidLabelOverlap: false,
        itemStyle: {
          borderRadius: 10,
          borderColor: '#fff',
          borderWidth: 2
        },
        label: {
          show: false,
          position: 'center'
        },
        emphasis: {
          label: {
            show: true,
            fontSize: '18',
            fontWeight: 'bold'
          }
        },
        labelLine: {
          show: false
        },
        data: [
          { value: 3, name: '优秀' },
          { value: 2, name: '良好' },
          { value: 0, name: '中等' },
          { value: 0, name: '及格' },
          { value: 0, name: '不及格' }
        ]
      }
    ]
  }
  scoreDistChart.setOption(scoreDistOption)

  // 初始化学期成绩趋势图表
  const scoreTrendChart = echarts.init(scoreTrendChartRef.value)
  const scoreTrendOption = {
    tooltip: {
      trigger: 'axis'
    },
    grid: {
      left: '3%',
      right: '4%',
      bottom: '3%',
      containLabel: true
    },
    xAxis: {
      type: 'category',
      data: ['2023-2024第一学期', '2023-2024第二学期']
    },
    yAxis: {
      type: 'value',
      min: 60,
      max: 100
    },
    series: [
      {
        name: '平均成绩',
        type: 'line',
        data: [90, 90],
        smooth: true,
        lineStyle: {
          color: '#409eff'
        },
        itemStyle: {
          color: '#409eff'
        }
      }
    ]
  }
  scoreTrendChart.setOption(scoreTrendOption)

  // 响应式调整
  window.addEventListener('resize', () => {
    scoreDistChart.resize()
    scoreTrendChart.resize()
  })
})
</script>

<style scoped>
.student-scores {
  width: 100%;
  height: 100%;
}

.page-title {
  font-size: 20px;
  font-weight: 600;
  color: #303133;
  margin-bottom: 20px;
}

.semester-selector {
  margin-bottom: 20px;
  width: 300px;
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

.score-icon {
  background-color: #fdf6ec;
  color: #e6a23c;
}

.excellent-icon {
  background-color: #fef0f0;
  color: #f56c6c;
}

.credit-icon {
  background-color: #ecf5ff;
  color: #409eff;
}

.scores-card {
  border-radius: 8px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.08);
  margin-bottom: 30px;
}

.charts-container {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(400px, 1fr));
  gap: 20px;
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
  .stats-cards {
    grid-template-columns: 1fr;
  }
  
  .charts-container {
    grid-template-columns: 1fr;
  }
  
  .chart {
    height: 250px;
  }
}
</style>
