import { createRouter, createWebHistory, RouteRecordRaw } from 'vue-router'

const routes: RouteRecordRaw[] = [
  { path: '/', redirect: '/assessment' },
  { path: '/assessment', component: () => import('@/views/AssessmentPage.vue') },
  { path: '/departments', component: () => import('@/views/DepartmentsPage.vue') },
  { path: '/employees', component: () => import('@/views/EmployeesPage.vue') },
  { path: '/standards', component: () => import('@/views/StandardsPage.vue') }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

export default router

