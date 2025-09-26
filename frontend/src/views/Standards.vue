<template>
  <div style="display:grid;grid-template-columns:1fr 1fr;gap:16px;align-items:start">
    <el-card>
      <template #header>
        <div style="display:flex;justify-content:space-between;align-items:center">
          <span>标准分类</span>
          <el-button type="primary" @click="openCatCreate">新增分类</el-button>
        </div>
      </template>
      <el-table :data="categories">
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="name" label="名称" />
        <el-table-column prop="description" label="描述" />
        <el-table-column label="操作" width="200">
          <template #default="{ row }">
            <el-button size="small" @click="openCatEdit(row)">编辑</el-button>
            <el-button size="small" type="danger" @click="delCat(row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <el-card>
      <template #header>
        <div style="display:flex;justify-content:space-between;align-items:center">
          <span>标准内容</span>
          <el-button type="primary" @click="openItemCreate">新增内容</el-button>
        </div>
      </template>
      <el-table :data="items">
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="category.name" label="分类" />
        <el-table-column prop="content" label="内容" />
        <el-table-column prop="referenceValue" label="参考值" />
        <el-table-column label="操作" width="200">
          <template #default="{ row }">
            <el-button size="small" @click="openItemEdit(row)">编辑</el-button>
            <el-button size="small" type="danger" @click="delItem(row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <el-dialog v-model="catVisible" :title="catForm.id ? '编辑分类' : '新增分类'">
      <el-form :model="catForm" label-width="80px">
        <el-form-item label="名称"><el-input v-model="catForm.name" /></el-form-item>
        <el-form-item label="描述"><el-input v-model="catForm.description" /></el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="catVisible=false">取消</el-button>
        <el-button type="primary" @click="saveCat">保存</el-button>
      </template>
    </el-dialog>

    <el-dialog v-model="itemVisible" :title="itemForm.id ? '编辑内容' : '新增内容'">
      <el-form :model="itemForm" label-width="80px">
        <el-form-item label="分类">
          <el-select v-model="itemForm.categoryId" style="width:100%">
            <el-option v-for="c in categories" :key="c.id" :label="c.name" :value="c.id" />
          </el-select>
        </el-form-item>
        <el-form-item label="内容"><el-input v-model="itemForm.content" /></el-form-item>
        <el-form-item label="参考值"><el-input v-model.number="itemForm.referenceValue" type="number" /></el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="itemVisible=false">取消</el-button>
        <el-button type="primary" @click="saveItem">保存</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { listCategories, createCategory, updateCategory, deleteCategory, listItems, createItem, updateItem, deleteItem } from '@/api'

const categories = ref<any[]>([])
const items = ref<any[]>([])

const catVisible = ref(false)
const catForm = ref<{ id?: number; name: string; description?: string }>({ name: '' })

const itemVisible = ref(false)
const itemForm = ref<{ id?: number; categoryId?: number; content: string; referenceValue?: number }>({ content: '' })

async function fetchAll() {
  categories.value = await listCategories()
  items.value = await listItems()
}

function openCatCreate() { catForm.value = { name: '', description: '' }; catVisible.value = true }
function openCatEdit(row: any) { catForm.value = { id: row.id, name: row.name, description: row.description }; catVisible.value = true }
async function saveCat() {
  if (!catForm.value.name) return
  if (catForm.value.id) await updateCategory(catForm.value.id, { name: catForm.value.name, description: catForm.value.description })
  else await createCategory({ name: catForm.value.name, description: catForm.value.description })
  catVisible.value = false
  await fetchAll()
}
async function delCat(row: any) { await deleteCategory(row.id); await fetchAll() }

function openItemCreate() { itemForm.value = { categoryId: categories.value[0]?.id, content: '', referenceValue: 0 }; itemVisible.value = true }
function openItemEdit(row: any) { itemForm.value = { id: row.id, categoryId: row.category.id, content: row.content, referenceValue: row.referenceValue }; itemVisible.value = true }
async function saveItem() {
  if (!itemForm.value.content || !itemForm.value.categoryId) return
  const payload = { categoryId: itemForm.value.categoryId!, content: itemForm.value.content, referenceValue: itemForm.value.referenceValue }
  if (itemForm.value.id) await updateItem(itemForm.value.id, payload)
  else await createItem(payload)
  itemVisible.value = false
  await fetchAll()
}
async function delItem(row: any) { await deleteItem(row.id); await fetchAll() }

onMounted(fetchAll)
</script>

