<template>
  <div class="standard-management">
    <el-card class="page-card">
      <template #header>
        <div class="card-header">
          <span>考核标准管理</span>
          <el-button type="primary" @click="handleAdd">
            <el-icon><Plus /></el-icon>
            新增标准
          </el-button>
        </div>
      </template>

      <!-- 搜索区域 -->
      <div class="search-area">
        <el-input
          v-model="searchCategory"
          placeholder="请输入标准分类"
          style="width: 300px"
          clearable
        >
          <template #append>
            <el-button @click="handleSearch">
              <el-icon><Search /></el-icon>
              搜索
            </el-button>
          </template>
        </el-input>
        <el-select
          v-model="selectedCategory"
          placeholder="选择分类"
          style="width: 200px; margin-left: 10px"
          clearable
          @change="handleCategoryChange"
        >
          <el-option
            v-for="category in categories"
            :key="category"
            :label="category"
            :value="category"
          />
        </el-select>
      </div>

      <!-- 表格区域 -->
      <el-table :data="standards" style="width: 100%" v-loading="loading">
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="category" label="标准分类" width="150" />
        <el-table-column prop="content" label="标准内容" min-width="200" />
        <el-table-column prop="referenceValue" label="评分参考值" min-width="150" />
        <el-table-column prop="scoreValue" label="评分值" width="100">
          <template #default="{ row }">
            <el-tag :type="row.scoreValue >= 0 ? 'success' : 'danger'">
              {{ row.scoreValue }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="状态" width="100">
          <template #default="{ row }">
            <el-tag :type="row.isActive ? 'success' : 'danger'">
              {{ row.isActive ? '启用' : '禁用' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="200">
          <template #default="{ row }">
            <el-button size="small" @click="handleEdit(row)">编辑</el-button>
            <el-button size="small" type="danger" @click="handleDelete(row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>

      <!-- 分页 -->
      <div class="pagination">
        <el-pagination
          v-model:current-page="currentPage"
          v-model:page-size="pageSize"
          :page-sizes="[10, 20, 50, 100]"
          :total="total"
          layout="total, sizes, prev, pager, next, jumper"
          @size-change="handleSizeChange"
          @current-change="handleCurrentChange"
        />
      </div>
    </el-card>

    <!-- 新增/编辑对话框 -->
    <el-dialog
      v-model="dialogVisible"
      :title="isEdit ? '编辑考核标准' : '新增考核标准'"
      width="600px"
    >
      <el-form
        ref="formRef"
        :model="form"
        :rules="rules"
        label-width="100px"
      >
        <el-form-item label="标准分类" prop="category">
          <el-input v-model="form.category" placeholder="请输入标准分类" />
        </el-form-item>
        <el-form-item label="标准内容" prop="content">
          <el-input
            v-model="form.content"
            type="textarea"
            :rows="3"
            placeholder="请输入标准内容"
          />
        </el-form-item>
        <el-form-item label="评分参考值" prop="referenceValue">
          <el-input
            v-model="form.referenceValue"
            type="textarea"
            :rows="2"
            placeholder="请输入评分参考值"
          />
        </el-form-item>
        <el-form-item label="评分值" prop="scoreValue">
          <el-input-number
            v-model="form.scoreValue"
            :precision="2"
            :step="0.1"
            placeholder="请输入评分值"
            style="width: 100%"
          />
          <div class="form-tip">正数为加分，负数为扣分</div>
        </el-form-item>
        <el-form-item label="状态">
          <el-switch
            v-model="form.isActive"
            active-text="启用"
            inactive-text="禁用"
          />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSubmit">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { Plus, Search } from '@element-plus/icons-vue'
import api from '@/api'
import type { EvaluationStandard } from '@/types'

const standards = ref<EvaluationStandard[]>([])
const categories = ref<string[]>([])
const loading = ref(false)
const searchCategory = ref('')
const selectedCategory = ref<string | null>(null)
const currentPage = ref(1)
const pageSize = ref(10)
const total = ref(0)

const dialogVisible = ref(false)
const isEdit = ref(false)
const formRef = ref()

const form = reactive<EvaluationStandard>({
  category: '',
  content: '',
  referenceValue: '',
  scoreValue: 0,
  isActive: true
})

const rules = {
  category: [
    { required: true, message: '请输入标准分类', trigger: 'blur' },
    { max: 100, message: '标准分类长度不能超过100个字符', trigger: 'blur' }
  ],
  content: [
    { required: true, message: '请输入标准内容', trigger: 'blur' },
    { max: 500, message: '标准内容长度不能超过500个字符', trigger: 'blur' }
  ],
  scoreValue: [
    { required: true, message: '请输入评分值', trigger: 'blur' }
  ]
}

// 获取标准列表
const fetchStandards = async () => {
  loading.value = true
  try {
    let response
    if (selectedCategory.value) {
      response = await api.get(`/standards/search?category=${encodeURIComponent(selectedCategory.value)}`)
    } else {
      response = await api.get('/standards')
    }
    standards.value = response
    total.value = response.length
  } catch (error) {
    ElMessage.error('获取考核标准列表失败')
  } finally {
    loading.value = false
  }
}

// 获取分类列表
const fetchCategories = async () => {
  try {
    const response = await api.get('/standards/categories')
    categories.value = response
  } catch (error) {
    ElMessage.error('获取分类列表失败')
  }
}

// 搜索标准
const handleSearch = async () => {
  if (!searchCategory.value.trim()) {
    fetchStandards()
    return
  }
  
  loading.value = true
  try {
    const response = await api.get(`/standards/search?category=${encodeURIComponent(searchCategory.value)}`)
    standards.value = response
    total.value = response.length
  } catch (error) {
    ElMessage.error('搜索考核标准失败')
  } finally {
    loading.value = false
  }
}

// 分类筛选
const handleCategoryChange = () => {
  fetchStandards()
}

// 新增标准
const handleAdd = () => {
  isEdit.value = false
  Object.assign(form, {
    category: '',
    content: '',
    referenceValue: '',
    scoreValue: 0,
    isActive: true
  })
  dialogVisible.value = true
}

// 编辑标准
const handleEdit = (row: EvaluationStandard) => {
  isEdit.value = true
  Object.assign(form, row)
  dialogVisible.value = true
}

// 删除标准
const handleDelete = async (row: EvaluationStandard) => {
  try {
    await ElMessageBox.confirm('确定要删除这个考核标准吗？', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })
    
    await api.delete(`/standards/${row.id}`)
    ElMessage.success('删除成功')
    fetchStandards()
  } catch (error) {
    if (error !== 'cancel') {
      ElMessage.error('删除失败')
    }
  }
}

// 提交表单
const handleSubmit = async () => {
  if (!formRef.value) return
  
  try {
    await formRef.value.validate()
    
    if (isEdit.value) {
      await api.put(`/standards/${form.id}`, form)
      ElMessage.success('更新成功')
    } else {
      await api.post('/standards', form)
      ElMessage.success('新增成功')
    }
    
    dialogVisible.value = false
    fetchStandards()
    fetchCategories()
  } catch (error) {
    ElMessage.error(isEdit.value ? '更新失败' : '新增失败')
  }
}

// 分页处理
const handleSizeChange = (val: number) => {
  pageSize.value = val
  fetchStandards()
}

const handleCurrentChange = (val: number) => {
  currentPage.value = val
  fetchStandards()
}

onMounted(() => {
  fetchCategories()
  fetchStandards()
})
</script>

<style scoped>
.standard-management {
  max-width: 1200px;
  margin: 0 auto;
}

.page-card {
  margin-bottom: 20px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.search-area {
  margin-bottom: 20px;
  display: flex;
  align-items: center;
}

.pagination {
  margin-top: 20px;
  text-align: right;
}

.form-tip {
  font-size: 12px;
  color: #909399;
  margin-top: 5px;
}
</style>