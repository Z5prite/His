import { createRouter, createWebHistory } from 'vue-router'

const routes = [
  {
    path: '/login',
    name: 'Login',
    component: () => import('@/views/Login.vue'),
    meta: { requiresAuth: false }
  },
  {
    path: '/',
    name: 'Home',
    component: () => import('@/views/Home.vue'),
    meta: { requiresAuth: true }
  },
  {
    path: '/patient',
    name: 'Patient',
    component: () => import('@/views/Patient.vue'),
    meta: { requiresAuth: true }
  },
  {
    path: '/registration',
    name: 'Registration',
    component: () => import('@/views/Registration.vue'),
    meta: { requiresAuth: true }
  },
  {
    path: '/medicalRecord',
    name: 'MedicalRecord',
    component: () => import('@/views/MedicalRecord.vue'),
    meta: { requiresAuth: true }
  },
  {
    path: '/prescription',
    name: 'Prescription',
    component: () => import('@/views/Prescription.vue'),
    meta: { requiresAuth: true }
  },
  {
    path: '/inspection',
    name: 'Inspection',
    component: () => import('@/views/Inspection.vue'),
    meta: { requiresAuth: true }
  },
  {
    path: '/test',
    name: 'Test',
    component: () => import('@/views/Test.vue'),
    meta: { requiresAuth: true }
  },
  {
    path: '/treatment',
    name: 'Treatment',
    component: () => import('@/views/Treatment.vue'),
    meta: { requiresAuth: true }
  },
  {
    path: '/payment',
    name: 'Payment',
    component: () => import('@/views/Payment.vue'),
    meta: { requiresAuth: true }
  },
  {
    path: '/medicine',
    name: 'Medicine',
    component: () => import('@/views/Medicine.vue'),
    meta: { requiresAuth: true }
  },
  {
    path: '/doctor',
    name: 'Doctor',
    component: () => import('@/views/Doctor.vue'),
    meta: { requiresAuth: true }
  },
  {
    path: '/department',
    name: 'Department',
    component: () => import('@/views/Department.vue'),
    meta: { requiresAuth: true }
  },
  {
    path: '/admin',
    name: 'Admin',
    component: () => import('@/views/admin/Admin.vue'),
    meta: { requiresAuth: true },
    children: [
      {
        path: 'user',
        name: 'UserManagement',
        component: () => import('@/views/admin/UserManagement.vue'),
        meta: { requiresAuth: true }
      },
      {
        path: 'permission',
        name: 'PermissionManagement',
        component: () => import('@/views/admin/PermissionManagement.vue'),
        meta: { requiresAuth: true }
      },
      {
        path: 'statistics',
        name: 'DataStatistics',
        component: () => import('@/views/admin/DataStatistics.vue'),
        meta: { requiresAuth: true }
      },
      {
        path: 'system',
        name: 'SystemConfig',
        component: () => import('@/views/admin/SystemConfig.vue'),
        meta: { requiresAuth: true }
      }
    ]
  },
  {
    path: '/profile',
    name: 'Profile',
    component: () => import('@/views/Profile.vue'),
    meta: { requiresAuth: true }
  },
  {
    path: '/settings',
    name: 'Settings',
    component: () => import('@/views/Settings.vue'),
    meta: { requiresAuth: true }
  },
  // 404路由
  {
    path: '/:pathMatch(.*)*',
    redirect: '/login'
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

// 路由守卫
router.beforeEach((to, from, next) => {
  const requiresAuth = to.meta.requiresAuth !== false
  const token = localStorage.getItem('token')
  
  if (requiresAuth && !token) {
    // 需要认证但没有token，重定向到登录页
    next('/login')
  } else if (to.path === '/login' && token) {
    // 已登录用户访问登录页，重定向到首页
    next('/')
  } else {
    next()
  }
})

export default router