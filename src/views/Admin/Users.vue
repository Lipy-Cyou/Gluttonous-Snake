<template>
  <div class="users-management">
    <h2 class="page-title">用户管理</h2>
    <!-- 操作栏 -->
    <div class="action-bar">
      <el-button type="primary" @click="handleAddUser">
        <el-icon><i-ep-plus /></el-icon>
        添加用户
      </el-button>
      <el-input
        v-model="searchQuery"
        placeholder="搜索用户名或姓名"
        class="search-input"
        prefix-icon="el-icon-search"
      />
    </div>
    <!-- 用户列表 -->
    <el-card class="users-card">
      <el-table :data="filteredUsers" style="width: 100%">
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="username" label="用户名" width="120" />
        <el-table-column prop="name" label="姓名" width="120" />
        <el-table-column prop="role" label="角色" width="120">
          <template #default="scope">
            <el-tag :type="getRoleType(scope.row.role)">
              {{ getRoleName(scope.row.role) }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="email" label="邮箱" />
        <el-table-column prop="phone" label="电话" width="150" />
        <el-table-column prop="status" label="状态" width="100">
          <template #default="scope">
            <el-switch
              v-model="scope.row.status"
              active-text="启用"
              inactive-text="禁用"
            />
          </template>
        </el-table-column>
        <el-table-column label="操作" width="150" fixed="right">
          <template #default="scope">
            <el-button size="small" @click="handleEditUser(scope.row)">
              编辑
            </el-button>
            <el-button size="small" type="danger" @click="handleDeleteUser(scope.row.id)">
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
          :total="filteredUsers.length"
        />
      </div>
    </el-card>

    <!-- 添加/编辑用户对话框 -->
    <el-dialog
      v-model="dialogVisible"
      :title="dialogTitle"
      width="500px"
    >
      <el-form :model="userForm" :rules="rules" ref="userFormRef" label-width="80px">
        <el-form-item label="用户名" prop="username">
          <el-input v-model="userForm.username" :disabled="isEdit" />
        </el-form-item>
        <el-form-item label="姓名" prop="name">
          <el-input v-model="userForm.name" />
        </el-form-item>
        <el-form-item label="密码" prop="password" v-if="!isEdit">
          <el-input v-model="userForm.password" type="password" show-password />
        </el-form-item>
        <el-form-item label="角色" prop="role">
          <el-select v-model="userForm.role" placeholder="请选择角色">
            <el-option label="管理员" value="admin" />
            <el-option label="教师" value="teacher" />
            <el-option label="学生" value="student" />
          </el-select>
        </el-form-item>
        <el-form-item label="邮箱" prop="email">
          <el-input v-model="userForm.email" />
        </el-form-item>
        <el-form-item label="电话" prop="phone">
          <el-input v-model="userForm.phone" />
        </el-form-item>
        <el-form-item label="状态" prop="status">
          <el-switch v-model="userForm.status" />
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

// 模拟用户数据
const users = ref([
  {
    id: 1,
    username: 'admin',
    name: '系统管理员',
    password: '123456',
    role: 'admin',
    email: 'admin@example.com',
    phone: '13800138000',
    status: true
  },
  {
    id: 2,
    username: 'teacher',
    name: '张老师',
    password: '123456',
    role: 'teacher',
    email: 'teacher@example.com',
    phone: '13900139000',
    status: true
  },
  {
    id: 3,
    username: 'student',
    name: '李四',
    password: '123456',
    role: 'student',
    email: 'student@example.com',
    phone: '13700137000',
    status: true
  }
])

const searchQuery = ref('')
const currentPage = ref(1)
const pageSize = ref(10)

// 计算过滤后的用户列表
const filteredUsers = computed(() => {
  if (!searchQuery.value) {
    return users.value
  }
  return users.value.filter(user => 
    user.username.includes(searchQuery.value) || 
    user.name.includes(searchQuery.value)
  )
})

// 获取角色类型
const getRoleType = (role) => {
  switch (role) {
    case 'admin': return 'danger'
    case 'teacher': return 'warning'
    case 'student': return 'success'
    default: return ''
  }
}

// 获取角色名称
const getRoleName = (role) => {
  switch (role) {
    case 'admin': return '管理员'
    case 'teacher': return '教师'
    case 'student': return '学生'
    default: return ''
  }
}

// 对话框相关
const dialogVisible = ref(false)
const dialogTitle = ref('添加用户')
const isEdit = ref(false)
const userFormRef = ref(null)

const userForm = ref({
  id: 0,
  username: '',
  name: '',
  password: '',
  role: 'student',
  email: '',
  phone: '',
  status: true
})

const rules = {
  username: [
    { required: true, message: '请输入用户名', trigger: 'blur' }
  ],
  name: [
    { required: true, message: '请输入姓名', trigger: 'blur' }
  ],
  password: [
    { required: true, message: '请输入密码', trigger: 'blur' }
  ],
  role: [
    { required: true, message: '请选择角色', trigger: 'change' }
  ],
  email: [
    { required: true, message: '请输入邮箱', trigger: 'blur' },
    { type: 'email', message: '请输入正确的邮箱格式', trigger: 'blur' }
  ],
  phone: [
    { required: true, message: '请输入电话', trigger: 'blur' }
  ]
}

// 处理添加用户
const handleAddUser = () => {
  dialogTitle.value = '添加用户'
  isEdit.value = false
  userForm.value = {
    id: 0,
    username: '',
    name: '',
    password: '',
    role: 'student',
    email: '',
    phone: '',
    status: true
  }
  dialogVisible.value = true
}

// 处理编辑用户
const handleEditUser = (user) => {
  dialogTitle.value = '编辑用户'
  isEdit.value = true
  userForm.value = { ...user }
  dialogVisible.value = true
}

// 处理删除用户
const handleDeleteUser = (id) => {
  ElMessage.confirm('确定要删除该用户吗？', '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(() => {
    const index = users.value.findIndex(user => user.id === id)
    if (index !== -1) {
      users.value.splice(index, 1)
      ElMessage.success('删除成功')
    }
  }).catch(() => {
    // 取消删除
  })
}

// 处理提交
const handleSubmit = async () => {
  await userFormRef.value.validate((valid) => {
    if (valid) {
      if (isEdit.value) {
        // 编辑用户
        const index = users.value.findIndex(user => user.id === userForm.value.id)
        if (index !== -1) {
          users.value[index] = { ...userForm.value }
          ElMessage.success('编辑成功')
        }
      } else {
        // 添加用户
        const newUser = {
          ...userForm.value,
          id: users.value.length + 1
        }
        users.value.push(newUser)
        ElMessage.success('添加成功')
      }
      dialogVisible.value = false
    }
  })
}
</script>

<style scoped>
.users-management {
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

.users-card {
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
