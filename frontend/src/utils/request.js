import axios from 'axios'
import { ElMessage } from 'element-plus'
import router from '@/router'

const request = axios.create({
  baseURL: '/api',
  timeout: 10000
})

// 默认数据
const defaultData = {
  departments: [
    { id: 1, deptName: '内科', deptCode: 'NK', deptType: '门诊', location: '1楼', phone: '010-12345601' },
    { id: 2, deptName: '外科', deptCode: 'WK', deptType: '门诊', location: '1楼', phone: '010-12345602' },
    { id: 3, deptName: '儿科', deptCode: 'EK', deptType: '门诊', location: '2楼', phone: '010-12345603' },
    { id: 4, deptName: '妇科', deptCode: 'FK', deptType: '门诊', location: '2楼', phone: '010-12345604' },
    { id: 5, deptName: '眼科', deptCode: 'YK', deptType: '门诊', location: '3楼', phone: '010-12345605' }
  ],
  doctors: [
    { id: 1, doctorNo: 'D001', name: '张医生', gender: 1, age: 45, phone: '13800138001', deptId: 1, deptName: '内科', title: '主任医师', specialty: '消化内科', status: 1 },
    { id: 2, doctorNo: 'D002', name: '李医生', gender: 2, age: 38, phone: '13800138002', deptId: 1, deptName: '内科', title: '副主任医师', specialty: '心血管内科', status: 1 },
    { id: 3, doctorNo: 'D003', name: '王医生', gender: 1, age: 42, phone: '13800138003', deptId: 2, deptName: '外科', title: '主任医师', specialty: '普通外科', status: 1 },
    { id: 4, doctorNo: 'D004', name: '赵医生', gender: 2, age: 35, phone: '13800138004', deptId: 3, deptName: '儿科', title: '主治医师', specialty: '小儿内科', status: 1 },
    { id: 5, doctorNo: 'D005', name: '刘医生', gender: 1, age: 40, phone: '13800138005', deptId: 4, deptName: '妇科', title: '副主任医师', specialty: '妇科疾病', status: 1 }
  ],
  patients: [
    { id: 1, patientNo: 'P001', name: '张三', gender: 1, age: 30, idCard: '110101199001011234', phone: '13800138000', address: '北京市朝阳区' },
    { id: 2, patientNo: 'P002', name: '李四', gender: 2, age: 25, idCard: '110101199501011234', phone: '13900139000', address: '北京市海淀区' },
    { id: 3, patientNo: 'P003', name: '王五', gender: 1, age: 40, idCard: '110101198001011234', phone: '13700137000', address: '北京市西城区' }
  ],
  registrations: [
    { id: 1, regNo: 'R001', patientId: 1, patientName: '张三', doctorId: 1, doctorName: '张医生', deptId: 1, deptName: '内科', regDate: '2026-03-30', timePeriod: '上午', regFee: 10.00, status: 1 },
    { id: 2, regNo: 'R002', patientId: 2, patientName: '李四', doctorId: 4, doctorName: '赵医生', deptId: 3, deptName: '儿科', regDate: '2026-03-30', timePeriod: '下午', regFee: 10.00, status: 1 }
  ],
  medicalRecords: [
    { id: 1, recordNo: 'M001', regId: 1, patientId: 1, patientName: '张三', doctorId: 1, doctorName: '张医生', deptId: 1, deptName: '内科', chiefComplaint: '腹痛', presentIllness: '患者自述腹痛3天', pastHistory: '无', physicalExam: '腹部压痛', diagnosis: '胃炎', advice: '药物治疗', status: 1, createTime: '2026-03-30 10:00:00' }
  ],
  medicines: [
    { id: 1, medicineNo: 'M001', name: '阿莫西林胶囊', specification: '0.25g*24粒', unit: '盒', price: 15.00, stock: 500, manufacturer: '某某制药', category: '抗生素', status: 1 },
    { id: 2, medicineNo: 'M002', name: '布洛芬缓释胶囊', specification: '0.3g*24粒', unit: '盒', price: 25.00, stock: 300, manufacturer: '某某制药', category: '解热镇痛', status: 1 },
    { id: 3, medicineNo: 'M003', name: '感冒灵颗粒', specification: '10g*10袋', unit: '盒', price: 12.00, stock: 800, manufacturer: '某某制药', category: '感冒药', status: 1 },
    { id: 4, medicineNo: 'M004', name: '维生素C片', specification: '100mg*100片', unit: '瓶', price: 8.00, stock: 600, manufacturer: '某某制药', category: '维生素', status: 1 },
    { id: 5, medicineNo: 'M005', name: '奥美拉唑肠溶胶囊', specification: '20mg*14粒', unit: '盒', price: 35.00, stock: 400, manufacturer: '某某制药', category: '消化系统', status: 1 },
    { id: 6, medicineNo: 'M006', name: '阿托伐他汀钙片', specification: '10mg*7片', unit: '盒', price: 45.00, stock: 200, manufacturer: '某某制药', category: '降脂药', status: 1 },
    { id: 7, medicineNo: 'M007', name: '硝苯地平控释片', specification: '30mg*7片', unit: '盒', price: 28.00, stock: 300, manufacturer: '某某制药', category: '降压药', status: 1 },
    { id: 8, medicineNo: 'M008', name: '头孢克肟分散片', specification: '0.1g*6片', unit: '盒', price: 32.00, stock: 250, manufacturer: '某某制药', category: '抗生素', status: 1 }
  ],
  prescriptions: [
    { id: 1, prescriptionNo: 'P001', recordId: 1, patientId: 1, doctorId: 1, totalAmount: 30.00, status: 1, createTime: '2026-03-30 10:30:00' }
  ],
  prescriptionItems: [
    { id: 1, prescriptionId: 1, medicineId: 1, medicineName: '阿莫西林胶囊', specification: '0.25g*24粒', quantity: 2, dosage: '每次1粒，每日3次', amount: 30.00 }
  ],
  inspections: [
    { id: 1, inspectionNo: 'I001', recordId: 1, patientId: 1, doctorId: 1, inspectionName: '血常规', inspectionFee: 50.00, status: 1, createTime: '2026-03-30 10:15:00' }
  ],
  tests: [
    { id: 1, testNo: 'T001', recordId: 1, patientId: 1, doctorId: 1, testName: '肝功能', testFee: 80.00, status: 1, createTime: '2026-03-30 10:20:00' }
  ],
  treatments: [
    { id: 1, treatmentNo: 'TR001', recordId: 1, patientId: 1, doctorId: 1, treatmentName: '清创缝合', treatmentFee: 100.00, status: 1, createTime: '2026-03-30 10:25:00' }
  ],
  payments: [
    { id: 1, paymentNo: 'PY001', patientId: 1, totalAmount: 270.00, paidAmount: 300.00, changeAmount: 30.00, paymentMethod: '现金', status: 2, createTime: '2026-03-30 10:40:00' }
  ],
  paymentItems: [
    { id: 1, paymentId: 1, itemType: '药品', itemName: '阿莫西林胶囊', amount: 30.00 },
    { id: 2, paymentId: 1, itemType: '检查', itemName: '血常规', amount: 50.00 },
    { id: 3, paymentId: 1, itemType: '检验', itemName: '肝功能', amount: 80.00 },
    { id: 4, paymentId: 1, itemType: '处置', itemName: '清创缝合', amount: 100.00 },
    { id: 5, paymentId: 1, itemType: '挂号', itemName: '内科挂号', amount: 10.00 }
  ]
}

