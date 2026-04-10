<template>
  <div class="system-config">
    <el-tabs v-model="activeTab" class="system-tabs">
      <el-tab-pane label="全局参数" name="params">
        <div class="params-section">
          <el-card class="config-card">
            <template #header>
              <div class="card-header">
                <span>系统参数设置</span>
                <el-button type="primary" @click="handleSaveParams">
                  <el-icon><Check /></el-icon>
                  保存设置
                </el-button>
              </div>
            </template>
            <el-form :model="systemParams" label-width="150px">
              <el-form-item label="系统名称">
                <el-input v-model="systemParams.systemName" placeholder="请输入系统名称" style="width: 300px" />
              </el-form-item>
              <el-form-item label="系统版本">
                <el-input v-model="systemParams.systemVersion" placeholder="请输入系统版本" style="width: 300px" />
              </el-form-item>
              <el-form-item label="默认每页显示条数">
                <el-input-number v-model="systemParams.pageSize" :min="1" :max="100" style="width: 300px" />
              </el-form-item>
              <el-form-item label="会话超时时间（分钟）">
                <el-input-number v-model="systemParams.sessionTimeout" :min="1" :max="1440" style="width: 300px" />
              </el-form-item>
              <el-form-item label="启用验证码">
                <el-switch v-model="systemParams.enableCaptcha" />
              </el-form-item>
              <el-form-item label="验证码有效期（分钟）">
                <el-input-number v-model="systemParams.captchaExpire" :min="1" :max="60" style="width: 300px" />
              </el-form-item>
            </el-form>
          </el-card>
        </div>
      </el-tab-pane>
      
      <el-tab-pane label="日志管理" name="logs">
        <div class="logs-section">
          <div class="logs-header">
            <el-input
              v-model="logSearchQuery"
              placeholder="请输入日志内容"
              prefix-icon="Search"
              style="width: 300px"
              @keyup.enter="handleLogSearch"
            />
            <el-select v-model="logType" placeholder="日志类型" style="width: 150px">
              <el-option label="全部" value="" />
              <el-option label="登录日志" value="login" />
              <el-option label="操作日志" value="operation" />
              <el-option label="系统日志" value="system" />
            </el-select>
            <el-date-picker
              v-model="logDateRange"
              type="daterange"
              range-separator="至"
              start-placeholder="开始日期"
              end-placeholder="结束日期"
              style="width: 300px"
            />
            <el-button type="primary" @click="handleLogSearch">
              <el-icon><Search /></el-icon>
              搜索
            </el-button>
          </div>
          <el-table :data="logList" border style="width: 100%" class="logs-table">
            <el-table-column prop="id" label="ID" width="80" />
            <el-table-column prop="type" label="类型" width="100">
              <template #default="{ row }">
                <el-tag :type="getLogTypeTag(row.type)">{{ getLogTypeText(row.type) }}</el-tag>
              </template>
            </el-table-column>
            <el-table-column prop="content" label="内容" show-overflow-tooltip />
            <el-table-column prop="operator" label="操作人" width="100" />
            <el-table-column prop="ip" label="IP地址" width="150" />
            <el-table-column prop="createTime" label="操作时间" width="180" />
          </el-table>
          <el-pagination
            v-model:current-page="logCurrentPage"
            v-model:page-size="logPageSize"
            :page-sizes="[10, 20, 50, 100]"
            layout="total, sizes, prev, pager, next, jumper"
            :total="logTotal"
            @size-change="handleLogSizeChange"
            @current-change="handleLogCurrentChange"
            style="margin-top: 20px"
          />
        </div>
      </el-tab-pane>
      
      <el-tab-pane label="操作审计" name="audit">
        <div class="audit-section">
          <div class="audit-header">
            <el-input
              v-model="auditSearchQuery"
              placeholder="请输入审计内容"
              prefix-icon="Search"
              style="width: 300px"
              @keyup.enter="handleAuditSearch"
            />
            <el-select v-model="auditModule" placeholder="模块" style="width: 150px">
              <el-option label="全部" value="" />
              <el-option label="患者管理" value="patient" />
              <el-option label="挂号管理" value="registration" />
              <el-option label="病历管理" value="medicalRecord" />
              <el-option label="处方管理" value="prescription" />
              <el-option label="药品管理" value="medicine" />
              <el-option label="医生管理" value="doctor" />
              <el-option label="科室管理" value="department" />
              <el-option label="系统管理" value="admin" />
            </el-select>
            <el-date-picker
              v-model="auditDateRange"
              type="daterange"
              range-separator="至"
              start-placeholder="开始日期"
              end-placeholder="结束日期"
              style="width: 300px"
            />
            <el-button type="primary" @click="handleAuditSearch">
              <el-icon><Search /></el-icon>
              搜索
            </el-button>
          </div>
          <el-table :data="auditList" border style="width: 100%" class="audit-table">
            <el-table-column prop="id" label="ID" width="80" />
            <el-table-column prop="module" label="模块" width="100" />
            <el-table-column prop="operation" label="操作" width="100">
              <template #default="{ row }">
                <el-tag :type="getAuditOperationTag(row.operation)">{{ row.operation }}</el-tag>
              </template>
            </el-table-column>
            <el-table-column prop="targetId" label="目标ID" width="100" />
            <el-table-column prop="content" label="内容" show-overflow-tooltip />
            <el-table-column prop="operator" label="操作人" width="100" />
            <el-table-column prop="ip" label="IP地址" width="150" />
            <el-table-column prop="createTime" label="操作时间" width="180" />
          </el-table>
          <el-pagination
            v-model:current-page="auditCurrentPage"
            v-model:page-size="auditPageSize"
            :page-sizes="[10, 20, 50, 100]"
            layout="total, sizes, prev, pager, next, jumper"
            :total="auditTotal"
            @size-change="handleAuditSizeChange"
            @current-change="handleAuditCurrentChange"
            style="margin-top: 20px"
          />
        </div>
      </el-tab-pane>
    </el-tabs>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import request from '@/utils/request'

