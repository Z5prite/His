<template>
  <div class="treatment">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>处置管理</span>
          <el-button type="primary" @click="handleAdd">
            <el-icon><Plus /></el-icon>
            新增处置
          </el-button>
        </div>
      </template>

      <el-table :data="tableData" border style="width: 100%">
        <el-table-column prop="treatmentNo" label="处置单号" width="150" />
        <el-table-column prop="patientName" label="患者姓名" width="120" />
        <el-table-column prop="treatmentName" label="处置项目" width="200" />
        <el-table-column prop="treatmentFee" label="处置费用" width="120">
          <template #default="{ row }">
            ¥{{ row.treatmentFee }}
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="创建时间" width="180" />
        <el-table-column prop="status" label="状态" width="100">
          <template #default="{ row }">
            <el-tag v-if="row.status === 1" type="info">未缴费</el-tag>
            <el-tag v-else-if="row.status === 2" type="warning">已缴费</el-tag>
            <el-tag v-else-if="row.status === 3" type="primary">处置中</el-tag>
            <el-tag v-else type="success">已完成</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="180" fixed="right">
          <template #default="{ row }">
            <el-button type="primary" size="small" @click="handleEdit(row)">编辑</el-button>
            <el-button v-if="row.status === 3" type="success" size="small" @click="handleComplete(row)">完成</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <el-dialog v-model="dialogVisible" :title="dialogTitle" width="700px">
      <el-form :model="form" :rules="rules" ref="formRef" label-width="100px">
        <el-form-item label="病历" prop="recordId">
          <el-select v-model="form.recordId" placeholder="请选择病历" filterable style="width: 100%" @change="handleRecordChange">
            <el-option
              v-for="record in recordList"
              :key="record.id"
              :label="`${record.patientName} - ${record.diagnosis}`"
              :value="record.id"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="处置项目" prop="treatmentName">
          <el-input v-model="form.treatmentName" placeholder="请输入处置项目名称" />
        </el-form-item>
        <el-form-item label="处置费用" prop="treatmentFee">
          <el-input-number v-model="form.treatmentFee" :min="0" :precision="2" style="width: 100%" />
        </el-form-item>
        <el-form-item label="状态" prop="status">
          <el-radio-group v-model="form.status">
            <el-radio :label="1">未缴费</el-radio>
            <el-radio :label="2">已缴费</el-radio>
            <el-radio :label="3">处置中</el-radio>
            <el-radio :label="4">已完成</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item v-if="form.status === 4" label="处置结果" prop="result">
          <el-input v-model="form.result" type="textarea" :rows="4" placeholder="请输入处置结果" />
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
import { ElMessage } from 'element-plus'
import request from '@/utils/request'

const tableData = ref([])
const recordList = ref([])
const dialogVisible = ref(false)
const dialogTitle = ref('')
const formRef = ref(null)

const form = reactive({
  id: null,
  treatmentNo: '',
  recordId: null,
  patientId: null,
  doctorId: null,
  treatmentName: '',
  treatmentFee: 0,
  status: 1,
  result: ''
})

const rules = {
  recordId: [{ required: true, message: '请选择病历', trigger: 'change' }],
  treatmentName: [{ required: true, message: '请输入处置项目', trigger: 'blur' }],
  treatmentFee: [{ required: true, message: '请输入处置费用', trigger: 'blur' }]
}

const loadData = async () => {
  try {
    const res = await request.get('/treatment/listByPatient/1')
    tableData.value = res.data || []
  } catch (error) {
    ElMessage.error('加载数据失败')
  }
}

const loadRecords = async () => {
  try {
    const res = await request.get('/medicalRecord/listByPatient/1')
    recordList.value = res.data || []
  } catch (error) {
    ElMessage.error('加载病历列表失败')
  }
}

const handleRecordChange = (recordId) => {
  const record = recordList.value.find(r => r.id === recordId)
  if (record) {
    form.patientId = record.patientId
    form.doctorId = record.doctorId
  }
}

const handleAdd = () => {
  dialogTitle.value = '新增处置'
  Object.assign(form, {
    id: null,
    treatmentNo: '',
    recordId: null,
    patientId: null,
    doctorId: null,
    treatmentName: '',
    treatmentFee: 0,
    status: 1,
    result: ''
  })
  dialogVisible.value = true
}

const handleEdit = (row) => {
  dialogTitle.value = '编辑处置'
  Object.assign(form, row)
  dialogVisible.value = true
}

const handleComplete = (row) => {
  form.status = 4
  form.result = row.result || ''
  handleEdit(row)
}

const handleSubmit = async () => {
  await formRef.value.validate()
  try {
    if (form.id) {
      await request.post('/treatment/update', form)
      ElMessage.success('更新成功')
    } else {
      await request.post('/treatment/add', form)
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
  loadRecords()
})
</script>

<style scoped>
.treatment {
  padding: 20px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  font-weight: bold;
}
</style>