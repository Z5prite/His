<template>
  <div class="permission-management">
    <div class="permission-header">
      <el-button type="primary" @click="handleAddRole">
        <el-icon><Plus /></el-icon>
        新增角色
      </el-button>
      <el-button @click="handleRefresh" :loading="loading">
        <el-icon><Refresh /></el-icon>
        刷新数据
      </el-button>
    </div>
    
    <el-card class="permission-card">
      <template #header>
        <div class="card-header">
          <span>角色管理</span>
        </div>
      </template>
      
      <el-table :data="roleList" border style="width: 100%" v-loading="loading">
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="roleName" label="角色名称" width="120" />
        <el-table-column prop="description" label="描述" width="200" show-overflow-tooltip />
        <el-table-column prop="createTime" label="创建时间" width="180" />
        <el-table-column label="操作" width="180" fixed="right">
          <template #default="{ row }">
            <el-button type="primary" size="small" @click="handleEditRole(row)">
              <el-icon><Edit /></el-icon>
              编辑
            </el-button>
            <el-button type="danger" size="small" @click="handleDeleteRole(row)">
              <el-icon><Delete /></el-icon>
              删除
            </el-button>
            <el-button type="success" size="small" @click="handleAssignPermission(row)">
              <el-icon><Key /></el-icon>
              分配权限
            </el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>
    
    <el-card class="permission-card" style="margin-top: 20px;">
      <template #header>
        <div class="card-header">
          <span>权限管理</span>
        </div>
      </template>
      
      <div v-loading="loading" class="permission-tree-container">
        <el-tree
          :data="permissionTree"
          show-checkbox
          node-key="id"
          :default-expanded-keys="expandedKeys"
          :default-checked-keys="checkedKeys"
          :props="defaultProps"
          @check-change="handleCheckChange"
          class="permission-tree"
          :lazy="lazyLoad"
          :load="loadNode"
          ref="permissionTreeRef"
        />
      </div>
    </el-card>
    
    <!-- 角色对话框 -->
    <el-dialog v-model="roleDialogVisible" :title="roleDialogTitle" width="500px">
      <el-form :model="roleForm" :rules="roleRules" ref="roleFormRef" label-width="100px">
        <el-form-item label="角色名称" prop="roleName">
          <el-input v-model="roleForm.roleName" placeholder="请输入角色名称" />
        </el-form-item>
        <el-form-item label="描述" prop="description">
          <el-input v-model="roleForm.description" type="textarea" :rows="3" placeholder="请输入角色描述" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="roleDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSubmitRole">确定</el-button>
      </template>
    </el-dialog>
    
    <!-- 权限分配对话框 -->
    <el-dialog v-model="permissionDialogVisible" :title="`分配权限 - ${currentRole?.roleName}`" width="600px">
      <div v-loading="permissionLoading" class="permission-dialog-content">
        <el-tree
          :data="permissionTree"
          show-checkbox
          node-key="id"
          :default-expanded-keys="expandedKeys"
          :default-checked-keys="rolePermissionKeys"
          :props="defaultProps"
          @check-change="handlePermissionCheckChange"
          class="permission-tree"
          ref="permissionDialogTreeRef"
        />
      </div>
      <template #footer>
        <el-button @click="permissionDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSubmitPermission" :loading="submitting">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted, computed } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import request from '@/utils/request'

const roleList = ref([])
const permissionTree = ref([])
const expandedKeys = ref([])
const checkedKeys = ref([])
const roleDialogVisible = ref(false)
const permissionDialogVisible = ref(false)
const roleDialogTitle = ref('')
const roleFormRef = ref(null)
const currentRole = ref(null)
const rolePermissionKeys = ref([])

// 加载状态
const loading = ref(false)
const permissionLoading = ref(false)
const submitting = ref(false)

// 懒加载配置
const lazyLoad = ref(false) // 暂时关闭懒加载，可根据实际需求开启
const permissionTreeRef = ref(null)
const permissionDialogTreeRef = ref(null)