const activeTab = ref('params')

// 系统参数
const systemParams = reactive({
  systemName: '医院门诊管理系统',
  systemVersion: '1.0.0',
  pageSize: 10,
  sessionTimeout: 30,
  enableCaptcha: true,
  captchaExpire: 15
})

// 日志管理
const logSearchQuery = ref('')
const logType = ref('')
const logDateRange = ref([])
const logList = ref([])
const logCurrentPage = ref(1)
const logPageSize = ref(10)
const logTotal = ref(0)

// 操作审计
const auditSearchQuery = ref('')
const auditModule = ref('')
const auditDateRange = ref([])
const auditList = ref([])
const auditCurrentPage = ref(1)
const auditPageSize = ref(10)
const auditTotal = ref(0)

const loadSystemParams = async () => {
  try {
    const res = await request.get('/admin/system/params')
    const data = res.data || res
    Object.assign(systemParams, data)
  } catch (error) {
    ElMessage.error('加载系统参数失败')
  }
}

const handleSaveParams = async () => {
  try {
    await request.post('/admin/system/params', systemParams)
    ElMessage.success('参数保存成功')
  } catch (error) {
    ElMessage.error('参数保存失败')
  }
}

const loadLogs = async () => {
  try {
    const params = {
      page: logCurrentPage.value,
      pageSize: logPageSize.value,
      keyword: logSearchQuery.value,
      type: logType.value
    }
    if (logDateRange.value.length === 2) {
      params.startDate = logDateRange.value[0]
      params.endDate = logDateRange.value[1]
    }
    const res = await request.get('/admin/system/logs', { params })
    const data = res.data || res
    logList.value = data.list || []
    logTotal.value = data.total || 0
  } catch (error) {
    ElMessage.error('加载日志失败')
  }
}

const loadAuditRecords = async () => {
  try {
    const params = {
      page: auditCurrentPage.value,
      pageSize: auditPageSize.value,
      keyword: auditSearchQuery.value,
      module: auditModule.value
    }
    if (auditDateRange.value.length === 2) {
      params.startDate = auditDateRange.value[0]
      params.endDate = auditDateRange.value[1]
    }
    const res = await request.get('/admin/system/audit', { params })
    const data = res.data || res
    auditList.value = data.list || []
    auditTotal.value = data.total || 0
  } catch (error) {
    ElMessage.error('加载审计记录失败')
  }
}

const handleLogSearch = () => {
  logCurrentPage.value = 1
  loadLogs()
}

const handleAuditSearch = () => {
  auditCurrentPage.value = 1
  loadAuditRecords()
}

const handleLogSizeChange = (size) => {
  logPageSize.value = size
  loadLogs()
}

const handleLogCurrentChange = (current) => {
  logCurrentPage.value = current
  loadLogs()
}

const handleAuditSizeChange = (size) => {
  auditPageSize.value = size
  loadAuditRecords()
}

const handleAuditCurrentChange = (current) => {
  auditCurrentPage.value = current
  loadAuditRecords()
}

const getLogTypeTag = (type) => {
  switch (type) {
    case 'login': return 'primary'
    case 'operation': return 'success'
    case 'system': return 'warning'
    default: return 'info'
  }
}

const getLogTypeText = (type) => {
  switch (type) {
    case 'login': return '登录日志'
    case 'operation': return '操作日志'
    case 'system': return '系统日志'
    default: return type
  }
}

const getAuditOperationTag = (operation) => {
  switch (operation) {
    case '新增': return 'success'
    case '编辑': return 'primary'
    case '删除': return 'danger'
    case '查询': return 'info'
    case '导入': return 'warning'
    case '导出': return 'warning'
    default: return 'info'
  }
}

onMounted(() => {
  loadSystemParams()
  loadLogs()
  loadAuditRecords()
})
</script>

<style scoped>
.system-config {
  padding: 20px;
}

.system-tabs {
  margin-top: 20px;
}

.config-card {
  border-radius: 12px;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  font-weight: 600;
  font-size: 16px;
}

.params-section {
  padding: 20px;
}

.logs-section,
.audit-section {
  padding: 20px;
}

.logs-header,
.audit-header {
  display: flex;
  gap: 16px;
  margin-bottom: 20px;
  align-items: center;
  flex-wrap: wrap;
}

.logs-table,
.audit-table {
  border-radius: 8px;
  overflow: hidden;
}

@media (max-width: 768px) {
  .logs-header,
  .audit-header {
    flex-direction: column;
    align-items: flex-start;
  }
  
  .params-section,
  .logs-section,
  .audit-section {
    padding: 10px;
  }
}
</style>