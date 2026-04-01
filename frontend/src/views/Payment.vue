<template>
  <div class="payment">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>缴费管理</span>
          <el-button type="primary" @click="handleAdd">
            <el-icon><Plus /></el-icon>
            新增缴费
          </el-button>
        </div>
      </template>

      <el-table :data="tableData" border style="width: 100%">
        <el-table-column prop="paymentNo" label="缴费单号" width="150" />
        <el-table-column prop="patientName" label="患者姓名" width="120" />
        <el-table-column prop="totalAmount" label="总金额" width="120">
          <template #default="{ row }">
            ¥{{ row.totalAmount }}
          </template>
        </el-table-column>
        <el-table-column prop="paidAmount" label="实付金额" width="120">
          <template #default="{ row }">
            ¥{{ row.paidAmount }}
          </template>
        </el-table-column>
        <el-table-column prop="changeAmount" label="找零" width="100">
          <template #default="{ row }">
            ¥{{ row.changeAmount }}
          </template>
        </el-table-column>
        <el-table-column prop="paymentMethod" label="支付方式" width="100" />
        <el-table-column prop="createTime" label="创建时间" width="180" />
        <el-table-column prop="status" label="状态" width="100">
          <template #default="{ row }">
            <el-tag v-if="row.status === 1" type="warning">未缴费</el-tag>
            <el-tag v-else-if="row.status === 2" type="success">已缴费</el-tag>
            <el-tag v-else type="danger">已退费</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="200" fixed="right">
          <template #default="{ row }">
            <el-button type="primary" size="small" @click="handleEdit(row)">编辑</el-button>
            <el-button type="info" size="small" @click="handleViewItems(row)">查看明细</el-button>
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
        <el-form-item label="总金额" prop="totalAmount">
          <el-input-number v-model="form.totalAmount" :min="0" :precision="2" style="width: 100%" />
        </el-form-item>
        <el-form-item label="实付金额" prop="paidAmount">
          <el-input-number v-model="form.paidAmount" :min="0" :precision="2" style="width: 100%" @change="calculateChange" />
        </el-form-item>
        <el-form-item label="找零" prop="changeAmount">
          <el-input-number v-model="form.changeAmount" :min="0" :precision="2" disabled style="width: 100%" />
        </el-form-item>
        <el-form-item label="支付方式" prop="paymentMethod">
          <el-select v-model="form.paymentMethod" placeholder="请选择支付方式" style="width: 100%">
            <el-option label="现金" value="现金" />
            <el-option label="刷卡" value="刷卡" />
            <el-option label="微信" value="微信" />
            <el-option label="支付宝" value="支付宝" />
          </el-select>
        </el-form-item>
        <el-form-item label="状态" prop="status">
          <el-radio-group v-model="form.status">
            <el-radio :label="1">未缴费</el-radio>
            <el-radio :label="2">已缴费</el-radio>
            <el-radio :label="3">已退费</el-radio>
          </el-radio-group>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSubmit">确定</el-button>
      </template>
    </el-dialog>

    <el-dialog v-model="itemsDialogVisible" title="缴费明细" width="800px">
      <el-table :data="itemsData" border>
        <el-table-column prop="itemType" label="项目类型" width="120" />
        <el-table-column prop="itemName" label="项目名称" width="200" />
        <el-table-column prop="amount" label="金额" width="120">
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
const patientList = ref([])
const itemsData = ref([])
const dialogVisible = ref(false)
const itemsDialogVisible = ref(false)
const dialogTitle = ref('')
const formRef = ref(null)

const form = reactive({
  id: null,
  paymentNo: '',
  patientId: null,
  totalAmount: 0,
  paidAmount: 0,
  changeAmount: 0,
  paymentMethod: '',
  status: 1
})

const rules = {
  patientId: [{ required: true, message: '请选择患者', trigger: 'change' }],
  totalAmount: [{ required: true, message: '请输入总金额', trigger: 'blur' }],
  paymentMethod: [{ required: true, message: '请选择支付方式', trigger: 'change' }]
}

const loadData = async () => {
  try {
    const res = await request.get('/payment/listByPatient/1')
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

const calculateChange = () => {
  form.changeAmount = form.paidAmount - form.totalAmount
  if (form.changeAmount < 0) {
    form.changeAmount = 0
  }
}

const handleAdd = () => {
  dialogTitle.value = '新增缴费'
  Object.assign(form, {
    id: null,
    paymentNo: '',
    patientId: null,
    totalAmount: 0,
    paidAmount: 0,
    changeAmount: 0,
    paymentMethod: '',
    status: 1
  })
  dialogVisible.value = true
}

const handleEdit = (row) => {
  dialogTitle.value = '编辑缴费'
  Object.assign(form, row)
  dialogVisible.value = true
}

const handleViewItems = async (row) => {
  try {
    const res = await request.get(`/payment/items/${row.id}`)
    itemsData.value = res.data || []
    itemsDialogVisible.value = true
  } catch (error) {
    ElMessage.error('加载明细失败')
  }
}

const handleSubmit = async () => {
  await formRef.value.validate()
  try {
    if (form.id) {
      await request.post('/payment/update', form)
      ElMessage.success('更新成功')
    } else {
      await request.post('/payment/add', form)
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
})
</script>

<style scoped>
.payment {
  padding: 20px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  font-weight: bold;
}
</style>