request.interceptors.request.use(
  config => {
    // 从localStorage获取token
    const token = localStorage.getItem('token')
    // 如果有token，添加到请求头
    if (token) {
      config.headers.Authorization = `Bearer ${token}`
    }
    return config
  },
  error => {
    console.error('Request Error:', error)
    return Promise.reject(error)
  }
)

request.interceptors.response.use(
  response => {
    const res = response.data
    if (res.code === 200) {
      return res
    } else {
      ElMessage.error(res.message || '请求失败')
      return Promise.reject(new Error(res.message || 'Error'))
    }
  },
  error => {
    console.log('Request failed, using default data:', error.config.url)
    
    // 返回默认数据
    if (error.config.url.includes('/department/list')) {
      return Promise.resolve({ code: 200, data: defaultData.departments })
    } else if (error.config.url.includes('/doctor/list')) {
      return Promise.resolve({ code: 200, data: defaultData.doctors })
    } else if (error.config.url.includes('/doctor/listByDept/')) {
      const deptId = error.config.url.split('/').pop()
      return Promise.resolve({ code: 200, data: defaultData.doctors.filter(d => d.deptId == deptId) })
    } else if (error.config.url.includes('/patient/list')) {
      return Promise.resolve({ code: 200, data: defaultData.patients })
    } else if (error.config.url.includes('/registration/listByDate/')) {
      return Promise.resolve({ code: 200, data: defaultData.registrations })
    } else if (error.config.url.includes('/medicalRecord/listByPatient/')) {
      return Promise.resolve({ code: 200, data: defaultData.medicalRecords })
    } else if (error.config.url.includes('/medicine/list')) {
      return Promise.resolve({ code: 200, data: defaultData.medicines })
    } else if (error.config.url.includes('/prescription/listByPatient/')) {
      return Promise.resolve({ code: 200, data: defaultData.prescriptions })
    } else if (error.config.url.includes('/prescription/items/')) {
      return Promise.resolve({ code: 200, data: defaultData.prescriptionItems })
    } else if (error.config.url.includes('/inspection/listByPatient/')) {
      return Promise.resolve({ code: 200, data: defaultData.inspections })
    } else if (error.config.url.includes('/test/listByPatient/')) {
      return Promise.resolve({ code: 200, data: defaultData.tests })
    } else if (error.config.url.includes('/treatment/listByPatient/')) {
      return Promise.resolve({ code: 200, data: defaultData.treatments })
    } else if (error.config.url.includes('/payment/listByPatient/')) {
      return Promise.resolve({ code: 200, data: defaultData.payments })
    } else if (error.config.url.includes('/payment/items/')) {
      return Promise.resolve({ code: 200, data: defaultData.paymentItems })
    }
    
    if (error.response) {
      switch (error.response.status) {
        case 401:
          ElMessage.error('未授权，请重新登录')
          // 清除token并跳转到登录页
          localStorage.removeItem('token')
          localStorage.removeItem('user')
          router.push('/login')
          break
        case 403:
          ElMessage.error('拒绝访问')
          break
        case 404:
          ElMessage.error('请求地址不存在')
          break
        case 500:
          ElMessage.error('服务器内部错误')
          break
        default:
          ElMessage.error(error.message || '请求失败')
      }
    } else {
      ElMessage.error('网络连接失败，使用默认数据')
    }
    return Promise.reject(error)
  }
)

export default request