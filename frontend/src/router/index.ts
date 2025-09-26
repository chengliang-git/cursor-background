import { createRouter, createWebHistory } from 'vue-router'
import DepartmentManagement from '@/views/DepartmentManagement.vue'
import EmployeeManagement from '@/views/EmployeeManagement.vue'
import StandardManagement from '@/views/StandardManagement.vue'
import EvaluationManagement from '@/views/EvaluationManagement.vue'

const routes = [
  {
    path: '/',
    redirect: '/departments'
  },
  {
    path: '/departments',
    name: 'DepartmentManagement',
    component: DepartmentManagement
  },
  {
    path: '/employees',
    name: 'EmployeeManagement',
    component: EmployeeManagement
  },
  {
    path: '/standards',
    name: 'StandardManagement',
    component: StandardManagement
  },
  {
    path: '/evaluations',
    name: 'EvaluationManagement',
    component: EvaluationManagement
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

export default router