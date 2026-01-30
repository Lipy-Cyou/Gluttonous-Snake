<template>
  <div class="student-dashboard">
    <h2 class="page-title">首页</h2>
    <!-- 个人信息卡片 -->
    <el-card class="profile-card">
      <div class="profile-content">
        <el-avatar :size="80" icon="el-icon-user" class="profile-avatar" />
        <div class="profile-info">
          <h3 class="profile-name">学生</h3>
          <p class="profile-detail">学号：2023001</p>
          <p class="profile-detail">院系：计算机学院</p>
          <p class="profile-detail">专业：计算机科学与技术</p>
          <p class="profile-detail">班级：计科2301</p>
        </div>
      </div>
    </el-card>
    <!-- 统计卡片 -->
    <div class="stats-cards">
      <el-card class="stat-card">
        <div class="stat-content">
          <div class="stat-info">
            <p class="stat-label">已修课程</p>
            <h3 class="stat-value">{{ completedCourses }}</h3>
          </div>
          <div class="stat-icon course-icon">
            <el-icon><i-ep-document /></el-icon>
          </div>
        </div>
      </el-card>
      <el-card class="stat-card">
        <div class="stat-content">
          <div class="stat-info">
            <p class="stat-label">当前课程</p>
            <h3 class="stat-value">{{ currentCourses }}</h3>
          </div>
          <div class="stat-icon current-icon">
            <el-icon><i-ep-notebook /></el-icon>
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
            <p class="stat-label">已获学分</p>
            <h3 class="stat-value">{{ earnedCredits }}</h3>
          </div>
          <div class="stat-icon credit-icon">
            <el-icon><i-ep-medal /></el-icon>
          </div>
        </div>
      </el-card>
    </div>
    <!-- 成绩趋势图表 -->
    <div class="charts-container">
      <el-card class="chart-card">
        <template #header>
          <div class="card-header">
            <span>成绩趋势</span>
          </div>
        </template>
        <div class="chart" ref="scoreTrendChartRef"></div>
      </el-card>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import * as echarts from 'echarts'

// 模拟数据
const completedCourses = 12
const currentCourses = 5
const averageScore = 88.5
const earnedCredits = 36

const scoreTrendChartRef = ref(null)

onMounted(() => {
  // 初始化成绩趋势图表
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
      data: ['第一学期', '第二学期', '第三学期']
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
        data: [85, 88, 90],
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
    scoreTrendChart.resize()
  })
})
</script>

<style scoped>
.student-dashboard {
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

.current-icon {
  background-color: #ecf5ff;
  color: #409eff;
}

.score-icon {
  background-color: #fdf6ec;
  color: #e6a23c;
}

.credit-icon {
  background-color: #fef0f0;
  color: #f56c6c;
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
  
  .chart {
    height: 250px;
  }
}
</style>
