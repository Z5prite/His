<template>
  <div class="admin-container">
    <el-card class="admin-card">
      <template #header>
        <div class="admin-header">
          <h2>系统管理</h2>
        </div>
      </template>
      
      <el-tabs v-model="activeTab" class="admin-tabs">
        <el-tab-pane label="用户管理" name="user">
          <UserManagement />
        </el-tab-pane>
        <el-tab-pane label="权限配置" name="permission">
          <PermissionManagement />
        </el-tab-pane>
        <el-tab-pane label="数据统计" name="statistics">
          <DataStatistics />
        </el-tab-pane>
        <el-tab-pane label="系统配置" name="system">
          <SystemConfig />
        </el-tab-pane>
      </el-tabs>
    </el-card>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import UserManagement from './UserManagement.vue'
import PermissionManagement from './PermissionManagement.vue'
import DataStatistics from './DataStatistics.vue'
import SystemConfig from './SystemConfig.vue'

const activeTab = ref('user')
</script>

<style scoped>
.admin-container {
  padding: 20px;
}

.admin-card {
  border-radius: 12px;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
}

.admin-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.admin-header h2 {
  margin: 0;
  font-size: 20px;
  font-weight: 600;
  color: var(--text-primary);
}

.admin-tabs {
  margin-top: 20px;
}

.el-tabs__content {
  padding: 20px 0;
}
</style>