<template>
  <div class="evaluation-management">
    <el-card class="page-card">
      <template #header>
        <div class="card-header">
          <span>考核评分管理</span>
          <el-button type="primary" @click="handleAdd">
            <el-icon><Plus /></el-icon>
            新增评分
          </el-button>
        </div>
      </template>

      <!-- 筛选区域 -->
      <div class="filter-area">
        <el-row :gutter="20">
          <el-col :span="6">
            <el-select
              v-model="selectedDepartmentId"
              placeholder="选择部门"
              clearable
              @change="handleDepartmentChange"
            >
              <el-option
                v-for="dept in departments"
                :key="dept.id"
                :label="dept.name"
                :value="dept.id"
              />
            </el-select>
          </el-col>
          <el-col :span="6">
            <el-select
              v-model="selectedEmployeeId"
              placeholder="选择员工"
              clearable
              :disabled="!selectedDepartmentId"
            >
              <el-option
                v-for="emp in employees"
                :key="emp.id"
                :label="emp.name"
                :value="emp.id"
              />
            </el-select>
          </el-col>
          <el-col :span="6">
            <el-date-picker
              v-model="selectedMonth"
              type="month"
              placeholder="选择考核月份"
              format="YYYY年MM月"
              value-format="YYYY-MM-DD"
            />
          </el-col>
          <el-col :span="6">
            <el-button type="primary" @click="handleSearch">
              <el-icon><Search /></el-icon>
              查询
            </el-button>
            <el-button @click="handleReset">重置</el-button>
          </el-col>
        </el-row>
      </div>

      <!-- 表格区域 -->
      <el-table :data="evaluationRecords" style="width: 100%" v-loading="loading">
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="employee.name" label="员工姓名" />
        <el-table-column prop="employee.employeeNumber" label="工号" />
        <el-table-column prop="employee.department.name" label="部门" />
        <el-table-column prop="standard.category" label="标准分类" />
        <el-table-column prop="standard.content" label="标准内容" min-width="200" />
        <el-table-column prop="score" label="评分值" width="100">
          <template #default="{ row }">
            <el-tag :type="row.score >= 0 ? 'success' : 'danger'">
              {{ row.score }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="remark" label="备注" />
        <el-table-column prop="evaluationMonth" label="考核月份" width="120" />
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
      :title="isEdit ? '编辑评分记录' : '新增评分记录'"
      width="700px"
    >
      <el-form
        ref="formRef"
        :model="form"
        :rules="rules"
        label-width="100px"
      >
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="员工" prop="employeeId">
              <el-select v-model="form.employeeId" placeholder="请选择员工" style="width: 100%">
                <el-option
                  v-for="emp in employees"
                  :key="emp.id"
                  :label="emp.name"
                  :value="emp.id"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="考核标准" prop="standardId">
              <el-select v-model="form.standardId" placeholder="请选择考核标准" style="width: 100%">
                <el-option
                  v-for="standard in standards"
                  :key="standard.id"
                  :label="`${standard.category} - ${standard.content}`"
                  :value="standard.id"
                />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="评分值" prop="score">
              <el-input-number
                v-model="form.score"
                :precision="2"
                :step="0.1"
                placeholder="请输入评分值"
                style="width: 100%"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="考核月份" prop="evaluationMonth">
              <el-date-picker
                v-model="form.evaluationMonth"
                type="month"
                placeholder="选择考核月份"
                format="YYYY年MM月"
                value-format="YYYY-MM-DD"
                style="width: 100%"
              />
            </el-form-item>
          </el-col>
        </el-row>
        <el-form-item label="备注" prop="remark">
          <el-input
            v-model="form.remark"
            type="textarea"
            :rows="3"
            placeholder="请输入备注"
          />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSubmit">确定</el-button>
      </template>
    </el-dialog>

    <!-- 导出对话框 -->
    <el-dialog
      v-model="exportDialogVisible"
      title="导出员工考核报表"
      width="500px"
    >
      <el-form :model="exportForm" label-width="100px">
        <el-form-item label="员工">
          <el-select v-model="exportForm.employeeId" placeholder="请选择员工" style="width: 100%">
            <el-option
              v-for="emp in employees"
              :key="emp.id"
              :label="emp.name"
              :value="emp.id"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="考核月份">
          <el-date-picker
            v-model="exportForm.evaluationMonth"
            type="month"
            placeholder="选择考核月份"
            format="YYYY年MM月"
            value-format="YYYY-MM-DD"
            style="width: 100%"
          />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="exportDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleExport">导出</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted, watch } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { Plus, Search } from '@element-plus/icons-vue'
import api from '@/api'
import type { EvaluationRecord, Employee, Department, EvaluationStandard } from '@/types'

const evaluationRecords = ref<EvaluationRecord[]>([])
const departments = ref<Department[]>([])
const employees = ref<Employee[]>([])
const standards = ref<EvaluationStandard[]>([])
const loading = ref(false)
const selectedDepartmentId = ref<number | null>(null)
const selectedEmployeeId = ref<number | null>(null)
const selectedMonth = ref<string | null>(null)
const currentPage = ref(1)
const pageSize = ref(10)
const total = ref(0)

const dialogVisible = ref(false)
const exportDialogVisible = ref(false)
const isEdit = ref(false)
const formRef = ref()