const roleForm = reactive({
  id: null,
  roleName: '',
  description: ''
})

const roleRules = {
  roleName: [{ required: true, message: '请输入角色名称', trigger: 'blur' }]
}

const defaultProps = {
  children: 'children',
  label: 'name',
  isLeaf: 'isLeaf'
}

const loadRoles = async () => {
  try {
    const res = await request.get('/admin/role/list')
    const data = res.data || res
    roleList.value = data || []
  } catch (error) {
    ElMessage.error('加载角色列表失败')
  } finally {
    loading.value = false
  }
}

const loadPermissions = async () => {
  try {
    const res = await request.get('/admin/permission/tree')
    const data = res.data || res
    // 处理数据，确保树形结构正确
    permissionTree.value = processPermissionData(data || [])
    // 展开所有节点
    expandedKeys.value = getAllNodeIds(permissionTree.value)
  } catch (error) {
    ElMessage.error('加载权限树失败')
  } finally {
    loading.value = false
  }
}

// 处理权限数据，确保树形结构正确
const processPermissionData = (data) => {
  if (!Array.isArray(data)) return []
  
  return data.map(item => {
    const processedItem = {
      ...item,
      // 确保children属性存在
      children: item.children ? processPermissionData(item.children) : [],
      // 标记是否为叶子节点
      isLeaf: !item.children || item.children.length === 0
    }
    return processedItem
  })
}

const getAllNodeIds = (nodes) => {
  const ids = []
  nodes.forEach(node => {
    ids.push(node.id)
    if (node.children && node.children.length > 0) {
      ids.push(...getAllNodeIds(node.children))
    }
  })
  return ids
}

// 懒加载节点
const loadNode = async (node, resolve) => {
  try {
    const res = await request.get(`/admin/permission/children/${node.id}`)
    const data = res.data || res
    const children = processPermissionData(data || [])
    resolve(children)
  } catch (error) {
    ElMessage.error('加载子节点失败')
    resolve([])
  }
}

const handleRefresh = () => {
  loading.value = true
  Promise.all([
    loadRoles(),
    loadPermissions()
  ]).then(() => {
    ElMessage.success('数据刷新成功')
  })
}

const handleAddRole = () => {
  roleDialogTitle.value = '新增角色'
  Object.assign(roleForm, {
    id: null,
    roleName: '',
    description: ''
  })
  roleDialogVisible.value = true
}

const handleEditRole = (row) => {
  roleDialogTitle.value = '编辑角色'
  Object.assign(roleForm, row)
  roleDialogVisible.value = true
}

const handleDeleteRole = (row) => {
  ElMessageBox.confirm('确定要删除该角色吗？', '提示', {
    type: 'warning'
  }).then(async () => {
    try {
      await request.delete(`/admin/role/delete/${row.id}`)
      ElMessage.success('删除成功')
      loadRoles()
    } catch (error) {
      ElMessage.error('删除失败')
    }
  })
}

const handleAssignPermission = async (row) => {
  currentRole.value = row
  permissionLoading.value = true
  try {
    // 确保权限树已加载
    if (permissionTree.value.length === 0) {
      await loadPermissions()
    }
    const res = await request.get(`/admin/role/permission/${row.id}`)
    const data = res.data || res
    rolePermissionKeys.value = data || []
    permissionDialogVisible.value = true
  } catch (error) {
    ElMessage.error('加载角色权限失败')
  } finally {
    permissionLoading.value = false
  }
}

const handleSubmitRole = async () => {
  if (!roleFormRef.value) return
  
  await roleFormRef.value.validate()
  try {
    if (roleForm.id) {
      await request.post('/admin/role/update', roleForm)
      ElMessage.success('更新成功')
    } else {
      await request.post('/admin/role/add', roleForm)
      ElMessage.success('添加成功')
    }
    roleDialogVisible.value = false
    loadRoles()
  } catch (error) {
    ElMessage.error('操作失败')
  }
}

