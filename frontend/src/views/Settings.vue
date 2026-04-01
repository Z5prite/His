<template>
  <div class="settings-container">
    <el-card class="settings-card">
      <template #header>
        <div class="card-header">
          <el-icon><Setting /></el-icon>
          <span class="header-title">系统设置</span>
        </div>
      </template>
      
      <el-tabs v-model="activeTab" class="settings-tabs">
        <el-tab-pane label="个人设置" name="personal">
          <div class="settings-content">
            <h3 class="section-title">个人偏好设置</h3>
            <el-form :model="personalSettings" label-width="120px" class="settings-form">
              <el-form-item label="语言">
                <el-select v-model="personalSettings.language" placeholder="选择语言">
                  <el-option label="简体中文" value="zh-CN" />
                  <el-option label="English" value="en-US" />
                </el-select>
              </el-form-item>
              <el-form-item label="主题">
                <el-select v-model="personalSettings.theme" placeholder="选择主题">
                  <el-option label="默认主题" value="default" />
                  <el-option label="暗色主题" value="dark" />
                  <el-option label="蓝色主题" value="blue" />
                </el-select>
              </el-form-item>
              <el-form-item label="时区">
                <el-select v-model="personalSettings.timezone" placeholder="选择时区">
                  <el-option label="中国标准时间 (UTC+8)" value="Asia/Shanghai" />
                  <el-option label="美国东部时间 (UTC-5)" value="America/New_York" />
                  <el-option label="格林威治标准时间 (UTC+0)" value="Europe/London" />
                </el-select>
              </el-form-item>
              <el-form-item label="通知提醒">
                <el-switch v-model="personalSettings.notifications" />
              </el-form-item>
              <el-form-item label="自动保存">
                <el-switch v-model="personalSettings.autoSave" />
              </el-form-item>
              <el-form-item>
                <el-button type="primary" @click="savePersonalSettings">保存设置</el-button>
              </el-form-item>
            </el-form>
          </div>
        </el-tab-pane>
        
        <el-tab-pane label="安全设置" name="security">
          <div class="settings-content">
            <h3 class="section-title">账户安全</h3>
            <el-form label-width="120px" class="settings-form">
              <el-form-item label="当前密码">
                <el-input type="password" v-model="securitySettings.currentPassword" placeholder="输入当前密码" />
              </el-form-item>
              <el-form-item label="新密码">
                <el-input type="password" v-model="securitySettings.newPassword" placeholder="输入新密码" />
              </el-form-item>
              <el-form-item label="确认新密码">
                <el-input type="password" v-model="securitySettings.confirmPassword" placeholder="确认新密码" />
              </el-form-item>
              <el-form-item>
                <el-button type="primary" @click="changePassword">修改密码</el-button>
              </el-form-item>
            </el-form>
            
            <div class="security-info">
              <h4 class="info-title">登录历史</h4>
              <el-table :data="loginHistory" style="width: 100%">
                <el-table-column prop="time" label="登录时间" width="200" />
                <el-table-column prop="ip" label="IP地址" width="180" />
                <el-table-column prop="device" label="设备" />
                <el-table-column prop="status" label="状态" width="100">
                  <template #default="scope">
                    <el-tag :type="scope.row.status === '成功' ? 'success' : 'danger'">
                      {{ scope.row.status }}
                    </el-tag>
                  </template>
                </el-table-column>
              </el-table>
            </div>
          </div>
        </el-tab-pane>
        
        <el-tab-pane label="系统配置" name="system">
          <div class="settings-content">
            <h3 class="section-title">系统参数配置</h3>
            <el-form :model="systemSettings" label-width="150px" class="settings-form">
              <el-form-item label="自动锁定时间">
                <el-input-number v-model="systemSettings.lockTime" :min="5" :max="60" :step="5" />
                <span class="unit">分钟</span>
              </el-form-item>
              <el-form-item label="数据备份频率">
                <el-select v-model="systemSettings.backupFrequency" placeholder="选择备份频率">
                  <el-option label="每天" value="daily" />
                  <el-option label="每周" value="weekly" />
                  <el-option label="每月" value="monthly" />
                </el-select>
              </el-form-item>
              <el-form-item label="最大上传文件大小">
                <el-input-number v-model="systemSettings.maxFileSize" :min="1" :max="100" :step="1" />
                <span class="unit">MB</span>
              </el-form-item>
              <el-form-item label="启用日志记录">
                <el-switch v-model="systemSettings.enableLogging" />
              </el-form-item>
              <el-form-item>
                <el-button type="primary" @click="saveSystemSettings">保存配置</el-button>
              </el-form-item>
            </el-form>
          </div>
        </el-tab-pane>
      </el-tabs>
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { safeLocalStorageGet, safeLocalStorageSet } from '@/utils/security'

