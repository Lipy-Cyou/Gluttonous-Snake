<template>
  <div class="student-profile">
    <h2 class="page-title">个人信息</h2>
    <!-- 个人信息卡片 -->
    <el-card class="profile-card">
      <template #header>
        <div class="card-header">
          <span>基本信息</span>
          <el-button type="primary" size="small" @click="handleEditProfile">
            <el-icon><i-ep-edit /></el-icon>
            编辑
          </el-button>
        </div>
      </template>
      <div class="profile-content">
        <div class="profile-item">
          <span class="profile-label">姓名：</span>
          <span class="profile-value">{{ profile.name }}</span>
        </div>
        <div class="profile-item">
          <span class="profile-label">学号：</span>
          <span class="profile-value">{{ profile.studentId }}</span>
        </div>
        <div class="profile-item">
          <span class="profile-label">性别：</span>
          <span class="profile-value">{{ profile.gender === 'male' ? '男' : '女' }}</span>
        </div>
        <div class="profile-item">
          <span class="profile-label">年龄：</span>
          <span class="profile-value">{{ profile.age }}</span>
        </div>
        <div class="profile-item">
          <span class="profile-label">院系：</span>
          <span class="profile-value">{{ profile.department }}</span>
        </div>
        <div class="profile-item">
          <span class="profile-label">专业：</span>
          <span class="profile-value">{{ profile.major }}</span>
        </div>
        <div class="profile-item">
          <span class="profile-label">班级：</span>
          <span class="profile-value">{{ profile.class }}</span>
        </div>
        <div class="profile-item">
          <span class="profile-label">邮箱：</span>
          <span class="profile-value">{{ profile.email }}</span>
        </div>
        <div class="profile-item">
          <span class="profile-label">电话：</span>
          <span class="profile-value">{{ profile.phone }}</span>
        </div>
        <div class="profile-item">
          <span class="profile-label">入学时间：</span>
          <span class="profile-value">{{ profile.enrollmentDate }}</span>
        </div>
      </div>
    </el-card>
    <!-- 编辑个人信息对话框 -->
    <el-dialog
      v-model="dialogVisible"
      title="编辑个人信息"
      width="500px"
    >
      <el-form :model="profileForm" :rules="rules" ref="profileFormRef" label-width="80px">
        <el-form-item label="姓名" prop="name">
          <el-input v-model="profileForm.name" />
        </el-form-item>
        <el-form-item label="性别" prop="gender">
          <el-radio-group v-model="profileForm.gender">
            <el-radio label="male">男</el-radio>
            <el-radio label="female">女</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="年龄" prop="age">
          <el-input-number v-model="profileForm.age" :min="16" :max="30" />
        </el-form-item>
        <el-form-item label="邮箱" prop="email">
          <el-input v-model="profileForm.email" />
        </el-form-item>
        <el-form-item label="电话" prop="phone">
          <el-input v-model="profileForm.phone" />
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
import { ref, reactive } from 'vue'
import { ElMessage } from 'element-plus'

// 个人信息
const profile = reactive({
  name: '学生',
  studentId: '2023001',
  gender: 'male',
  age: 20,
  department: '计算机学院',
  major: '计算机科学与技术',
  class: '计科2301',
  email: 'student@example.com',
  phone: '13800138000',
  enrollmentDate: '2023-09-01'
})

// 对话框相关
const dialogVisible = ref(false)
const profileFormRef = ref(null)

const profileForm = reactive({
  name: '',
  gender: 'male',
  age: 20,
  email: '',
  phone: ''
})

const rules = {
  name: [
    { required: true, message: '请输入姓名', trigger: 'blur' }
  ],
  gender: [
    { required: true, message: '请选择性别', trigger: 'change' }
  ],
  age: [
    { required: true, message: '请输入年龄', trigger: 'blur' }
  ],
  email: [
    { required: true, message: '请输入邮箱', trigger: 'blur' },
    { type: 'email', message: '请输入正确的邮箱格式', trigger: 'blur' }
  ],
  phone: [
    { required: true, message: '请输入电话', trigger: 'blur' }
  ]
}

// 处理编辑个人信息
const handleEditProfile = () => {
  // 复制当前信息到表单
  profileForm.name = profile.name
  profileForm.gender = profile.gender
  profileForm.age = profile.age
  profileForm.email = profile.email
  profileForm.phone = profile.phone
  dialogVisible.value = true
}

// 处理提交
const handleSubmit = async () => {
  await profileFormRef.value.validate((valid) => {
    if (valid) {
      // 更新个人信息
      profile.name = profileForm.name
      profile.gender = profileForm.gender
      profile.age = profileForm.age
      profile.email = profileForm.email
      profile.phone = profileForm.phone
      ElMessage.success('编辑成功')
      dialogVisible.value = false
    }
  })
}
</script>

<style scoped>
.student-profile {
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
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.profile-content {
  padding: 20px 0;
}

.profile-item {
  display: flex;
  margin-bottom: 15px;
  align-items: center;
}

.profile-label {
  width: 100px;
  font-size: 14px;
  color: #606266;
  font-weight: 500;
}

.profile-value {
  font-size: 14px;
  color: #303133;
}

.dialog-footer {
  width: 100%;
  display: flex;
  justify-content: flex-end;
}

@media (max-width: 768px) {
  .profile-item {
    flex-direction: column;
    align-items: flex-start;
  }
  
  .profile-label {
    margin-bottom: 5px;
  }
}
</style>
