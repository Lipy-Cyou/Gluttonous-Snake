<template>
  <div class="dashboard">
    <h2 class="page-title">首页概览</h2>
    <!-- 数据统计卡片 -->
    <div class="stats-cards">
      <el-card class="stat-card">
        <div class="stat-content">
          <div class="stat-info">
            <p class="stat-label">学生总数</p>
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
            <p class="stat-label">课程总数</p>
            <h3 class="stat-value">{{ courseCount }}</h3>
          </div>
          <div class="stat-icon course-icon">
            <el-icon><i-ep-document /></el-icon>
          </div>
        </div>
      </el-card>
      <el-card class="stat-card">
        <div class="stat-content">
          <div class="stat-info">
            <p class="stat-label">教师总数</p>
            <h3 class="stat-value">{{ teacherCount }}</h3>
          </div>
          <div class="stat-icon teacher-icon">
            <el-icon><i-ep-suitcase /></el-icon>
          </div>
        </div>
      </el-card>
      <el-card class="stat-card">
        <div class="stat-content">
          <div class="stat-info">
            <p class="stat-label">成绩记录</p>
            <h3 class="stat-value">{{ scoreCount }}</h3>
          </div>
          <div class="stat-icon score-icon">
            <el-icon><i-ep-data-analysis /></el-icon>
          </div>
        </div>
      </el-card>
    </div>
    <!-- 图表区域 -->
    <div class="charts-container">
      <el-card class="chart-card">
        <template #header>
          <div class="card-header">
            <span>学生成绩分布</span>
          </div>
        </template>
        <div class="chart" ref="scoreChartRef"></div>
      </el-card>
      <el-card class="chart-card">
        <template #header>
          <div class="card-header">
            <span>课程选课情况</span>
          </div>
        </template>
        <div class="chart" ref="courseChartRef"></div>
      </el-card>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import * as echarts from 'echarts'

// 模拟数据
const studentCount = 1200
const courseCount = 80
const teacherCount = 50
const scoreCount = 9600

const scoreChartRef = ref(null)
const courseChartRef = ref(null)

onMounted(() => {
  // 初始化成绩分布图表
  const scoreChart = echarts.init(scoreChartRef.value)
  const scoreOption = {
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
          { value: 3000, name: '优秀' },
          { value: 4000, name: '良好' },
          { value: 2000, name: '及格' },
          { value: 600, name: '不及格' }
        ]
      }
    ]
  }
  scoreChart.setOption(scoreOption)

  // 初始化课程选课情况图表
  const courseChart = echarts.init(courseChartRef.value)
  const courseOption = {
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
      data: ['高等数学', '大学英语', '计算机基础', '大学物理', '线性代数']
    },
    yAxis: {
      type: 'value'
    },
    series: [
      {
        name: '选课人数',
        type: 'bar',
        data: [200, 180, 250, 150, 120]
      }
    ]
  }
  courseChart.setOption(courseOption)

  // 响应式调整
  window.addEventListener('resize', () => {
    scoreChart.resize()
    courseChart.resize()
  })
})
</script>

<style scoped>
.dashboard {
  width: 100%;
  height: 100%;
}

.page-title {
  font-size: 20px;
  font-weight: 600;
  color: #303133;
  margin-bottom: 20px;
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

.student-icon {
  background-color: #ecf5ff;
  color: #409eff;
}

.course-icon {
  background-color: #f0f9eb;
  color: #67c23a;
}

.teacher-icon {
  background-color: #fdf6ec;
  color: #e6a23c;
}

.score-icon {
  background-color: #fef0f0;
  color: #f56c6c;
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
