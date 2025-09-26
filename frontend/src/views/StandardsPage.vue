<template>
  <el-row :gutter="12">
    <el-col :span="8">
      <el-card>
        <template #header>
          <div style="display:flex;justify-content:space-between;align-items:center">
            <span>标准分类</span>
            <div>
              <el-input v-model="newCategory" placeholder="分类名称" style="width:160px;margin-right:8px"/>
              <el-button type="primary" @click="addCategory">新增</el-button>
            </div>
          </div>
        </template>
        <el-table :data="categories" @row-click="onSelectCategory">
          <el-table-column prop="id" label="ID" width="80"/>
          <el-table-column prop="name" label="名称"/>
          <el-table-column label="操作" width="120">
            <template #default="{ row }">
              <el-popconfirm title="确认删除?" @confirm="removeCategory(row.id)">
                <template #reference>
                  <el-button type="danger" link>删除</el-button>
                </template>
              </el-popconfirm>
            </template>
          </el-table-column>
        </el-table>
      </el-card>
    </el-col>
    <el-col :span="16">
      <el-card>
        <template #header>
          <div style="display:flex;justify-content:space-between;align-items:center">
            <span>评分标准</span>
            <div>
              <el-input v-model="newStandardContent" placeholder="标准内容" style="width:220px;margin-right:8px"/>
              <el-input-number v-model="newReferenceScore" :min="-1000" :max="1000" placeholder="参考值"/>
              <el-button type="primary" style="margin-left:8px" @click="addStandard">新增</el-button>
            </div>
          </div>
        </template>
        <el-alert v-if="!selectedCategoryId" type="info" show-icon title="请选择左侧分类" />
        <el-table v-else :data="standards">
          <el-table-column prop="id" label="ID" width="80"/>
          <el-table-column prop="content" label="内容"/>
          <el-table-column prop="referenceScore" label="参考值" width="120"/>
          <el-table-column label="操作" width="120">
            <template #default="{ row }">
              <el-popconfirm title="确认删除?" @confirm="removeStandard(row.id)">
                <template #reference>
                  <el-button type="danger" link>删除</el-button>
                </template>
              </el-popconfirm>
            </template>
          </el-table-column>
        </el-table>
      </el-card>
    </el-col>
  </el-row>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import http from '@/api/http'

interface Category { id: number; name: string }
interface Standard { id: number; content: string; referenceScore: number }

const categories = ref<Category[]>([])
const standards = ref<Standard[]>([])
const selectedCategoryId = ref<number>()
const newCategory = ref('')
const newStandardContent = ref('')
const newReferenceScore = ref<number | undefined>(0)

async function loadCategories() {
  const { data } = await http.get<Category[]>('/standards/categories')
  categories.value = data
}
async function loadStandards() {
  if (!selectedCategoryId.value) { standards.value = []; return }
  const { data } = await http.get<Standard[]>(`/standards/by-category/${selectedCategoryId.value}`)
  standards.value = data
}
function onSelectCategory(row: Category) {
  selectedCategoryId.value = row.id
  loadStandards()
}
async function addCategory() {
  if (!newCategory.value) return
  await http.post('/standards/categories', { name: newCategory.value })
  newCategory.value = ''
  await loadCategories()
}
async function removeCategory(id: number) {
  await http.delete(`/standards/categories/${id}`)
  await loadCategories()
  if (selectedCategoryId.value === id) {
    selectedCategoryId.value = undefined
    standards.value = []
  }
}
async function addStandard() {
  if (!selectedCategoryId.value || !newStandardContent.value || newReferenceScore.value === undefined) return
  await http.post('/standards', { content: newStandardContent.value, referenceScore: newReferenceScore.value, category: { id: selectedCategoryId.value } })
  newStandardContent.value = ''
  newReferenceScore.value = 0
  await loadStandards()
}
async function removeStandard(id: number) {
  await http.delete(`/standards/${id}`)
  await loadStandards()
}

onMounted(loadCategories)
</script>

