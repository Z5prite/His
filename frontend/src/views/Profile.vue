<template>
  <div class="profile-container">
    <el-card class="profile-card">
      <template #header>
        <div class="card-header">
          <el-icon><User /></el-icon>
          <span class="header-title">个人中心</span>
        </div>
      </template>
      
      <div class="profile-content">
        <!-- 查看模式 -->
        <div v-if="!isEditing" class="profile-basic">
          <div class="avatar-section">
            <el-avatar :size="100" :src="userInfo.avatar || ''" class="profile-avatar">
              {{ userInfo.username ? userInfo.username.charAt(0) : 'U' }}
            </el-avatar>
            <h2 class="user-name">{{ userInfo.username || '管理员' }}</h2>
            <p class="user-role">{{ userInfo.role || '系统管理员' }}</p>
          </div>
          
          <div class="info-section">
            <el-descriptions :column="2" border>
              <el-descriptions-item label="用户ID">{{ userInfo.id || '-' }}</el-descriptions-item>
              <el-descriptions-item label="姓名">{{ userInfo.name || '-' }}</el-descriptions-item>
              <el-descriptions-item label="部门">{{ userInfo.department || '-' }}</el-descriptions-item>
              <el-descriptions-item label="职位">{{ userInfo.position || '-' }}</el-descriptions-item>
              <el-descriptions-item label="邮箱">{{ userInfo.email || '-' }}</el-descriptions-item>
              <el-descriptions-item label="电话">{{ userInfo.phone || '-' }}</el-descriptions-item>
              <el-descriptions-item label="个人简介" :span="2">{{ userInfo.bio || '-' }}</el-descriptions-item>
              <el-descriptions-item label="创建时间" :span="2">{{ userInfo.createTime || '-' }}</el-descriptions-item>
            </el-descriptions>
          </div>
        </div>
        
        <!-- 编辑模式 -->
        <div v-else class="edit-form-section">
          <el-form
            :model="editForm"
            :rules="rules"
            ref="editFormRef"
            label-width="120px"
            class="edit-form"
          >
            <el-form-item label="姓名" prop="name">
              <el-input v-model="editForm.name" placeholder="请输入姓名" />
            </el-form-item>
            <el-form-item label="部门" prop="department">
              <el-input v-model="editForm.department" placeholder="请输入部门" />
            </el-form-item>
            <el-form-item label="职位" prop="position">
              <el-input v-model="editForm.position" placeholder="请输入职位" />
            </el-form-item>
            <el-form-item label="邮箱" prop="email">
              <el-input v-model="editForm.email" placeholder="请输入邮箱" type="email" />
            </el-form-item>
            <el-form-item label="电话" prop="phone">
              <el-input v-model="editForm.phone" placeholder="请输入电话" />
            </el-form-item>
            <el-form-item label="个人简介" prop="bio">
              <el-input v-model="editForm.bio" placeholder="请输入个人简介" type="textarea" :rows="3" />
            </el-form-item>
            <el-form-item label="头像">
              <el-upload
                class="avatar-uploader"
                action="#"
                :show-file-list="false"
                :on-change="handleAvatarChange"
                :before-upload="beforeAvatarUpload"
              >
                <el-avatar :size="80" :src="editForm.avatar || ''" class="upload-avatar">
                  {{ editForm.username ? editForm.username.charAt(0) : 'U' }}
                </el-avatar>
                <div class="upload-text">点击更换头像</div>
              </el-upload>
            </el-form-item>
            <el-form-item>
              <el-button type="primary" @click="saveProfile" :loading="saving">保存修改</el-button>
              <el-button @click="cancelEdit">取消</el-button>
            </el-form-item>
          </el-form>
        </div>
        
        <div v-if="!isEditing" class="profile-actions">
          <el-button type="primary" @click="handleEditProfile">
            <el-icon><Edit /></el-icon>
            编辑资料
          </el-button>
          <el-button @click="handleChangePassword">
            <el-icon><Lock /></el-icon>
            修改密码
          </el-button>
        </div>
      </div>
    </el-card>
    
    <el-card class="activity-card">
      <template #header>
        <div class="card-header">
          <el-icon><Timer /></el-icon>
          <span class="header-title">最近活动</span>
        </div>
      </template>
      
      <div class="activity-list">
        <el-empty v-if="activities.length === 0" description="暂无活动记录" />
        <el-timeline v-else>
          <el-timeline-item
            v-for="(activity, index) in activities"
            :key="index"
            :timestamp="activity.time"
            :type="activity.type"
            :icon="activity.icon"
          >
            {{ activity.content }}
          </el-timeline-item>
        </el-timeline>
      </div>
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage, ElForm } from 'element-plus'
import { safeLocalStorageGet, safeLocalStorageSet } from '@/utils/security'

