<template>
  <div class="registration">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>挂号管理</span>
          <el-button type="primary" @click="handleAdd">
            <el-icon><Plus /></el-icon>
            新增挂号
          </el-button>
        </div>
      </template>

      <el-form :inline="true" :model="searchForm" class="search-form">
        <el-form-item label="挂号日期">
          <el-date-picker v-model="searchForm.date" type="date" placeholder="选择日期" />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleSearch">查询</el-button>
          <el-button @click="handleReset">重置</el-button>
        </el-form-item>
      </el-form>

      <el-table :data="tableData" border style="width: 100%">
        <el-table-column prop="regNo" label="挂号单号" width="150" />
        <el-table-column prop="patientName" label="患者姓名" width="120" />
        <el-table-column prop="doctorName" label="医生姓名" width="120" />
        <el-table-column prop="deptName" label="科室" width="120" />
        <el-table-column prop="regDate" label="挂号日期" width="120" />
        <el-table-column prop="timePeriod" label="时间段" width="100" />
        <el-table-column prop="regFee" label="挂号费" width="100">
          <template #default="{ row }">
            ¥{{ row.regFee }}
          </template>
        </el-table-column>
        <el-table-column prop="status" label="状态" width="100">
          <template #default="{ row }">
            <el-tag v-if="row.status === 1" type="info">待就诊</el-tag>
            <el-tag v-else-if="row.status === 2" type="warning">就诊中</el-tag>
            <el-tag v-else-if="row.status === 3" type="success">已完成</el-tag>
            <el-tag v-else type="danger">已退号</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="200" fixed="right">
          <template #default="{ row }">
            <el-button type="primary" size="small" @click="handleEdit(row)">编辑</el-button>
            <el-button v-if="row.status === 1" type="warning" size="small" @click="handleCancel(row)">退号</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <el-dialog v-model="dialogVisible" :title="dialogTitle" width="700px">
      <el-form :model="form" :rules="rules" ref="formRef" label-width="100px">
        <el-form-item label="患者" prop="patientId">
          <el-select v-model="form.patientId" placeholder="请选择患者" filterable style="width: 100%">
            <el-option
              v-for="patient in patientList"
              :key="patient.id"
              :label="`${patient.name} (${patient.patientNo})`"
              :value="patient.id"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="科室" prop="deptId">
          <el-select v-model="form.deptId" placeholder="请选择科室" @change="loadDoctors" style="width: 100%">
            <el-option
              v-for="dept in deptList"
              :key="dept.id"
              :label="dept.deptName"
              :value="dept.id"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="医生" prop="doctorId">
          <el-select v-model="form.doctorId" placeholder="请选择医生" style="width: 100%">
            <el-option
              v-for="doctor in doctorList"
              :key="doctor.id"
              :label="`${doctor.name} ${doctor.title}`"
              :value="doctor.id"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="挂号日期" prop="regDate">
          <el-date-picker v-model="form.regDate" type="date" placeholder="选择日期" style="width: 100%" />
        </el-form-item>
        <el-form-item label="时间段" prop="timePeriod">
          <el-select v-model="form.timePeriod" placeholder="请选择时间段" style="width: 100%">
            <el-option label="上午" value="上午" />
            <el-option label="下午" value="下午" />
            <el-option label="晚上" value="晚上" />
          </el-select>
        </el-form-item>
        <el-form-item label="挂号费" prop="regFee">
          <el-input-number v-model="form.regFee" :min="0" :precision="2" style="width: 100%" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSubmit">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import request from '@/utils/request'

const tableData = ref([])
const patientList = ref([])
const deptList = ref([])
const doctorList = ref([])
const dialogVisible = ref(false)
const dialogTitle = ref('')
const formRef = ref(null)

const searchForm = reactive({
  date: null
})

const form = reactive({
  id: null,
  patientId: null,
  doctorId: null,
  deptId: null,
  regDate: null,
  timePeriod: '',
  regFee: 10.00
})

const rules = {
  patientId: [{ required: true, message: '请选择患者', trigger: 'change' }],
  doctorId: [{ required: true, message: '请选择医生', trigger: 'change' }],
  deptId: [{ required: true, message: '请选择科室', trigger: 'change' }],
  regDate: [{ required: true, message: '请选择挂号日期', trigger: 'change' }],
  timePeriod: [{ required: true, message: '请选择时间段', trigger: 'change' }]
}

const loadData = async () => {
  try {
    const res = await request.get('/registration/listByDate/' + new Date().toISOString().split('T')[0])
    tableData.value = res.data || []
  } catch (error) {
    ElMessage.error('加载数据失败')
  }
}

const loadPatients = async () => {
  try {
    const res = await request.get('/patient/list')
    patientList.value = res.data || []
  } catch (error) {
    ElMessage.error('加载患者列表失败')
  }
}

const loadDepts = async () => {
  try {
    const res = await request.get('/department/list')
    deptList.value = res.data || []
  } catch (error) {
    ElMessage.error('加载科室列表失败')
  }
}

const loadDoctors = async (deptId) => {
  if (!deptId && !form.deptId) return
  try {
    const res = await request.get('/doctor/listByDept/' + (deptId || form.deptId))
    doctorList.value = res.data || []
  } catch (error) {
    ElMessage.error('加载医生列表失败')
  }
}

const handleSearch = async () => {
  if (!searchForm.date) {
    loadData()
    return
  }
  try {
    const date = searchForm.date.toISOString().split('T')[0]
    const res = await request.get('/registration/listByDate/' + date)
    tableData.value = res.data || []
  } catch (error) {
    ElMessage.error('查询失败')
  }
}

const handleReset = () => {
  searchForm.date = null
  loadData()
}

const handleAdd = () => {
  dialogTitle.value = '新增挂号'
  Object.assign(form, {
    id: null,
    patientId: null,
    doctorId: null,
    deptId: null,
    regDate: new Date(),
    timePeriod: '',
    regFee: 10.00
  })
  dialogVisible.value = true
}

const handleEdit = (row) => {
  dialogTitle.value = '编辑挂号'
  Object.assign(form, row)
  loadDoctors(row.deptId)
  dialogVisible.value = true
}

const handleCancel = (row) => {
  ElMessageBox.confirm('确定要退号吗？', '提示', {
    type: 'warning'
  }).then(async () => {
    try {
      await request.post(`/registration/cancel/${row.id}`)
      ElMessage.success('退号成功')
      loadData()
    } catch (error) {
      ElMessage.error('退号失败')
    }
  })
}

const handleSubmit = async () => {
  await formRef.value.validate()
  try {
    if (form.id) {
      await request.post('/registration/update', form)
      ElMessage.success('更新成功')
    } else {
      await request.post('/registration/add', form)
      ElMessage.success('添加成功')
    }
    dialogVisible.value = false
    loadData()
  } catch (error) {
    ElMessage.error('操作失败')
  }
}

onMounted(() => {
  loadData()
  loadPatients()
  loadDepts()
})
</script>

<style scoped>
.registration {
  padding: 20px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  font-weight: bold;
}

.search-form {
  margin-bottom: 20px;
}
</style>