<template>
  <el-card>
    <template #header>
      <div style="display:flex;justify-content:space-between;align-items:center">
        <span>员工管理</span>
        <div style="display:flex;gap:8px;align-items:center">
          <el-select v-model="selectedDept" placeholder="选择部门" style="width:180px">
            <el-option v-for="d in departments" :key="d.id" :value="d.id" :label="d.name" />
          </el-select>
          <el-input v-model="newName" placeholder="员工姓名" style="width:160px"/>
          <el-button type="primary" @click="addEmp">新增</el-button>
        </div>
      </div>
    </template>
    <el-table :data="employees" style="width:100%">
      <el-table-column prop="id" label="ID" width="80"/>
      <el-table-column prop="name" label="姓名"/>
      <el-table-column prop="department.name" label="部门"/>
      <el-table-column label="操作" width="120">
        <template #default="{ row }">
          <el-popconfirm title="确认删除?" @confirm="remove(row.id)">
            <template #reference>
              <el-button type="danger" link>删除</el-button>
            </template>
          </el-popconfirm>
        </template>
      </el-table-column>
    </el-table>
  </el-card>
</template>

<script setup lang="ts">
import { ref, onMounted, watch } from 'vue'
import http from '@/api/http'

interface Department { id: number; name: string }
interface Employee { id: number; name: string; department: Department }

const departments = ref<Department[]>([])
const employees = ref<Employee[]>([])
const selectedDept = ref<number>()
const newName = ref('')

async function loadDepts() {
  const { data } = await http.get<Department[]>('/departments')
  departments.value = data
}
async function loadEmployees() {
  const url = selectedDept.value ? `/employees/by-dept/${selectedDept.value}` : '/employees'
  const { data } = await http.get<Employee[]>(url)
  employees.value = data
}
async function addEmp() {
  if (!newName.value || !selectedDept.value) return
  await http.post('/employees', { name: newName.value, department: { id: selectedDept.value } })
  newName.value = ''
  await loadEmployees()
}
async function remove(id: number) {
  await http.delete(`/employees/${id}`)
  await loadEmployees()
}

watch(selectedDept, loadEmployees)
onMounted(async () => { await loadDepts(); await loadEmployees() })
</script>