const activeTab = ref('personal')

const personalSettings = ref({
  language: 'zh-CN',
  theme: 'default',
  timezone: 'Asia/Shanghai',
  notifications: true,
  autoSave: true
})

const securitySettings = ref({
  currentPassword: '',
  newPassword: '',
  confirmPassword: ''
})

const systemSettings = ref({
  lockTime: 30,
  backupFrequency: 'daily',
  maxFileSize: 10,
  enableLogging: true
})

const loginHistory = ref([
  {
    time: '2024-01-15 14:30',
    ip: '192.168.1.100',
    device: 'Chrome on Windows 10',
    status: '成功'
  },
  {
    time: '2024-01-14 10:15',
    ip: '192.168.1.100',
    device: 'Firefox on Windows 10',
    status: '成功'
  },
  {
    time: '2024-01-13 09:45',
    ip: '192.168.1.101',
    device: 'Safari on macOS',
    status: '成功'
  }
])

const savePersonalSettings = () => {
  // 保存个人设置到本地存储
  safeLocalStorageSet('personalSettings', personalSettings.value)
  ElMessage.success('个人设置保存成功')
}

const changePassword = () => {
  if (!securitySettings.value.currentPassword) {
    ElMessage.error('请输入当前密码')
    return
  }
  if (!securitySettings.value.newPassword) {
    ElMessage.error('请输入新密码')
    return
  }
  if (securitySettings.value.newPassword !== securitySettings.value.confirmPassword) {
    ElMessage.error('两次输入的密码不一致')
    return
  }
  ElMessage.success('密码修改成功')
  // 清空表单
  securitySettings.value = {
    currentPassword: '',
    newPassword: '',
    confirmPassword: ''
  }
}

const saveSystemSettings = () => {
  // 保存系统配置到本地存储
  safeLocalStorageSet('systemSettings', systemSettings.value)
  ElMessage.success('系统配置保存成功')
}

onMounted(() => {
  // 从本地存储加载设置
  const savedPersonalSettings = safeLocalStorageGet('personalSettings')
  if (savedPersonalSettings) {
    personalSettings.value = { ...personalSettings.value, ...savedPersonalSettings }
  }
  
  const savedSystemSettings = safeLocalStorageGet('systemSettings')
  if (savedSystemSettings) {
    systemSettings.value = { ...systemSettings.value, ...savedSystemSettings }
  }
})
</script>

<style scoped>
.settings-container {
  display: flex;
  flex-direction: column;
  gap: 24px;
}

.settings-card {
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

.settings-tabs {
  margin-top: 20px;
}

.settings-content {
  padding: 20px 0;
}

.section-title {
  font-size: 18px;
  font-weight: bold;
  color: var(--text-primary);
  margin-bottom: 20px;
  padding-bottom: 10px;
  border-bottom: 1px solid var(--border-color);
}

.settings-form {
  margin-bottom: 30px;
}

.unit {
  margin-left: 10px;
  color: var(--text-secondary);
  font-size: 14px;
}

.security-info {
  margin-top: 30px;
}

.info-title {
  font-size: 16px;
  font-weight: bold;
  color: var(--text-primary);
  margin-bottom: 15px;
}

/* 动画效果 */
.settings-card {
  transition: all 0.3s ease;
  
  &:hover {
    box-shadow: 0 4px 16px rgba(0, 0, 0, 0.15);
    transform: translateY(-2px);
  }
}

.settings-content {
  animation: fadeIn 0.5s ease-in-out;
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

/* 响应式设计 */
@media (max-width: 768px) {
  .settings-form {
    label-width: 100px;
  }
  
  .section-title {
    font-size: 16px;
  }
  
  .info-title {
    font-size: 14px;
  }
}
</style>