<template>
  <el-card>
    <template #header>
      <div style="display:flex;justify-content:space-between;align-items:center">
        <span>部门管理</span>
        <div>
          <el-input v-model="newDept" placeholder="部门名称" style="width:200px;margin-right:8px"/>
          <el-button type="primary" @click="addDept">新增</el-button>
        </div>
      </div>
    </template>
    <el-table :data="departments" style="width:100%">
      <el-table-column prop="id" label="ID" width="80"/>
      <el-table-column prop="name" label="名称"/>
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
import { ref, onMounted } from 'vue'
import http from '@/api/http'

interface Department { id: number; name: string }
const departments = ref<Department[]>([])
const newDept = ref('')

async function load() {
  const { data } = await http.get<Department[]>('/departments')
  departments.value = data
}
async function addDept() {
  if (!newDept.value) return
  await http.post('/departments', { name: newDept.value })
  newDept.value = ''
  await load()
}
async function remove(id: number) {
  await http.delete(`/departments/${id}`)
  await load()
}

onMounted(load)
</script>

