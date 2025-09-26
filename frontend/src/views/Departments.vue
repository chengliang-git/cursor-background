<template>
  <div>
    <el-card>
      <template #header>
        <div style="display:flex;justify-content:space-between;align-items:center">
          <span>部门管理</span>
          <el-button type="primary" @click="openCreate">新增部门</el-button>
        </div>
      </template>
      <el-table :data="departments" style="width:100%">
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="name" label="名称" />
        <el-table-column prop="description" label="描述" />
        <el-table-column label="操作" width="200">
          <template #default="{ row }">
            <el-button size="small" @click="openEdit(row)">编辑</el-button>
            <el-button size="small" type="danger" @click="onDelete(row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <el-dialog v-model="visible" :title="form.id ? '编辑部门' : '新增部门'">
      <el-form :model="form" label-width="80px">
        <el-form-item label="名称">
          <el-input v-model="form.name" />
        </el-form-item>
        <el-form-item label="描述">
          <el-input v-model="form.description" />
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
import { listDepartments, createDepartment, updateDepartment, deleteDepartment } from '@/api'

const departments = ref<any[]>([])
const visible = ref(false)
const form = ref<{ id?: number; name: string; description?: string }>({ name: '' })

async function fetchData() {
  departments.value = await listDepartments()
}

function openCreate() {
  form.value = { name: '', description: '' }
  visible.value = true
}

function openEdit(row: any) {
  form.value = { id: row.id, name: row.name, description: row.description }
  visible.value = true
}

async function onSubmit() {
  if (!form.value.name) return
  if (form.value.id) {
    await updateDepartment(form.value.id, { name: form.value.name, description: form.value.description })
  } else {
    await createDepartment({ name: form.value.name, description: form.value.description })
  }
  visible.value = false
  await fetchData()
}

async function onDelete(row: any) {
  await deleteDepartment(row.id)
  await fetchData()
}

onMounted(fetchData)
</script>

