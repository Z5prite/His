<template>
  <div class="data-statistics">
    <div class="statistics-header">
      <el-date-picker
        v-model="dateRange"
        type="daterange"
        range-separator="至"
        start-placeholder="开始日期"
        end-placeholder="结束日期"
        style="width: 300px"
        @change="handleDateChange"
      />
      <el-button type="primary" @click="handleRefresh">
        <el-icon><Refresh /></el-icon>
        刷新数据
      </el-button>
      <el-button type="success" @click="handleExport">
        <el-icon><Download /></el-icon>
        导出数据
      </el-button>
    </div>
    
    <div class="statistics-cards">
      <el-card class="stat-card">
        <div class="stat-item">
          <div class="stat-value">{{ statisticsData.totalPatients }}</div>
          <div class="stat-label">总患者数</div>
        </div>
      </el-card>
      <el-card class="stat-card">
        <div class="stat-item">
          <div class="stat-value">{{ statisticsData.totalRegistrations }}</div>
          <div class="stat-label">总挂号数</div>
        </div>
      </el-card>
      <el-card class="stat-card">
        <div class="stat-item">
          <div class="stat-value">{{ statisticsData.totalPrescriptions }}</div>
          <div class="stat-label">总处方数</div>
        </div>
      </el-card>
      <el-card class="stat-card">
        <div class="stat-item">
          <div class="stat-value">{{ statisticsData.totalRevenue }}</div>
          <div class="stat-label">总收入</div>
        </div>
      </el-card>
    </div>
    
    <div class="charts-container">
      <el-card class="chart-card">
        <template #header>
          <div class="card-header">
            <span>挂号趋势</span>
          </div>
        </template>
        <div ref="registrationChartRef" class="chart"></div>
      </el-card>
      <el-card class="chart-card">
        <template #header>
          <div class="card-header">
            <span>科室就诊分布</span>
          </div>
        </template>
        <div ref="departmentChartRef" class="chart"></div>
      </el-card>
      <el-card class="chart-card" style="grid-column: 1 / -1;">
        <template #header>
          <div class="card-header">
            <span>收入分析</span>
          </div>
        </template>
        <div ref="revenueChartRef" class="chart"></div>
      </el-card>
    </div>
    
    <div class="report-section">
      <el-card class="report-card">
        <template #header>
          <div class="card-header">
            <span>自定义报表</span>
            <el-button type="primary" @click="handleGenerateReport">
              <el-icon><Document /></el-icon>
              生成报表
            </el-button>
          </div>
        </template>
        <div class="report-form">
          <el-form :model="reportForm" label-width="100px">
            <el-form-item label="报表类型">
              <el-select v-model="reportForm.reportType" placeholder="请选择报表类型" style="width: 200px">
                <el-option label="患者报表" value="patient" />
                <el-option label="挂号报表" value="registration" />
                <el-option label="处方报表" value="prescription" />
                <el-option label="收入报表" value="revenue" />
              </el-select>
            </el-form-item>
            <el-form-item label="时间范围">
              <el-date-picker
                v-model="reportForm.dateRange"
                type="daterange"
                range-separator="至"
                start-placeholder="开始日期"
                end-placeholder="结束日期"
                style="width: 300px"
              />
            </el-form-item>
            <el-form-item label="导出格式">
              <el-select v-model="reportForm.format" placeholder="请选择导出格式" style="width: 200px">
                <el-option label="Excel" value="excel" />
                <el-option label="PDF" value="pdf" />
                <el-option label="CSV" value="csv" />
              </el-select>
            </el-form-item>
          </el-form>
        </div>
      </el-card>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted, watch, nextTick } from 'vue'
import { ElMessage } from 'element-plus'
import request from '@/utils/request'
import * as echarts from 'echarts'

const dateRange = ref([])
const statisticsData = ref({
  totalPatients: 0,
  totalRegistrations: 0,
  totalPrescriptions: 0,
  totalRevenue: 0
})
const registrationChartRef = ref(null)
const departmentChartRef = ref(null)
const revenueChartRef = ref(null)
const registrationChart = ref(null)
const departmentChart = ref(null)
const revenueChart = ref(null)

const reportForm = reactive({
  reportType: 'patient',
  dateRange: [],
  format: 'excel'
})

