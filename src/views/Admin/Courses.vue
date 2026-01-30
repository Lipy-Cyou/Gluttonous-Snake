<template>
  <div class="courses-management">
    <h2 class="page-title">课程管理</h2>
    <!-- 操作栏 -->
    <div class="action-bar">
      <el-button type="primary" @click="handleAddCourse">
        <el-icon><i-ep-plus /></el-icon>
        添加课程
      </el-button>
      <el-input
        v-model="searchQuery"
        placeholder="搜索课程名称或课程号"
        class="search-input"
        prefix-icon="el-icon-search"
      />
    </div>
    <!-- 课程列表 -->
    <el-card class="courses-card">
      <el-table :data="filteredCourses" style="width: 100%">
        <el-table-column prop="id" label="课程号" width="120" />
        <el-table-column prop="name" label="课程名称" width="200" />
        <el-table-column prop="credit" label="学分" width="80" />
        <el-table-column prop="hours" label="课时" width="80" />
        <el-table-column prop="teacher" label="授课教师" width="120" />
        <el-table-column prop="department" label="所属院系" width="150" />
        <el-table-column prop="semester" label="学期" width="120" />
        <el-table-column prop="capacity" label="容量" width="80" />
        <el-table-column label="操作" width="150" fixed="right">
          <template #default="scope">
            <el-button size="small" @click="handleEditCourse(scope.row)">
              编辑
            </el-button>
            <el-button size="small" type="danger" @click="handleDeleteCourse(scope.row.id)">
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
          :total="filteredCourses.length"
        />
      </div>
    </el-card>

    <!-- 添加/编辑课程对话框 -->
    <el-dialog
      v-model="dialogVisible"
      :title="dialogTitle"
      width="500px"
    >
      <el-form :model="courseForm" :rules="rules" ref="courseFormRef" label-width="80px">
        <el-form-item label="课程号" prop="id">
          <el-input v-model="courseForm.id" :disabled="isEdit" />
        </el-form-item>
        <el-form-item label="课程名称" prop="name">
          <el-input v-model="courseForm.name" />
        </el-form-item>
        <el-form-item label="学分" prop="credit">
          <el-input-number v-model="courseForm.credit" :min="0.5" :max="6" :step="0.5" />
        </el-form-item>
        <el-form-item label="课时" prop="hours">
          <el-input-number v-model="courseForm.hours" :min="16" :max="200" />
        </el-form-item>
        <el-form-item label="授课教师" prop="teacher">
          <el-input v-model="courseForm.teacher" />
        </el-form-item>
        <el-form-item label="所属院系" prop="department">
          <el-input v-model="courseForm.department" />
        </el-form-item>
        <el-form-item label="学期" prop="semester">
          <el-input v-model="courseForm.semester" />
        </el-form-item>
        <el-form-item label="容量" prop="capacity">
          <el-input-number v-model="courseForm.capacity" :min="10" :max="200" />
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
import { ref, computed } from 'vue'
import { ElMessage } from 'element-plus'

// 模拟课程数据
const courses = ref([
  {
    id: 'CS101',
    name: '计算机基础',
    credit: 3,
    hours: 48,
    teacher: '张教授',
    department: '计算机学院',
    semester: '2023-2024学年第一学期',
    capacity: 120
  },
  {
    id: 'MA101',
    name: '高等数学',
    credit: 4,
    hours: 64,
    teacher: '李教授',
    department: '数学学院',
    semester: '2023-2024学年第一学期',
    capacity: 150
  },
  {
    id: 'EN101',
    name: '大学英语',
    credit: 4,
    hours: 64,
    teacher: '王教授',
    department: '外语学院',
    semester: '2023-2024学年第一学期',
    capacity: 100
  }
])

const searchQuery = ref('')
const currentPage = ref(1)
const pageSize = ref(10)

// 计算过滤后的课程列表
const filteredCourses = computed(() => {
  if (!searchQuery.value) {
    return courses.value
  }
  return courses.value.filter(course => 
    course.name.includes(searchQuery.value) || 
    course.id.includes(searchQuery.value)
  )
})

// 对话框相关
const dialogVisible = ref(false)
const dialogTitle = ref('添加课程')
const isEdit = ref(false)
const courseFormRef = ref(null)

const courseForm = ref({
  id: '',
  name: '',
  credit: 3,
  hours: 48,
  teacher: '',
  department: '',
  semester: '',
  capacity: 100
})

const rules = {
  id: [
    { required: true, message: '请输入课程号', trigger: 'blur' }
  ],
  name: [
    { required: true, message: '请输入课程名称', trigger: 'blur' }
  ],
  credit: [
    { required: true, message: '请输入学分', trigger: 'blur' }
  ],
  hours: [
    { required: true, message: '请输入课时', trigger: 'blur' }
  ],
  teacher: [
    { required: true, message: '请输入授课教师', trigger: 'blur' }
  ],
  department: [
    { required: true, message: '请输入所属院系', trigger: 'blur' }
  ],
  semester: [
    { required: true, message: '请输入学期', trigger: 'blur' }
  ],
  capacity: [
    { required: true, message: '请输入容量', trigger: 'blur' }
  ]
}

// 处理添加课程
const handleAddCourse = () => {
  dialogTitle.value = '添加课程'
  isEdit.value = false
  courseForm.value = {
    id: '',
    name: '',
    credit: 3,
    hours: 48,
    teacher: '',
    department: '',
    semester: '',
    capacity: 100
  }
  dialogVisible.value = true
}

// 处理编辑课程
const handleEditCourse = (course) => {
  dialogTitle.value = '编辑课程'
  isEdit.value = true
  courseForm.value = { ...course }
  dialogVisible.value = true
}

// 处理删除课程
const handleDeleteCourse = (id) => {
  ElMessage.confirm('确定要删除该课程吗？', '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(() => {
    const index = courses.value.findIndex(course => course.id === id)
    if (index !== -1) {
      courses.value.splice(index, 1)
      ElMessage.success('删除成功')
    }
  }).catch(() => {
    // 取消删除
  })
}

// 处理提交
const handleSubmit = async () => {
  await courseFormRef.value.validate((valid) => {
    if (valid) {
      if (isEdit.value) {
        // 编辑课程
        const index = courses.value.findIndex(course => course.id === courseForm.value.id)
        if (index !== -1) {
          courses.value[index] = { ...courseForm.value }
          ElMessage.success('编辑成功')
        }
      } else {
        // 添加课程
        courses.value.push({ ...courseForm.value })
        ElMessage.success('添加成功')
      }
      dialogVisible.value = false
    }
  })
}
</script>

<style scoped>
.courses-management {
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

.courses-card {
  border-radius: 8px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.08);
}

.pagination {
  margin-top: 20px;
  display: flex;
  justify-content: flex-end;
}

.dialog-footer {
  width: 100%;
  display: flex;
  justify-content: flex-end;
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
