<template>
  <div>
    <el-card>
      <template #header>
        <div style="display:flex;justify-content:space-between;align-items:center">
          <span>员工管理</span>
          <el-button type="primary" @click="openCreate">新增员工</el-button>
        </div>
      </template>
      <el-table :data="employees" style="width:100%">
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="name" label="姓名" />
        <el-table-column prop="jobTitle" label="岗位" />
        <el-table-column prop="department.name" label="部门" />
        <el-table-column label="操作" width="220">
          <template #default="{ row }">
            <el-button size="small" @click="openEdit(row)">编辑</el-button>
            <el-button size="small" type="danger" @click="onDelete(row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <el-dialog v-model="visible" :title="form.id ? '编辑员工' : '新增员工'">
      <el-form :model="form" label-width="80px">
        <el-form-item label="姓名">
          <el-input v-model="form.name" />
        </el-form-item>
        <el-form-item label="岗位">
          <el-input v-model="form.jobTitle" />
        </el-form-item>
        <el-form-item label="部门">
          <el-select v-model="form.departmentId" style="width:100%">
            <el-option v-for="d in departments" :key="d.id" :label="d.name" :value="d.id" />
          </el-select>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="visible=false">取消</el-button>
        <el-button type="primary" @click="onSubmit">保存</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { listEmployees, createEmployee, updateEmployee, deleteEmployee, listDepartments } from '@/api'

const employees = ref<any[]>([])
const departments = ref<any[]>([])
const visible = ref(false)
const form = ref<{ id?: number; name: string; jobTitle?: string; departmentId?: number }>({ name: '' })

async function fetchData() {
  employees.value = await listEmployees()
  departments.value = await listDepartments()
}

function openCreate() {
  form.value = { name: '', jobTitle: '', departmentId: departments.value[0]?.id }
  visible.value = true
}

function openEdit(row: any) {
  form.value = { id: row.id, name: row.name, jobTitle: row.jobTitle, departmentId: row.department.id }
  visible.value = true
}

async function onSubmit() {
  if (!form.value.name || !form.value.departmentId) return
  if (form.value.id) {
    await updateEmployee(form.value.id, { name: form.value.name, jobTitle: form.value.jobTitle, departmentId: form.value.departmentId })
  } else {
    await createEmployee({ name: form.value.name, jobTitle: form.value.jobTitle, departmentId: form.value.departmentId! })
  }
  visible.value = false
  await fetchData()
}

async function onDelete(row: any) {
  await deleteEmployee(row.id)
  await fetchData()
}

onMounted(fetchData)
</script>