const loadStatisticsData = async () => {
  try {
    const params = {}
    if (dateRange.value.length === 2) {
      params.startDate = dateRange.value[0]
      params.endDate = dateRange.value[1]
    }
    const res = await request.get('/admin/statistics/overview', { params })
    const data = res.data || res
    statisticsData.value = data || {
      totalPatients: 0,
      totalRegistrations: 0,
      totalPrescriptions: 0,
      totalRevenue: 0
    }
  } catch (error) {
    ElMessage.error('加载统计数据失败')
  }
}

const loadRegistrationChart = async () => {
  try {
    const params = {}
    if (dateRange.value.length === 2) {
      params.startDate = dateRange.value[0]
      params.endDate = dateRange.value[1]
    }
    const res = await request.get('/admin/statistics/registration', { params })
    const data = res.data || res
    // 转换数据格式以适应图表
    const chartData = {
      dates: data.map(item => item.date),
      counts: data.map(item => item.count)
    }
    renderRegistrationChart(chartData)
  } catch (error) {
    ElMessage.error('加载挂号趋势数据失败')
  }
}

const loadDepartmentChart = async () => {
  try {
    const params = {}
    if (dateRange.value.length === 2) {
      params.startDate = dateRange.value[0]
      params.endDate = dateRange.value[1]
    }
    const res = await request.get('/admin/statistics/department', { params })
    const data = res.data || res
    renderDepartmentChart(data)
  } catch (error) {
    ElMessage.error('加载科室分布数据失败')
  }
}

const loadRevenueChart = async () => {
  try {
    const params = {}
    if (dateRange.value.length === 2) {
      params.startDate = dateRange.value[0]
      params.endDate = dateRange.value[1]
    }
    const res = await request.get('/admin/statistics/income', { params })
    const data = res.data || res
    // 转换数据格式以适应图表
    const chartData = {
      dates: data.map(item => item.month),
      amounts: data.map(item => item.income)
    }
    renderRevenueChart(chartData)
  } catch (error) {
    ElMessage.error('加载收入分析数据失败')
  }
}

const renderRegistrationChart = (data) => {
  if (!registrationChartRef.value) return
  
  if (registrationChart.value) {
    registrationChart.value.dispose()
  }
  
  registrationChart.value = echarts.init(registrationChartRef.value)
  const option = {
    tooltip: {
      trigger: 'axis'
    },
    xAxis: {
      type: 'category',
      data: data.dates || []
    },
    yAxis: {
      type: 'value'
    },
    series: [{
      data: data.counts || [],
      type: 'line',
      smooth: true,
      areaStyle: {
        color: {
          type: 'linear',
          x: 0,
          y: 0,
          x2: 0,
          y2: 1,
          colorStops: [{
            offset: 0, color: 'rgba(24, 144, 255, 0.3)'
          }, {
            offset: 1, color: 'rgba(24, 144, 255, 0.1)'
          }]
        }
      }
    }]
  }
  registrationChart.value.setOption(option)
}

const renderDepartmentChart = (data) => {
  if (!departmentChartRef.value) return
  
  if (departmentChart.value) {
    departmentChart.value.dispose()
  }
  
  departmentChart.value = echarts.init(departmentChartRef.value)
  const option = {
    tooltip: {
      trigger: 'item'
    },
    legend: {
      orient: 'vertical',
      left: 'left'
    },
    series: [{
      name: '就诊人数',
      type: 'pie',
      radius: '50%',
      data: data || [],
      emphasis: {
        itemStyle: {
          shadowBlur: 10,
          shadowOffsetX: 0,
          shadowColor: 'rgba(0, 0, 0, 0.5)'
        }
      }
    }]
  }
  departmentChart.value.setOption(option)
}

const renderRevenueChart = (data) => {
  if (!revenueChartRef.value) return
  
  if (revenueChart.value) {
    revenueChart.value.dispose()
  }
  
  revenueChart.value = echarts.init(revenueChartRef.value)
  const option = {
    tooltip: {
      trigger: 'axis'
    },
    xAxis: {
      type: 'category',
      data: data.dates || []
    },
    yAxis: {
      type: 'value'
    },
    series: [{
      data: data.amounts || [],
      type: 'bar',
      itemStyle: {
        color: 'var(--primary-color)'
      }
    }]
  }
  revenueChart.value.setOption(option)
}