const userInfo = ref({
  id: '',
  username: '',
  name: '',
  role: '',
  department: '',
  position: '',
  email: '',
  phone: '',
  bio: '',
  avatar: '',
  createTime: ''
})

const activities = ref([
  {
    time: '2024-01-15 14:30',
    type: 'primary',
    icon: 'User',
    content: '登录系统'
  },
  {
    time: '2024-01-14 10:15',
    type: 'success',
    icon: 'Edit',
    content: '修改了用户资料'
  },
  {
    time: '2024-01-13 09:45',
    type: 'info',
    icon: 'Document',
    content: '查看了患者病历'
  }
])

// 编辑状态
const isEditing = ref(false)
const saving = ref(false)
const editFormRef = ref(null)

// 编辑表单
const editForm = ref({
  id: '',
  username: '',
  name: '',
  department: '',
  position: '',
  email: '',
  phone: '',
  bio: '',
  avatar: ''
})

// 表单验证规则
const rules = {
  name: [
    { required: true, message: '请输入姓名', trigger: 'blur' },
    { min: 1, max: 20, message: '姓名长度在 1 到 20 个字符', trigger: 'blur' }
  ],
  email: [
    { required: true, message: '请输入邮箱', trigger: 'blur' },
    { type: 'email', message: '请输入正确的邮箱地址', trigger: 'blur' }
  ],
  phone: [
    { required: true, message: '请输入电话', trigger: 'blur' },
    { pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号码', trigger: 'blur' }
  ],
  department: [
    { required: true, message: '请输入部门', trigger: 'blur' }
  ],
  position: [
    { required: true, message: '请输入职位', trigger: 'blur' }
  ],
  bio: [
    { max: 200, message: '个人简介不超过 200 个字符', trigger: 'blur' }
  ]
}

const handleEditProfile = () => {
  // 进入编辑模式
  isEditing.value = true
  // 复制用户信息到编辑表单
  editForm.value = {
    ...userInfo.value
  }
}

const cancelEdit = () => {
  // 退出编辑模式
  isEditing.value = false
  // 重置表单
  if (editFormRef.value) {
    editFormRef.value.resetFields()
  }
}

const saveProfile = async () => {
  // 表单验证
  if (!editFormRef.value) return
  
  await editFormRef.value.validate(async (valid) => {
    if (valid) {
      saving.value = true
      try {
        // 模拟API调用
        await new Promise(resolve => setTimeout(resolve, 1000))
        
        // 更新用户信息
        userInfo.value = {
          ...editForm.value
        }
        
        // 保存到本地存储
        safeLocalStorageSet('user', userInfo.value)
        
        // 退出编辑模式
        isEditing.value = false
        
        // 显示成功消息
        ElMessage.success('资料保存成功')
        
        // 添加活动记录
        activities.value.unshift({
          time: new Date().toLocaleString('zh-CN'),
          type: 'success',
          icon: 'Edit',
          content: '修改了个人资料'
        })
      } catch (error) {
        ElMessage.error('保存失败，请稍后重试')
      } finally {
        saving.value = false
      }
    }
  })
}

const handleChangePassword = () => {
  ElMessage.info('修改密码功能待实现')
}

const handleAvatarChange = (file) => {
  // 模拟头像上传
  const reader = new FileReader()
  reader.readAsDataURL(file.raw)
  reader.onload = (e) => {
    editForm.value.avatar = e.target.result
  }
}

const beforeAvatarUpload = (file) => {
  const isJPG = file.type === 'image/jpeg' || file.type === 'image/png'
  const isLt2M = file.size / 1024 / 1024 < 2
  
  if (!isJPG) {
    ElMessage.error('只能上传 JPG/PNG 格式的图片')
    return false
  }
  if (!isLt2M) {
    ElMessage.error('图片大小不能超过 2MB')
    return false
  }
  return true
}

onMounted(() => {
  // 从本地存储获取用户信息
  const user = safeLocalStorageGet('user')
  if (user) {
    userInfo.value = {
      ...userInfo.value,
      id: user.id || '',
      username: user.username || '管理员',
      name: user.name || '',
      role: user.role || '系统管理员',
      department: user.department || '',
      position: user.position || '',
      email: user.email || '',
      phone: user.phone || '',
      bio: user.bio || '',
      avatar: user.avatar || '',
      createTime: user.createTime || ''
    }
  }
})
</script>

<style scoped>
.profile-container {
  display: flex;
  flex-direction: column;
  gap: 24px;
}

.profile-card {
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
  border-radius: 8px;
}

.card-header {
  display: flex;
  align-items: center;
  gap: 8px;
  font-size: 16px;
  font-weight: bold;
  color: var(--text-primary);
}

.profile-content {
  display: flex;
  flex-direction: column;
  gap: 24px;
}

.profile-basic {
  display: flex;
  gap: 40px;
  align-items: flex-start;
}

.avatar-section {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 16px;
  min-width: 200px;
}

.profile-avatar {
  border: 4px solid var(--primary-color);
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.15);
}

