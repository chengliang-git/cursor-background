<template>
  <div class="employee-management">
    <el-card class="page-card">
      <template #header>
        <div class="card-header">
          <span>员工管理</span>
          <el-button type="primary" @click="handleAdd">
            <el-icon><Plus /></el-icon>
            新增员工
          </el-button>
        </div>
      </template>

      <!-- 搜索区域 -->
      <div class="search-area">
        <el-input
          v-model="searchName"
          placeholder="请输入员工姓名"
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
          v-model="selectedDepartmentId"
          placeholder="选择部门"
          style="width: 200px; margin-left: 10px"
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
      </div>

      <!-- 表格区域 -->
      <el-table :data="employees" style="width: 100%" v-loading="loading">
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="name" label="姓名" />
        <el-table-column prop="employeeNumber" label="工号" />
        <el-table-column prop="email" label="邮箱" />
        <el-table-column prop="phone" label="手机号" />
        <el-table-column prop="department.name" label="部门" />
        <el-table-column label="状态" width="100">
          <template #default="{ row }">
            <el-tag :type="row.isActive ? 'success' : 'danger'">
              {{ row.isActive ? '在职' : '离职' }}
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
      :title="isEdit ? '编辑员工' : '新增员工'"
      width="600px"
    >
      <el-form
        ref="formRef"
        :model="form"
        :rules="rules"
        label-width="100px"
      >
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="姓名" prop="name">
              <el-input v-model="form.name" placeholder="请输入员工姓名" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="工号" prop="employeeNumber">
              <el-input v-model="form.employeeNumber" placeholder="请输入工号" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="邮箱" prop="email">
              <el-input v-model="form.email" placeholder="请输入邮箱" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="手机号" prop="phone">
              <el-input v-model="form.phone" placeholder="请输入手机号" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-form-item label="部门" prop="departmentId">
          <el-select v-model="form.departmentId" placeholder="请选择部门" style="width: 100%">
            <el-option
              v-for="dept in departments"
              :key="dept.id"
              :label="dept.name"
              :value="dept.id"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="状态">
          <el-switch
            v-model="form.isActive"
            active-text="在职"
            inactive-text="离职"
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
import type { Employee, Department } from '@/types'

const employees = ref<Employee[]>([])
const departments = ref<Department[]>([])
const loading = ref(false)
const searchName = ref('')
const selectedDepartmentId = ref<number | null>(null)
const currentPage = ref(1)
const pageSize = ref(10)
const total = ref(0)

const dialogVisible = ref(false)
const isEdit = ref(false)
const formRef = ref()

const form = reactive<Employee>({
  name: '',
  employeeNumber: '',
  email: '',
  phone: '',
  departmentId: undefined,
  isActive: true
})

const rules = {
  name: [
    { required: true, message: '请输入员工姓名', trigger: 'blur' },
    { max: 50, message: '员工姓名长度不能超过50个字符', trigger: 'blur' }
  ],
  employeeNumber: [
    { required: true, message: '请输入工号', trigger: 'blur' },
    { max: 20, message: '工号长度不能超过20个字符', trigger: 'blur' }
  ],
  email: [
    { type: 'email', message: '请输入正确的邮箱格式', trigger: 'blur' }
  ],
  departmentId: [
    { required: true, message: '请选择部门', trigger: 'change' }
  ]
}

// 获取员工列表
const fetchEmployees = async () => {
  loading.value = true
  try {
    let response
    if (selectedDepartmentId.value) {
      response = await api.get(`/employees/department/${selectedDepartmentId.value}`)
    } else {
      response = await api.get('/employees')
    }
    employees.value = response
    total.value = response.length
  } catch (error) {
    ElMessage.error('获取员工列表失败')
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

// 搜索员工
const handleSearch = async () => {
  if (!searchName.value.trim()) {
    fetchEmployees()
    return
  }
  
  loading.value = true
  try {
    const response = await api.get(`/employees/search?name=${encodeURIComponent(searchName.value)}`)
    employees.value = response
    total.value = response.length
  } catch (error) {
    ElMessage.error('搜索员工失败')
  } finally {
    loading.value = false
  }
}

// 部门筛选
const handleDepartmentChange = () => {
  fetchEmployees()
}

// 新增员工
const handleAdd = () => {
  isEdit.value = false
  Object.assign(form, {
    name: '',
    employeeNumber: '',
    email: '',
    phone: '',
    departmentId: undefined,
    isActive: true
  })
  dialogVisible.value = true
}

// 编辑员工
const handleEdit = (row: Employee) => {
  isEdit.value = true
  Object.assign(form, {
    ...row,
    departmentId: row.department?.id
  })
  dialogVisible.value = true
}

// 删除员工
const handleDelete = async (row: Employee) => {
  try {
    await ElMessageBox.confirm('确定要删除这个员工吗？', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })
    
    await api.delete(`/employees/${row.id}`)
    ElMessage.success('删除成功')
    fetchEmployees()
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
      await api.put(`/employees/${form.id}`, form)
      ElMessage.success('更新成功')
    } else {
      await api.post('/employees', form)
      ElMessage.success('新增成功')
    }
    
    dialogVisible.value = false
    fetchEmployees()
  } catch (error) {
    ElMessage.error(isEdit.value ? '更新失败' : '新增失败')
  }
}

// 分页处理
const handleSizeChange = (val: number) => {
  pageSize.value = val
  fetchEmployees()
}

const handleCurrentChange = (val: number) => {
  currentPage.value = val
  fetchEmployees()
}

onMounted(() => {
  fetchDepartments()
  fetchEmployees()
})
</script>

<style scoped>
.employee-management {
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
</style>