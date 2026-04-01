<template>
  <el-container class="layout-container">
    <el-aside :width="sidebarWidth" class="aside" :class="{ 'aside-collapsed': isSidebarCollapsed }">
      <div class="logo" :class="{ 'logo-collapsed': isSidebarCollapsed }">
        <div v-if="!isSidebarCollapsed" class="logo-text">医院门诊管理系统</div>
        <div v-else class="logo-icon">HIS</div>
      </div>
      <el-menu
        :default-active="activeMenu"
        router
        :collapse="isSidebarCollapsed"
        :collapse-transition="false"
        background-color="var(--sidebar-bg)"
        text-color="var(--sidebar-text)"
        active-text-color="var(--sidebar-active)"
        class="sidebar-menu"
      >
        <el-menu-item index="/">
          <el-icon><HomeFilled /></el-icon>
          <template #title>
            <span>首页</span>
          </template>
        </el-menu-item>
        <el-menu-item index="/patient">
          <el-icon><User /></el-icon>
          <template #title>
            <span>患者管理</span>
          </template>
        </el-menu-item>
        <el-menu-item index="/registration">
          <el-icon><Document /></el-icon>
          <template #title>
            <span>挂号管理</span>
          </template>
        </el-menu-item>
        <el-menu-item index="/medicalRecord">
          <el-icon><Notebook /></el-icon>
          <template #title>
            <span>病历管理</span>
          </template>
        </el-menu-item>
        <el-menu-item index="/prescription">
          <el-icon><Tickets /></el-icon>
          <template #title>
            <span>处方管理</span>
          </template>
        </el-menu-item>
        <el-menu-item index="/inspection">
          <el-icon><Monitor /></el-icon>
          <template #title>
            <span>检查管理</span>
          </template>
        </el-menu-item>
        <el-menu-item index="/test">
          <el-icon><DataAnalysis /></el-icon>
          <template #title>
            <span>检验管理</span>
          </template>
        </el-menu-item>
        <el-menu-item index="/treatment">
          <el-icon><Operation /></el-icon>
          <template #title>
            <span>处置管理</span>
          </template>
        </el-menu-item>
        <el-menu-item index="/payment">
          <el-icon><Money /></el-icon>
          <template #title>
            <span>缴费管理</span>
          </template>
        </el-menu-item>
        <el-menu-item index="/medicine">
          <el-icon><Box /></el-icon>
          <template #title>
            <span>药品管理</span>
          </template>
        </el-menu-item>
        <el-menu-item index="/doctor">
          <el-icon><Avatar /></el-icon>
          <template #title>
            <span>医生管理</span>
          </template>
        </el-menu-item>
        <el-menu-item index="/department">
          <el-icon><OfficeBuilding /></el-icon>
          <template #title>
            <span>科室管理</span>
          </template>
        </el-menu-item>
        <el-menu-item index="/admin">
          <el-icon><Setting /></el-icon>
          <template #title>
            <span>系统管理</span>
          </template>
        </el-menu-item>
      </el-menu>
      <div class="sidebar-toggle" @click="toggleSidebar">
        <el-icon v-if="isSidebarCollapsed"><ArrowRight /></el-icon>
        <el-icon v-else><ArrowLeft /></el-icon>
      </div>
    </el-aside>
    <el-container>
      <el-header class="header">
        <div class="header-left">
          <el-breadcrumb separator="/" class="breadcrumb">
            <el-breadcrumb-item :to="{ path: '/' }">首页</el-breadcrumb-item>
            <el-breadcrumb-item v-for="(item, index) in breadcrumbItems" :key="index">
              {{ item }}
            </el-breadcrumb-item>
          </el-breadcrumb>
        </div>
        <div class="header-right">
          <el-dropdown trigger="click" class="user-dropdown">
            <div class="user-info">
              <el-avatar size="small" :src="userAvatar"></el-avatar>
              <span class="user-name">{{ userName }}</span>
              <el-icon class="dropdown-icon"><ArrowDown /></el-icon>
            </div>
            <template #dropdown>
              <el-dropdown-menu>
                <el-dropdown-item @click="handleProfile">
                  <el-icon><User /></el-icon>
                  <span>个人中心</span>
                </el-dropdown-item>
                <el-dropdown-item @click="handleSettings">
                  <el-icon><Setting /></el-icon>
                  <span>设置</span>
                </el-dropdown-item>
                <el-dropdown-item @click="handleLogout" divided>
                  <el-icon><SwitchButton /></el-icon>
                  <span>退出登录</span>
                </el-dropdown-item>
              </el-dropdown-menu>
            </template>
          </el-dropdown>
        </div>
      </el-header>
      <el-main class="main">
        <transition name="fade" mode="out-in">
          <router-view v-slot="{ Component }">
            <keep-alive>
              <component :is="Component" />
            </keep-alive>
          </router-view>
        </transition>
      </el-main>
    </el-container>
  </el-container>
