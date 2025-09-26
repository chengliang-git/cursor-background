import type { RouteRecordRaw } from 'vue-router'
import Dashboard from './views/Dashboard.vue'
import Departments from './views/Departments.vue'
import Employees from './views/Employees.vue'
import Standards from './views/Standards.vue'
import Evaluations from './views/Evaluations.vue'

const routes: RouteRecordRaw[] = [
  { path: '/', component: Dashboard },
  { path: '/departments', component: Departments },
  { path: '/employees', component: Employees },
  { path: '/standards', component: Standards },
  { path: '/evaluations', component: Evaluations }
]

export default routes

