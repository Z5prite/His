<template>
  <div class="prescription">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>处方管理</span>
          <el-button type="primary" @click="handleAdd">
            <el-icon><Plus /></el-icon>
            新增处方
          </el-button>
        </div>
      </template>

      <el-table :data="tableData" border style="width: 100%">
        <el-table-column prop="prescriptionNo" label="处方号" width="150" />
        <el-table-column prop="patientId" label="患者ID" width="100" />
        <el-table-column prop="doctorId" label="医生ID" width="100" />
        <el-table-column prop="totalAmount" label="总金额" width="120">
          <template #default="{ row }">
            ¥{{ row.totalAmount }}
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="创建时间" width="180" />
        <el-table-column prop="status" label="状态" width="100">
          <template #default="{ row }">
            <el-tag v-if="row.status === 1" type="warning">未缴费</el-tag>
            <el-tag v-else-if="row.status === 2" type="success">已缴费</el-tag>
            <el-tag v-else type="info">已发药</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="200" fixed="right">
          <template #default="{ row }">
            <el-button type="primary" size="small" @click="handleViewItems(row)">查看明细</el-button>
            <el-button type="info" size="small" @click="handleEdit(row)">编辑</el-button>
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
        <el-form-item label="状态" prop="status">
          <el-radio-group v-model="form.status">
            <el-radio :label="1">未缴费</el-radio>
            <el-radio :label="2">已缴费</el-radio>
            <el-radio :label="3">已发药</el-radio>
          </el-radio-group>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSubmit">确定</el-button>
      </template>
    </el-dialog>

    <el-dialog v-model="itemsDialogVisible" title="处方明细" width="800px">
      <el-button type="primary" @click="handleAddItem" style="margin-bottom: 15px">
        <el-icon><Plus /></el-icon>
        添加药品
      </el-button>
      <el-table :data="itemsData" border>
        <el-table-column prop="medicineName" label="药品名称" width="200" />
        <el-table-column prop="specification" label="规格" width="120" />
        <el-table-column prop="quantity" label="数量" width="80" />
        <el-table-column prop="dosage" label="用法用量" width="150" />
        <el-table-column prop="amount" label="金额" width="100">
          <template #default="{ row }">
            ¥{{ row.amount }}
          </template>
        </el-table-column>
      </el-table>
      <template #footer>
        <el-button @click="itemsDialogVisible = false">关闭</el-button>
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
const itemsData = ref([])
const dialogVisible = ref(false)
const itemsDialogVisible = ref(false)
const dialogTitle = ref('')
const formRef = ref(null)
const currentPrescriptionId = ref(null)

const form = reactive({
  id: null,
  prescriptionNo: '',
  recordId: null,
  patientId: null,
  doctorId: null,
  totalAmount: 0,
  status: 1
})

const rules = {
  recordId: [{ required: true, message: '请选择病历', trigger: 'change' }]
}

const loadData = async () => {
  try {
    const res = await request.get('/prescription/listByPatient/1')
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
  dialogTitle.value = '新增处方'
  Object.assign(form, {
    id: null,
    prescriptionNo: '',
    recordId: null,
    patientId: null,
    doctorId: null,
    totalAmount: 0,
    status: 1
  })
  dialogVisible.value = true
}

const handleEdit = (row) => {
  dialogTitle.value = '编辑处方'
  Object.assign(form, row)
  dialogVisible.value = true
}

const handleViewItems = async (row) => {
  currentPrescriptionId.value = row.id
  try {
    const res = await request.get(`/prescription/items/${row.id}`)
    itemsData.value = res.data || []
    itemsDialogVisible.value = true
  } catch (error) {
    ElMessage.error('加载明细失败')
  }
}

const handleAddItem = () => {
  ElMessage.info('添加药品功能待实现')
}

const handleSubmit = async () => {
  await formRef.value.validate()
  try {
    if (form.id) {
      await request.post('/prescription/update', form)
      ElMessage.success('更新成功')
    } else {
      await request.post('/prescription/add', form)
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
.prescription {
  padding: 20px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  font-weight: bold;
}
</style>