const handleDateChange = () => {
  loadStatisticsData()
  loadRegistrationChart()
  loadDepartmentChart()
  loadRevenueChart()
}

const handleRefresh = () => {
  loadStatisticsData()
  loadRegistrationChart()
  loadDepartmentChart()
  loadRevenueChart()
  ElMessage.success('数据刷新成功')
}

const handleExport = async () => {
  try {
    const params = {}
    if (dateRange.value.length === 2) {
      params.startDate = dateRange.value[0]
      params.endDate = dateRange.value[1]
    }
    const res = await request.get('/admin/statistics/export', { params, responseType: 'blob' })
    const blob = new Blob([res], { type: 'application/vnd.ms-excel' })
    const url = URL.createObjectURL(blob)
    const link = document.createElement('a')
    link.href = url
    link.download = `统计数据_${new Date().toISOString().split('T')[0]}.xlsx`
    link.click()
    URL.revokeObjectURL(url)
    ElMessage.success('数据导出成功')
  } catch (error) {
    ElMessage.error('数据导出失败')
  }
}

const handleGenerateReport = async () => {
  try {
    const params = {
      reportType: reportForm.reportType,
      format: reportForm.format
    }
    if (reportForm.dateRange.length === 2) {
      params.startDate = reportForm.dateRange[0]
      params.endDate = reportForm.dateRange[1]
    }
    const res = await request.get('/admin/statistics/generateReport', { params, responseType: 'blob' })
    const blob = new Blob([res], {
      type: reportForm.format === 'excel' ? 'application/vnd.ms-excel' : 
             reportForm.format === 'pdf' ? 'application/pdf' : 'text/csv'
    })
    const url = URL.createObjectURL(blob)
    const link = document.createElement('a')
    link.href = url
    link.download = `${reportForm.reportType}_报表_${new Date().toISOString().split('T')[0]}.${reportForm.format}`
    link.click()
    URL.revokeObjectURL(url)
    ElMessage.success('报表生成成功')
  } catch (error) {
    ElMessage.error('报表生成失败')
  }
}

const handleResize = () => {
  registrationChart.value?.resize()
  departmentChart.value?.resize()
  revenueChart.value?.resize()
}

onMounted(() => {
  loadStatisticsData()
  nextTick(() => {
    loadRegistrationChart()
    loadDepartmentChart()
    loadRevenueChart()
  })
  window.addEventListener('resize', handleResize)
})

// 组件销毁时清理
const onUnmounted = () => {
  window.removeEventListener('resize', handleResize)
  registrationChart.value?.dispose()
  departmentChart.value?.dispose()
  revenueChart.value?.dispose()
}
</script>

<style scoped>
.data-statistics {
  padding: 20px;
}

.statistics-header {
  display: flex;
  gap: 16px;
  margin-bottom: 24px;
  align-items: center;
}

.statistics-cards {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
  gap: 16px;
  margin-bottom: 24px;
}

.stat-card {
  border-radius: 12px;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
  transition: transform 0.3s ease, box-shadow 0.3s ease;
  
  &:hover {
    transform: translateY(-4px);
    box-shadow: 0 4px 16px 0 rgba(0, 0, 0, 0.15);
  }
}

.stat-item {
  display: flex;
  flex-direction: column;
  align-items: center;
  padding: 24px;
}

.stat-value {
  font-size: 32px;
  font-weight: bold;
  color: var(--primary-color);
  margin-bottom: 8px;
}

.stat-label {
  font-size: 14px;
  color: var(--text-secondary);
}

.charts-container {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 24px;
  margin-bottom: 24px;
}

.chart-card {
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

.chart {
  height: 300px;
  width: 100%;
}

.report-section {
  margin-top: 24px;
}

.report-card {
  border-radius: 12px;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
}

.report-form {
  padding: 20px;
}

@media (max-width: 768px) {
  .statistics-header {
    flex-direction: column;
    align-items: flex-start;
  }
  
  .charts-container {
    grid-template-columns: 1fr;
  }
  
  .chart {
    height: 250px;
  }
}
</style>