</template>

<script setup>
import { ref, computed, watch, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { safeLocalStorageGet, safeLocalStorageRemove } from '@/utils/security'

const route = useRoute()
const router = useRouter()
const isSidebarCollapsed = ref(false)
const sidebarWidth = computed(() => isSidebarCollapsed.value ? '64px' : '200px')
const userName = ref('管理员')
const userAvatar = ref('')

const activeMenu = computed(() => route.path)

const breadcrumbItems = computed(() => {
  const path = route.path
  const items = []
  if (path === '/') {
    return items
  }
  const pathSegments = path.split('/').filter(Boolean)
  pathSegments.forEach(segment => {
    items.push(getBreadcrumbName(segment))
  })
  return items
})

const getBreadcrumbName = (segment) => {
  const nameMap = {
    patient: '患者管理',
    registration: '挂号管理',
    medicalRecord: '病历管理',
    prescription: '处方管理',
    inspection: '检查管理',
    test: '检验管理',
    treatment: '处置管理',
    payment: '缴费管理',
    medicine: '药品管理',
    doctor: '医生管理',
    department: '科室管理',
    admin: '系统管理',
    profile: '个人中心',
    settings: '系统设置'
  }
  return nameMap[segment] || segment
}

const toggleSidebar = () => {
  isSidebarCollapsed.value = !isSidebarCollapsed.value
}

const handleLogout = () => {
  // 清除本地存储的token和用户信息
  safeLocalStorageRemove('token')
  safeLocalStorageRemove('user')
  ElMessage.success('退出登录成功')
  // 跳转到登录页
  router.push('/login')
}

const handleProfile = () => {
  // 跳转到个人中心
  router.push('/profile')
}

const handleSettings = () => {
  // 跳转到设置页面
  router.push('/settings')
}

onMounted(() => {
  // 从本地存储获取用户信息
  const user = safeLocalStorageGet('user')
  if (user) {
    userName.value = user.username || '管理员'
  }
})
</script>

<style scoped>
.layout-container {
  height: 100vh;
  display: flex;
  overflow: hidden;
}

.aside {
  background-color: var(--sidebar-bg);
  transition: width 0.3s ease;
  position: relative;
  box-shadow: 2px 0 8px rgba(0, 0, 0, 0.1);
}

.logo {
  height: 60px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: var(--sidebar-text);
  font-size: 18px;
  font-weight: bold;
  border-bottom: 1px solid rgba(255, 255, 255, 0.1);
  transition: all 0.3s ease;
}

.logo-text {
  transition: all 0.3s ease;
}

.logo-collapsed .logo-text {
  display: none;
}

.logo-icon {
  display: none;
  font-size: 16px;
  font-weight: bold;
}

.logo-collapsed .logo-icon {
  display: block;
}

.sidebar-menu {
  border-right: none;
  height: calc(100vh - 60px);
}

.sidebar-menu .el-menu-item {
  height: 56px;
  line-height: 56px;
  margin: 0 12px;
  border-radius: 8px;
  transition: all 0.3s ease;
  
  &:hover {
    background-color: var(--sidebar-hover);
  }
  
  &.is-active {
    background-color: rgba(24, 144, 255, 0.2);
  }
}

.sidebar-toggle {
  position: absolute;
  top: 50%;
  right: -12px;
  transform: translateY(-50%);
  width: 24px;
  height: 24px;
  background-color: var(--sidebar-bg);
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  color: var(--sidebar-text);
  cursor: pointer;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.15);
  transition: all 0.3s ease;
  
  &:hover {
    background-color: var(--primary-color);
    color: white;
  }
}

