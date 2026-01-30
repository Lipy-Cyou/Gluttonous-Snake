<template>
  <div class="students-management">
    <h2 class="page-title">学生管理</h2>
    <!-- 操作栏 -->
    <div class="action-bar">
      <el-button type="primary" @click="handleAddStudent">
        <el-icon><i-ep-plus /></el-icon>
        添加学生
      </el-button>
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
        <el-table-column prop="id" label="学号" width="120" />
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
        <el-table-column label="操作" width="150" fixed="right">
          <template #default="scope">
            <el-button size="small" @click="handleEditStudent(scope.row)">
              编辑
            </el-button>
            <el-button size="small" type="danger" @click="handleDeleteStudent(scope.row.id)">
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
          :total="filteredStudents.length"
        />
      </div>
    </el-card>

    <!-- 添加/编辑学生对话框 -->
    <el-dialog
      v-model="dialogVisible"
      :title="dialogTitle"
      width="500px"
    >
      <el-form :model="studentForm" :rules="rules" ref="studentFormRef" label-width="80px">
        <el-form-item label="学号" prop="id">
          <el-input v-model="studentForm.id" :disabled="isEdit" />
        </el-form-item>
        <el-form-item label="姓名" prop="name">
          <el-input v-model="studentForm.name" />
        </el-form-item>
        <el-form-item label="性别" prop="gender">
          <el-radio-group v-model="studentForm.gender">
            <el-radio label="male">男</el-radio>
            <el-radio label="female">女</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="年龄" prop="age">
          <el-input-number v-model="studentForm.age" :min="10" :max="50" />
        </el-form-item>
        <el-form-item label="院系" prop="department">
          <el-input v-model="studentForm.department" />
        </el-form-item>
        <el-form-item label="专业" prop="major">
          <el-input v-model="studentForm.major" />
        </el-form-item>
        <el-form-item label="班级" prop="class">
          <el-input v-model="studentForm.class" />
        </el-form-item>
        <el-form-item label="邮箱" prop="email">
          <el-input v-model="studentForm.email" />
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

// 模拟学生数据
const students = ref([
  {
    id: '2023001',
    name: '张三',
    gender: 'male',
    age: 20,
    department: '计算机学院',
    major: '计算机科学与技术',
    class: '计科2301',
    email: 'zhangsan@example.com'
  },
  {
    id: '2023002',
    name: '李四',
    gender: 'female',
    age: 19,
    department: '计算机学院',
    major: '软件工程',
    class: '软工2302',
    email: 'lisi@example.com'
  },
  {
    id: '2023003',
    name: '王五',
    gender: 'male',
    age: 21,
    department: '电子工程学院',
    major: '电子信息工程',
    class: '电信2301',
    email: 'wangwu@example.com'
  }
])

const searchQuery = ref('')
const currentPage = ref(1)
const pageSize = ref(10)

// 计算过滤后的学生列表
const filteredStudents = computed(() => {
  if (!searchQuery.value) {
    return students.value
  }
  return students.value.filter(student => 
    student.name.includes(searchQuery.value) || 
    student.id.includes(searchQuery.value)
  )
})

// 对话框相关
const dialogVisible = ref(false)
const dialogTitle = ref('添加学生')
const isEdit = ref(false)
const studentFormRef = ref(null)

const studentForm = ref({
  id: '',
  name: '',
  gender: 'male',
  age: 18,
  department: '',
  major: '',
  class: '',
  email: ''
})

const rules = {
  id: [
    { required: true, message: '请输入学号', trigger: 'blur' }
  ],
  name: [
    { required: true, message: '请输入姓名', trigger: 'blur' }
  ],
  gender: [
    { required: true, message: '请选择性别', trigger: 'change' }
  ],
  age: [
    { required: true, message: '请输入年龄', trigger: 'blur' }
  ],
  department: [
    { required: true, message: '请输入院系', trigger: 'blur' }
  ],
  major: [
    { required: true, message: '请输入专业', trigger: 'blur' }
  ],
  class: [
    { required: true, message: '请输入班级', trigger: 'blur' }
  ],
  email: [
    { required: true, message: '请输入邮箱', trigger: 'blur' },
    { type: 'email', message: '请输入正确的邮箱格式', trigger: 'blur' }
  ]
}

// 处理添加学生
const handleAddStudent = () => {
  dialogTitle.value = '添加学生'
  isEdit.value = false
  studentForm.value = {
    id: '',
    name: '',
    gender: 'male',
    age: 18,
    department: '',
    major: '',
    class: '',
    email: ''
  }
  dialogVisible.value = true
}

// 处理编辑学生
const handleEditStudent = (student) => {
  dialogTitle.value = '编辑学生'
  isEdit.value = true
  studentForm.value = { ...student }
  dialogVisible.value = true
}

// 处理删除学生
const handleDeleteStudent = (id) => {
  ElMessage.confirm('确定要删除该学生吗？', '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(() => {
    const index = students.value.findIndex(student => student.id === id)
    if (index !== -1) {
      students.value.splice(index, 1)
      ElMessage.success('删除成功')
    }
  }).catch(() => {
    // 取消删除
  })
}

// 处理提交
const handleSubmit = async () => {
  await studentFormRef.value.validate((valid) => {
    if (valid) {
      if (isEdit.value) {
        // 编辑学生
        const index = students.value.findIndex(student => student.id === studentForm.value.id)
        if (index !== -1) {
          students.value[index] = { ...studentForm.value }
          ElMessage.success('编辑成功')
        }
      } else {
        // 添加学生
        students.value.push({ ...studentForm.value })
        ElMessage.success('添加成功')
      }
      dialogVisible.value = false
    }
  })
}
</script>

<style scoped>
.students-management {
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

.students-card {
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
