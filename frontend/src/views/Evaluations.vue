<template>
  <div>
    <el-card>
      <template #header>
        <div style="display:flex;gap:12px;align-items:center">
          <span>月度考核</span>
          <el-input-number v-model="year" :min="2000" :max="2100" />
          <el-select v-model="month" placeholder="月份" style="width:120px">
            <el-option v-for="m in 12" :key="m" :label="m + '月'" :value="m"/>
          </el-select>
          <el-button type="primary" @click="ensure">创建/选择周期</el-button>
        </div>
      </template>
      <div v-if="period">
        <div style="display:flex;gap:12px;align-items:center;margin-bottom:12px">
          <el-select v-model="selectedEmployeeId" placeholder="选择员工" style="width:240px">
            <el-option v-for="e in employees" :key="e.id" :label="e.name" :value="e.id" />
          </el-select>
          <el-button type="primary" :disabled="!selectedEmployeeId" @click="saveScores">保存评分</el-button>
          <el-button :disabled="!selectedEmployeeId" @click="exportCsv">导出明细</el-button>
        </div>

        <el-table :data="scoreRows">
          <el-table-column prop="categoryName" label="分类" width="160"/>
          <el-table-column prop="content" label="标准内容"/>
          <el-table-column prop="referenceValue" label="参考值" width="120"/>
          <el-table-column label="评分值" width="160">
            <template #default="{ row }">
              <el-input-number v-model="row.score" :step="1" :precision="2" />
            </template>
          </el-table-column>
          <el-table-column label="备注">
            <template #default="{ row }">
              <el-input v-model="row.remark" />
            </template>
          </el-table-column>
        </el-table>

        <div style="text-align:right;margin-top:10px">
          <strong>总分：{{ totalScore }}</strong>
        </div>
      </div>
    </el-card>
  </div>
</template>

<script setup lang="ts">
import { ref, computed, onMounted, watch } from 'vue'
import { listEmployees, listItems, ensurePeriod, listRecordsByPeriod, upsertRecord, exportEmployeeCsv } from '@/api'

const year = ref(new Date().getFullYear())
const month = ref(new Date().getMonth() + 1)
const period = ref<any>(null)

const employees = ref<any[]>([])
const items = ref<any[]>([])

const selectedEmployeeId = ref<number | null>(null)
const scoreRows = ref<any[]>([])

const totalScore = computed(() => scoreRows.value.reduce((sum, r) => sum + (Number(r.score) || 0), 0))

async function ensure() {
  period.value = await ensurePeriod({ year: year.value, month: month.value })
  await refreshRecords()
}

async function refreshRecords() {
  if (!period.value) return
  const records = await listRecordsByPeriod(period.value.id)
  if (selectedEmployeeId.value) fillFromRecord(records.find((r: any) => r.employeeId === selectedEmployeeId.value))
}

function fillFromRecord(record: any) {
  // Initialize from items then overlay existing scores
  const map: Record<number, any> = {}
  for (const it of items.value) {
    map[it.id] = {
      standardItemId: it.id,
      categoryName: it.category?.name,
      content: it.content,
      referenceValue: it.referenceValue,
      score: 0,
      remark: ''
    }
  }
  if (record?.items) {
    for (const s of record.items) {
      if (map[s.standardItemId]) {
        map[s.standardItemId].score = s.score ?? 0
        map[s.standardItemId].remark = s.remark ?? ''
      }
    }
  }
  scoreRows.value = Object.values(map)
}

async function saveScores() {
  if (!selectedEmployeeId.value || !period.value) return
  const payload = {
    employeeId: selectedEmployeeId.value,
    periodId: period.value.id,
    items: scoreRows.value.map(r => ({ standardItemId: r.standardItemId, score: Number(r.score) || 0, remark: r.remark }))
  }
  await upsertRecord(payload)
  await refreshRecords()
}

async function exportCsv() {
  if (!selectedEmployeeId.value || !period.value) return
  const blob = await exportEmployeeCsv(period.value.id, selectedEmployeeId.value)
  const url = URL.createObjectURL(blob)
  const a = document.createElement('a')
  a.href = url
  a.download = `employee-${selectedEmployeeId.value}-${year.value}-${month.value}.csv`
  a.click()
  URL.revokeObjectURL(url)
}

watch(selectedEmployeeId, async () => {
  if (!selectedEmployeeId.value) return
  await refreshRecords()
})

onMounted(async () => {
  employees.value = await listEmployees()
  items.value = await listItems()
  fillFromRecord(null)
})
</script>

