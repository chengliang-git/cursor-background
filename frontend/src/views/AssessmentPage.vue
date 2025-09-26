<template>
  <el-card>
    <template #header>
      <div style="display:flex;gap:12px;align-items:center">
        <span>月度考核</span>
        <el-date-picker v-model="month" type="month" placeholder="选择月份" value-format="YYYY-MM" />
        <el-select v-model="deptId" placeholder="选择部门" style="width:180px">
          <el-option v-for="d in departments" :key="d.id" :value="d.id" :label="d.name" />
        </el-select>
        <el-select v-model="employeeId" placeholder="选择员工" style="width:180px">
          <el-option v-for="e in employees" :key="e.id" :value="e.id" :label="e.name" />
        </el-select>
        <el-button type="primary" @click="save" :disabled="!canSave">保存评分</el-button>
        <el-button @click="exportCsv" :disabled="!canSave">导出CSV</el-button>
      </div>
    </template>

    <el-row :gutter="12">
      <el-col :span="8">
        <el-card>
          <template #header>分类</template>
          <el-table :data="categories" @row-click="selectCategory">
            <el-table-column prop="name" label="名称" />
          </el-table>
        </el-card>
      </el-col>
      <el-col :span="16">
        <el-card>
          <template #header>
            <div style="display:flex;justify-content:space-between;align-items:center">
              <span>评分明细</span>
              <el-tag type="success">总分: {{ totalScore }}</el-tag>
            </div>
          </template>
          <el-table :data="standards">
            <el-table-column prop="content" label="标准内容" />
            <el-table-column prop="referenceScore" label="参考值" width="120" />
            <el-table-column label="评分值" width="180">
              <template #default="{ row }">
                <el-input-number v-model="scores[row.id]" :min="-1000" :max="1000" />
              </template>
            </el-table-column>
          </el-table>
        </el-card>
      </el-col>
    </el-row>
  </el-card>
</template>

<script setup lang="ts">
import { computed, onMounted, reactive, ref, watch } from 'vue'
import http from '@/api/http'

interface Department { id: number; name: string }
interface Employee { id: number; name: string }
interface Category { id: number; name: string }
interface Standard { id: number; content: string; referenceScore: number }

const month = ref<string>()
const deptId = ref<number>()
const employeeId = ref<number>()
const departments = ref<Department[]>([])
const employees = ref<Employee[]>([])
const categories = ref<Category[]>([])
const standards = ref<Standard[]>([])
const selectedCategoryId = ref<number>()
const scores = reactive<Record<number, number>>({})

const canSave = computed(() => !!(employeeId.value && month.value))
const totalScore = computed(() => Object.values(scores).reduce((a, b) => a + (b || 0), 0))

async function loadDepartments() {
  const { data } = await http.get<Department[]>('/departments')
  departments.value = data
}
async function loadEmployees() {
  const url = deptId.value ? `/employees/by-dept/${deptId.value}` : '/employees'
  const { data } = await http.get<Employee[]>(url)
  employees.value = data
}
async function loadCategories() {
  const { data } = await http.get<Category[]>('/standards/categories')
  categories.value = data
}
async function loadStandards() {
  if (!selectedCategoryId.value) { standards.value = []; return }
  const { data } = await http.get<Standard[]>(`/standards/by-category/${selectedCategoryId.value}`)
  standards.value = data
  for (const s of data) {
    if (scores[s.id] === undefined) scores[s.id] = 0
  }
}
function selectCategory(row: Category) {
  selectedCategoryId.value = row.id
  loadStandards()
}

async function save() {
  if (!canSave.value || !month.value || !employeeId.value) return
  const payload = {
    employeeId: employeeId.value,
    month: month.value,
    scores: Object.entries(scores).map(([standardId, score]) => ({ standardId: Number(standardId), score }))
  }
  await http.post('/assessments', payload)
}

async function exportCsv() {
  if (!canSave.value || !month.value || !employeeId.value) return
  const resp = await http.get(`/assessments/employee/${employeeId.value}/export`, { params: { month: month.value }, responseType: 'blob' })
  const url = window.URL.createObjectURL(resp.data)
  const a = document.createElement('a')
  a.href = url
  a.download = `employee-${employeeId.value}-${month.value}.csv`
  a.click()
  URL.revokeObjectURL(url)
}

watch(deptId, loadEmployees)
onMounted(async () => { await Promise.all([loadDepartments(), loadEmployees(), loadCategories()]) })
</script>