const form = reactive<EvaluationRecord>({
  employeeId: undefined,
  standardId: undefined,
  score: 0,
  remark: '',
  evaluationMonth: ''
})

const exportForm = reactive({
  employeeId: undefined as number | undefined,
  evaluationMonth: '' as string
})

const rules = {
  employeeId: [
    { required: true, message: '请选择员工', trigger: 'change' }
  ],
  standardId: [
    { required: true, message: '请选择考核标准', trigger: 'change' }
  ],
  score: [
    { required: true, message: '请输入评分值', trigger: 'blur' }
  ],
  evaluationMonth: [
    { required: true, message: '请选择考核月份', trigger: 'change' }
  ]
}

// 获取评分记录列表
const fetchRecords = async () => {
  loading.value = true
  try {
    let response
    if (selectedEmployeeId.value && selectedMonth.value) {
      response = await api.get(`/records/employee/${selectedEmployeeId.value}/month?evaluationMonth=${selectedMonth.value}`)
    } else if (selectedDepartmentId.value && selectedMonth.value) {
      response = await api.get(`/records/department/${selectedDepartmentId.value}/month?evaluationMonth=${selectedMonth.value}`)
    } else {
      response = await api.get('/records')
    }
    evaluationRecords.value = response
    total.value = response.length
  } catch (error) {
    ElMessage.error('获取评分记录失败')
  } finally {
    loading.value = false
  }
}

// 获取部门列表
const fetchDepartments = async () => {
  try {
    const response = await api.get('/departments')
    departments.value = response
  } catch (error) {
    ElMessage.error('获取部门列表失败')
  }
}

// 获取员工列表
const fetchEmployees = async () => {
  try {
    let response
    if (selectedDepartmentId.value) {
      response = await api.get(`/employees/department/${selectedDepartmentId.value}/active`)
    } else {
      response = await api.get('/employees')
    }
    employees.value = response
  } catch (error) {
    ElMessage.error('获取员工列表失败')
  }
}

// 获取标准列表
const fetchStandards = async () => {
  try {
    const response = await api.get('/standards/active')
    standards.value = response
  } catch (error) {
    ElMessage.error('获取考核标准列表失败')
  }
}

// 部门变化时重新获取员工
watch(selectedDepartmentId, () => {
  selectedEmployeeId.value = null
  fetchEmployees()
})

// 搜索
const handleSearch = () => {
  fetchRecords()
}

// 重置
const handleReset = () => {
  selectedDepartmentId.value = null
  selectedEmployeeId.value = null
  selectedMonth.value = null
  fetchRecords()
}

// 部门筛选
const handleDepartmentChange = () => {
  selectedEmployeeId.value = null
  fetchEmployees()
}

// 新增评分
const handleAdd = () => {
  isEdit.value = false
  Object.assign(form, {
    employeeId: undefined,
    standardId: undefined,
    score: 0,
    remark: '',
    evaluationMonth: ''
  })
  dialogVisible.value = true
}

// 编辑评分
const handleEdit = (row: EvaluationRecord) => {
  isEdit.value = true
  Object.assign(form, {
    ...row,
    employeeId: row.employee?.id,
    standardId: row.standard?.id
  })
  dialogVisible.value = true
}

// 删除评分
const handleDelete = async (row: EvaluationRecord) => {
  try {
    await ElMessageBox.confirm('确定要删除这个评分记录吗？', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })
    
    await api.delete(`/records/${row.id}`)
    ElMessage.success('删除成功')
    fetchRecords()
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
      await api.put(`/records/${form.id}`, form)
      ElMessage.success('更新成功')
    } else {
      await api.post('/records', form)
      ElMessage.success('新增成功')
    }
    
    dialogVisible.value = false
    fetchRecords()
  } catch (error) {
    ElMessage.error(isEdit.value ? '更新失败' : '新增失败')
  }
}

// 导出报表
const handleExport = async () => {
  if (!exportForm.employeeId || !exportForm.evaluationMonth) {
    ElMessage.warning('请选择员工和考核月份')
    return
  }
  
  try {
    const response = await api.get(`/export/employee/${exportForm.employeeId}/evaluation?evaluationMonth=${exportForm.evaluationMonth}`, {
      responseType: 'blob'
    })
    
    const blob = new Blob([response], { type: 'application/vnd.openxmlformats-officedocument.spreadsheetml.sheet' })
    const url = window.URL.createObjectURL(blob)
    const link = document.createElement('a')
    link.href = url
    link.download = `员工考核报表_${exportForm.employeeId}_${exportForm.evaluationMonth}.xlsx`
    link.click()
    window.URL.revokeObjectURL(url)
    
    ElMessage.success('导出成功')
    exportDialogVisible.value = false
  } catch (error) {
    ElMessage.error('导出失败')
  }
}

// 分页处理
const handleSizeChange = (val: number) => {
  pageSize.value = val
  fetchRecords()
}

const handleCurrentChange = (val: number) => {
  currentPage.value = val
  fetchRecords()
}

onMounted(() => {
  fetchDepartments()
  fetchEmployees()
  fetchStandards()
  fetchRecords()
})
</script>

<style scoped>
.evaluation-management {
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

.filter-area {
  margin-bottom: 20px;
}

.pagination {
  margin-top: 20px;
  text-align: right;
}
</style>