.header {
  background-color: var(--header-bg);
  border-bottom: 1px solid var(--border-color);
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 0 24px;
  height: 60px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.08);
}

.header-left {
  display: flex;
  align-items: center;
}

.breadcrumb {
  font-size: 14px;
}

.header-right {
  display: flex;
  align-items: center;
  gap: 16px;
}

.user-dropdown {
  cursor: pointer;
}

.user-info {
  display: flex;
  align-items: center;
  gap: 8px;
  padding: 4px 12px;
  border-radius: 20px;
  transition: all 0.3s ease;
  
  &:hover {
    background-color: var(--background-light);
  }
}

.user-name {
  font-size: 14px;
  color: var(--text-secondary);
}

.dropdown-icon {
  font-size: 12px;
  color: var(--text-tertiary);
}

.main {
  background-color: var(--background-light);
  padding: 24px;
  overflow-y: auto;
  flex: 1;
}

/* 过渡动画 */
.fade-enter-active,
.fade-leave-active {
  transition: opacity 0.3s ease, transform 0.3s ease;
}

.fade-enter-from,
.fade-leave-to {
  opacity: 0;
  transform: translateY(10px);
}

/* 响应式设计 */
@media (max-width: 768px) {
  .aside {
    position: fixed;
    left: 0;
    top: 0;
    height: 100vh;
    z-index: 1000;
    transform: translateX(-100%);
    transition: transform 0.3s ease;
    
    &.aside-expanded {
      transform: translateX(0);
    }
  }
  
  .main {
    padding: 16px;
  }
  
  .header {
    padding: 0 16px;
  }
  
  .header-left {
    flex: 1;
  }
  
  .breadcrumb {
    font-size: 12px;
  }
  
  .user-name {
    display: none;
  }
  
  .sidebar-toggle {
    display: none;
  }
  
  .header-right {
    gap: 8px;
  }
}

/* 平板设备 */
@media (min-width: 769px) and (max-width: 1024px) {
  .aside {
    width: 180px;
  }
  
  .sidebar-menu .el-menu-item {
    font-size: 14px;
  }
  
  .main {
    padding: 20px;
  }
  
  .header {
    padding: 0 20px;
  }
}

/* 加载动画 */
@keyframes pulse {
  0% {
    transform: scale(1);
  }
  50% {
    transform: scale(1.05);
  }
  100% {
    transform: scale(1);
  }
}

.pulse {
  animation: pulse 2s infinite;
}

/* 按钮悬停效果 */
.el-button {
  transition: all 0.3s ease;
  
  &:hover {
    transform: translateY(-1px);
    box-shadow: 0 2px 8px rgba(0, 0, 0, 0.15);
  }
  
  &:active {
    transform: translateY(0);
  }
}

/* 卡片悬停效果 */
.el-card {
  transition: all 0.3s ease;
  
  &:hover {
    box-shadow: 0 4px 16px rgba(0, 0, 0, 0.15);
    transform: translateY(-2px);
  }
}

/* 表格行悬停效果 */
.el-table__row {
  transition: background-color 0.3s ease;
}

/* 输入框聚焦效果 */
.el-input__wrapper {
  transition: all 0.3s ease;
}

/* 菜单动画 */
.el-menu-item {
  transition: all 0.3s ease;
}
</style>