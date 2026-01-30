<template>
  <div class="student-courses">
    <h2 class="page-title">课程表</h2>
    <!-- 学期选择 -->
    <div class="semester-selector">
      <el-select v-model="currentSemester" placeholder="请选择学期">
        <el-option label="2023-2024学年第一学期" value="2023-2024-1" />
        <el-option label="2023-2024学年第二学期" value="2023-2024-2" />
        <el-option label="2024-2025学年第一学期" value="2024-2025-1" />
      </el-select>
    </div>
    <!-- 课程表 -->
    <el-card class="courses-card">
      <div class="course-table">
        <div class="course-header">
          <div class="course-time">时间</div>
          <div class="course-day" v-for="day in weekDays" :key="day">
            {{ day }}
          </div>
        </div>
        <div class="course-body">
          <div class="course-row" v-for="(timeSlot, index) in timeSlots" :key="index">
            <div class="course-time-slot">{{ timeSlot }}</div>
            <div 
              class="course-cell" 
              v-for="(day, dayIndex) in weekDays" 
              :key="dayIndex"
            >
              <div 
                class="course-item" 
                v-for="course in getCoursesForSlot(dayIndex, index)" 
                :key="course.id"
              >
                <div class="course-name">{{ course.name }}</div>
                <div class="course-teacher">{{ course.teacher }}</div>
                <div class="course-classroom">{{ course.classroom }}</div>
              </div>
            </div>
          </div>
        </div>
      </div>
    </el-card>
    <!-- 课程列表 -->
    <el-card class="courses-list-card">
      <template #header>
        <div class="card-header">
          <span>当前课程列表</span>
        </div>
      </template>
      <el-table :data="currentCoursesList" style="width: 100%">
        <el-table-column prop="courseId" label="课程号" width="120" />
        <el-table-column prop="name" label="课程名称" width="200" />
        <el-table-column prop="credit" label="学分" width="80" />
        <el-table-column prop="teacher" label="授课教师" width="120" />
        <el-table-column prop="classroom" label="教室" width="120" />
        <el-table-column prop="time" label="上课时间" />
      </el-table>
    </el-card>
  </div>
</template>

<script setup>
import { ref, computed } from 'vue'

const currentSemester = ref('2023-2024-1')

const weekDays = ['周一', '周二', '周三', '周四', '周五', '周六', '周日']

const timeSlots = [
  '08:00-09:40',
  '10:00-11:40',
  '14:00-15:40',
  '16:00-17:40',
  '19:00-20:40'
]

// 模拟课程数据
const courses = ref([
  {
    id: 1,
    courseId: 'CS101',
    name: '计算机基础',
    credit: 3,
    teacher: '张教授',
    classroom: 'A101',
    time: '周一 08:00-09:40',
    dayIndex: 0,
    timeIndex: 0
  },
  {
    id: 2,
    courseId: 'MA101',
    name: '高等数学',
    credit: 4,
    teacher: '李教授',
    classroom: 'B201',
    time: '周二 10:00-11:40',
    dayIndex: 1,
    timeIndex: 1
  },
  {
    id: 3,
    courseId: 'EN101',
    name: '大学英语',
    credit: 4,
    teacher: '王教授',
    classroom: 'C301',
    time: '周三 14:00-15:40',
    dayIndex: 2,
    timeIndex: 2
  },
  {
    id: 4,
    courseId: 'CS102',
    name: '程序设计基础',
    credit: 4,
    teacher: '刘教授',
    classroom: 'D401',
    time: '周四 16:00-17:40',
    dayIndex: 3,
    timeIndex: 3
  },
  {
    id: 5,
    courseId: 'PH101',
    name: '大学物理',
    credit: 3,
    teacher: '陈教授',
    classroom: 'E501',
    time: '周五 08:00-09:40',
    dayIndex: 4,
    timeIndex: 0
  }
])

// 获取当前学期的课程列表
const currentCoursesList = computed(() => {
  return courses.value
})

// 根据时间段和星期几获取课程
const getCoursesForSlot = (dayIndex, timeIndex) => {
  return courses.value.filter(course => 
    course.dayIndex === dayIndex && course.timeIndex === timeIndex
  )
}
</script>

<style scoped>
.student-courses {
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

.courses-card {
  border-radius: 8px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.08);
  margin-bottom: 20px;
}

.course-table {
  width: 100%;
  border-collapse: collapse;
}

.course-header {
  display: flex;
  border-bottom: 1px solid #e4e7ed;
}

.course-time {
  width: 120px;
  padding: 10px;
  background-color: #f5f7fa;
  font-weight: 600;
  text-align: center;
  border-right: 1px solid #e4e7ed;
}

.course-day {
  flex: 1;
  padding: 10px;
  background-color: #f5f7fa;
  font-weight: 600;
  text-align: center;
  border-right: 1px solid #e4e7ed;
}

.course-body {
  display: flex;
  flex-direction: column;
}

.course-row {
  display: flex;
  border-bottom: 1px solid #e4e7ed;
}

.course-time-slot {
  width: 120px;
  padding: 10px;
  background-color: #fafafa;
  text-align: center;
  border-right: 1px solid #e4e7ed;
  border-bottom: 1px solid #e4e7ed;
}

.course-cell {
  flex: 1;
  min-height: 100px;
  padding: 5px;
  border-right: 1px solid #e4e7ed;
  border-bottom: 1px solid #e4e7ed;
  position: relative;
}

.course-item {
  background-color: #ecf5ff;
  border-radius: 4px;
  padding: 8px;
  margin-bottom: 5px;
  border-left: 4px solid #409eff;
}

.course-name {
  font-weight: 600;
  font-size: 14px;
  margin-bottom: 4px;
}

.course-teacher {
  font-size: 12px;
  color: #606266;
  margin-bottom: 2px;
}

.course-classroom {
  font-size: 12px;
  color: #606266;
}

.courses-list-card {
  border-radius: 8px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.08);
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

@media (max-width: 768px) {
  .course-table {
    overflow-x: auto;
  }
  
  .course-time {
    width: 100px;
  }
  
  .course-cell {
    min-height: 80px;
  }
}
</style>