const handleSubmitPermission = async () => {
  submitting.value = true
  try {
    await request.post('/admin/role/assignPermission', {
      roleId: currentRole.value.id,
      permissionIds: rolePermissionKeys.value
    })
    ElMessage.success('权限分配成功')
    permissionDialogVisible.value = false
  } catch (error) {
    ElMessage.error('权限分配失败')
  } finally {
    submitting.value = false
  }
}

const handleCheckChange = (data, checked, indeterminate) => {
  // 处理权限管理页面的勾选变化
  if (checked) {
    // 如果是父节点，自动选中所有子节点
    if (data.children && data.children.length > 0) {
      const childIds = getAllNodeIds(data.children)
      childIds.forEach(id => {
        if (!checkedKeys.value.includes(id)) {
          checkedKeys.value.push(id)
        }
      })
    }
  } else {
    // 如果是父节点，自动取消所有子节点
    if (data.children && data.children.length > 0) {
      const childIds = getAllNodeIds(data.children)
      checkedKeys.value = checkedKeys.value.filter(id => !childIds.includes(id))
    }
  }
}

const handlePermissionCheckChange = (data, checked, indeterminate) => {
  // 处理权限分配对话框的勾选变化
  if (checked) {
    // 如果是父节点，自动选中所有子节点
    if (data.children && data.children.length > 0) {
      const childIds = getAllNodeIds(data.children)
      childIds.forEach(id => {
        if (!rolePermissionKeys.value.includes(id)) {
          rolePermissionKeys.value.push(id)
        }
      })
    }
  } else {
    // 如果是父节点，自动取消所有子节点
    if (data.children && data.children.length > 0) {
      const childIds = getAllNodeIds(data.children)
      rolePermissionKeys.value = rolePermissionKeys.value.filter(id => !childIds.includes(id))
    }
  }
}

onMounted(() => {
  loading.value = true
  Promise.all([
    loadRoles(),
    loadPermissions()
  ])
})
</script>

<style scoped>
.permission-management {
  padding: 20px;
}

.permission-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
  flex-wrap: wrap;
  gap: 10px;
}

.permission-card {
  border-radius: 12px;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
  transition: all 0.3s ease;
  
  &:hover {
    box-shadow: 0 4px 16px 0 rgba(0, 0, 0, 0.15);
    transform: translateY(-2px);
  }
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  font-weight: 600;
  font-size: 16px;
}

.permission-tree-container {
  position: relative;
  min-height: 400px;
}

.permission-tree {
  max-height: 400px;
  overflow-y: auto;
  padding: 10px;
  border-radius: 8px;
  background-color: #f9f9f9;
  
  &::-webkit-scrollbar {
    width: 8px;
  }
  
  &::-webkit-scrollbar-track {
    background: #f1f1f1;
    border-radius: 4px;
  }
  
  &::-webkit-scrollbar-thumb {
    background: #c1c1c1;
    border-radius: 4px;
  }
  
  &::-webkit-scrollbar-thumb:hover {
    background: #a8a8a8;
  }
}

.permission-dialog-content {
  max-height: 500px;
  overflow-y: auto;
}

/* 权限树节点样式 */
.permission-tree :deep(.el-tree-node) {
  padding: 4px 0;
  
  &:hover {
    background-color: rgba(24, 144, 255, 0.05);
  }
}

.permission-tree :deep(.el-tree-node.is-current > .el-tree-node__content) {
  background-color: rgba(24, 144, 255, 0.1);
}

.permission-tree :deep(.el-tree-node.is-current > .el-tree-node__content:hover) {
  background-color: rgba(24, 144, 255, 0.15);
}

/* 响应式设计 */
@media (max-width: 768px) {
  .permission-management {
    padding: 10px;
  }
  
  .permission-header {
    flex-direction: column;
    align-items: flex-start;
  }
  
  .permission-tree {
    max-height: 300px;
  }
  
  .permission-dialog-content {
    max-height: 400px;
  }
}

/* 加载状态样式 */
:deep(.el-loading-spinner) {
  font-size: 14px;
}

:deep(.el-loading-text) {
  font-size: 14px;
  color: var(--text-secondary);
}
</style>