.user-name {
  font-size: 20px;
  font-weight: bold;
  color: var(--text-primary);
  margin: 0;
}

.user-role {
  font-size: 14px;
  color: var(--text-secondary);
  margin: 0;
}

.info-section {
  flex: 1;
}

.profile-actions {
  display: flex;
  gap: 16px;
  justify-content: flex-start;
}

/* 编辑表单样式 */
.edit-form-section {
  width: 100%;
}

.edit-form {
  background-color: #f9f9f9;
  padding: 20px;
  border-radius: 8px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.05);
}

.avatar-uploader {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 10px;
  cursor: pointer;
  transition: all 0.3s ease;
  
  &:hover {
    transform: translateY(-2px);
  }
}

.upload-avatar {
  border: 2px dashed var(--primary-color);
  transition: all 0.3s ease;
  
  &:hover {
    border-color: var(--primary-hover);
  }
}

.upload-text {
  font-size: 14px;
  color: var(--text-secondary);
  margin-top: 8px;
}

.activity-card {
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
  border-radius: 8px;
}

.activity-list {
  min-height: 200px;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .profile-basic {
    flex-direction: column;
    align-items: center;
    text-align: center;
  }
  
  .info-section {
    width: 100%;
  }
  
  .profile-actions {
    justify-content: center;
  }
  
  .edit-form {
    padding: 16px;
  }
  
  .edit-form :deep(.el-form-item__label) {
    width: 100px;
    font-size: 14px;
  }
  
  .edit-form :deep(.el-form-item__content) {
    margin-left: 110px !important;
  }
}

/* 动画效果 */
.profile-card,
.activity-card {
  transition: all 0.3s ease;
  
  &:hover {
    box-shadow: 0 4px 16px rgba(0, 0, 0, 0.15);
    transform: translateY(-2px);
  }
}

.avatar-section {
  animation: fadeIn 0.5s ease-in-out;
}

.info-section {
  animation: fadeIn 0.5s ease-in-out 0.2s both;
}

.profile-actions {
  animation: fadeIn 0.5s ease-in-out 0.4s both;
}

.activity-list {
  animation: fadeIn 0.5s ease-in-out 0.6s both;
}

.edit-form-section {
  animation: slideIn 0.5s ease-in-out;
}

@keyframes fadeIn {
  from {
    opacity: 0;
    transform: translateY(20px);
  }
  to {
    opacity: 1;
    transform: translateY(0);
  }
}

@keyframes slideIn {
  from {
    opacity: 0;
    transform: translateX(-20px);
  }
  to {
    opacity: 1;
    transform: translateX(0);
  }
}

/* 表单输入框样式 */
.edit-form :deep(.el-input__wrapper) {
  transition: all 0.3s ease;
  
  &:focus-within {
    box-shadow: 0 0 0 2px rgba(24, 144, 255, 0.2) !important;
  }
}

/* 按钮样式 */
.edit-form :deep(.el-button) {
  transition: all 0.3s ease;
  
  &:hover {
    transform: translateY(-1px);
    box-shadow: 0 2px 8px rgba(0, 0, 0, 0.15);
  }
}
</style>