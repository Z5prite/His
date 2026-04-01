<template>
  <div class="medicalRecord">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>病历管理</span>
          <el-button type="primary" @click="handleAdd">
            <el-icon><Plus /></el-icon>
            新增病历
          </el-button>
        </div>
      </template>

      <el-table :data="tableData" border style="width: 100%">
        <el-table-column prop="recordNo" label="病历号" width="150" />
        <el-table-column prop="patientName" label="患者姓名" width="120" />
        <el-table-column prop="doctorName" label="医生姓名" width="120" />
        <el-table-column prop="chiefComplaint" label="主诉" width="200" show-overflow-tooltip />
        <el-table-column prop="diagnosis" label="诊断结果" width="200" show-overflow-tooltip />
        <el-table-column prop="createTime" label="创建时间" width="180" />
        <el-table-column prop="status" label="状态" width="100">
          <template #default="{ row }">
            <el-tag v-if="row.status === 1" type="warning">未完成</el-tag>
            <el-tag v-else type="success">已完成</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="180" fixed="right">
          <template #default="{ row }">
            <el-button type="primary" size="small" @click="handleEdit(row)">编辑</el-button>
            <el-button type="info" size="small" @click="handleView(row)">查看</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <el-dialog v-model="dialogVisible" :title="dialogTitle" width="900px">
      <el-form :model="form" :rules="rules" ref="formRef" label-width="100px">
        <el-form-item label="挂号单" prop="regId">
          <el-select v-model="form.regId" placeholder="请选择挂号单" filterable style="width: 100%" @change="handleRegChange">
            <el-option
              v-for="reg in regList"
              :key="reg.id"
              :label="`${reg.patientName} - ${reg.doctorName} (${reg.regDate})`"
              :value="reg.id"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="主诉" prop="chiefComplaint">
          <el-input v-model="form.chiefComplaint" type="textarea" :rows="2" placeholder="请输入主诉" />
        </el-form-item>
        <el-form-item label="现病史" prop="presentIllness">
          <el-input v-model="form.presentIllness" type="textarea" :rows="3" placeholder="请输入现病史" />
        </el-form-item>
        <el-form-item label="既往史" prop="pastHistory">
          <el-input v-model="form.pastHistory" type="textarea" :rows="2" placeholder="请输入既往史" />
        </el-form-item>
        <el-form-item label="体格检查" prop="physicalExam">
          <el-input v-model="form.physicalExam" type="textarea" :rows="3" placeholder="请输入体格检查结果" />
        </el-form-item>
        <el-form-item label="诊断结果" prop="diagnosis">
          <el-input v-model="form.diagnosis" type="textarea" :rows="2" placeholder="请输入诊断结果" />
        </el-form-item>
        <el-form-item label="医嘱" prop="advice">
          <el-input v-model="form.advice" type="textarea" :rows="3" placeholder="请输入医嘱" />
        </el-form-item>
        <el-form-item label="状态" prop="status">
          <el-radio-group v-model="form.status">
            <el-radio :label="1">未完成</el-radio>
            <el-radio :label="2">已完成</el-radio>
          </el-radio-group>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSubmit">确定</el-button>
      </template>
    </el-dialog>

    <el-dialog v-model="viewDialogVisible" title="病历详情" width="800px">
      <el-descriptions :column="1" border>
        <el-descriptions-item label="病历号">{{ viewData.recordNo }}</el-descriptions-item>
        <el-descriptions-item label="患者姓名">{{ viewData.patientName }}</el-descriptions-item>
        <el-descriptions-item label="医生姓名">{{ viewData.doctorName }}</el-descriptions-item>
        <el-descriptions-item label="主诉">{{ viewData.chiefComplaint }}</el-descriptions-item>
        <el-descriptions-item label="现病史">{{ viewData.presentIllness }}</el-descriptions-item>
        <el-descriptions-item label="既往史">{{ viewData.pastHistory }}</el-descriptions-item>
        <el-descriptions-item label="体格检查">{{ viewData.physicalExam }}</el-descriptions-item>
        <el-descriptions-item label="诊断结果">{{ viewData.diagnosis }}</el-descriptions-item>
        <el-descriptions-item label="医嘱">{{ viewData.advice }}</el-descriptions-item>
        <el-descriptions-item label="创建时间">{{ viewData.createTime }}</el-descriptions-item>
      </el-descriptions>
      <template #footer>
        <el-button @click="viewDialogVisible = false">关闭</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import request from '@/utils/request'

const tableData = ref([])
const regList = ref([])
const dialogVisible = ref(false)
const viewDialogVisible = ref(false)
const dialogTitle = ref('')
const formRef = ref(null)

const form = reactive({
  id: null,
  recordNo: '',
  regId: null,
  patientId: null,
  doctorId: null,
  deptId: null,
  chiefComplaint: '',
  presentIllness: '',
  pastHistory: '',
  physicalExam: '',
  diagnosis: '',
  advice: '',
  status: 1
})

const viewData = reactive({
  recordNo: '',
  patientName: '',
  doctorName: '',
  chiefComplaint: '',
  presentIllness: '',
  pastHistory: '',
  physicalExam: '',
  diagnosis: '',
  advice: '',
  createTime: ''
})

const rules = {
  regId: [{ required: true, message: '请选择挂号单', trigger: 'change' }],
  chiefComplaint: [{ required: true, message: '请输入主诉', trigger: 'blur' }]
}

const loadData = async () => {
  try {
    const res = await request.get('/medicalRecord/listByPatient/1')
    tableData.value = res.data || []
  } catch (error) {
    ElMessage.error('加载数据失败')
  }
}

const loadRegistrations = async () => {
  try {
    const res = await request.get('/registration/listByDate/' + new Date().toISOString().split('T')[0])
    regList.value = (res.data || []).filter(r => r.status === 1)
  } catch (error) {
    ElMessage.error('加载挂号列表失败')
  }
}

const handleRegChange = (regId) => {
  const reg = regList.value.find(r => r.id === regId)
  if (reg) {
    form.patientId = reg.patientId
    form.doctorId = reg.doctorId
    form.deptId = reg.deptId
  }
}

const handleAdd = () => {
  dialogTitle.value = '新增病历'
  Object.assign(form, {
    id: null,
    recordNo: '',
    regId: null,
    patientId: null,
    doctorId: null,
    deptId: null,
    chiefComplaint: '',
    presentIllness: '',
    pastHistory: '',
    physicalExam: '',
    diagnosis: '',
    advice: '',
    status: 1
  })
  dialogVisible.value = true
}

const handleEdit = (row) => {
  dialogTitle.value = '编辑病历'
  Object.assign(form, row)
  dialogVisible.value = true
}

const handleView = (row) => {
  Object.assign(viewData, row)
  viewDialogVisible.value = true
}

const handleSubmit = async () => {
  await formRef.value.validate()
  try {
    if (form.id) {
      await request.post('/medicalRecord/update', form)
      ElMessage.success('更新成功')
    } else {
      await request.post('/medicalRecord/add', form)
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
  loadRegistrations()
})
</script>

<style scoped>
.medicalRecord {
  padding: 20px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  font-weight: bold;
}
</style>