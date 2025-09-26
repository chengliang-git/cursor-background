import http from './http'

// Departments
export const listDepartments = () => http.get('/departments').then(r => r.data)
export const createDepartment = (data: { name: string; description?: string }) => http.post('/departments', data).then(r => r.data)
export const updateDepartment = (id: number, data: { name: string; description?: string }) => http.put(`/departments/${id}`, data).then(r => r.data)
export const deleteDepartment = (id: number) => http.delete(`/departments/${id}`).then(r => r.data)

// Employees
export const listEmployees = () => http.get('/employees').then(r => r.data)
export const createEmployee = (data: { name: string; jobTitle?: string; departmentId: number }) => http.post('/employees', data).then(r => r.data)
export const updateEmployee = (id: number, data: { name: string; jobTitle?: string; departmentId: number }) => http.put(`/employees/${id}`, data).then(r => r.data)
export const deleteEmployee = (id: number) => http.delete(`/employees/${id}`).then(r => r.data)

// Standards
export const listCategories = () => http.get('/standards/categories').then(r => r.data)
export const createCategory = (data: { name: string; description?: string }) => http.post('/standards/categories', data).then(r => r.data)
export const updateCategory = (id: number, data: { name: string; description?: string }) => http.put(`/standards/categories/${id}`, data).then(r => r.data)
export const deleteCategory = (id: number) => http.delete(`/standards/categories/${id}`).then(r => r.data)

export const listItems = () => http.get('/standards/items').then(r => r.data)
export const createItem = (data: { content: string; referenceValue?: number; categoryId: number }) => http.post('/standards/items', data).then(r => r.data)
export const updateItem = (id: number, data: { content: string; referenceValue?: number; categoryId: number }) => http.put(`/standards/items/${id}`, data).then(r => r.data)
export const deleteItem = (id: number) => http.delete(`/standards/items/${id}`).then(r => r.data)

// Evaluations
export const ensurePeriod = (data: { year: number; month: number }) => http.post('/evaluations/periods/ensure', data).then(r => r.data)
export const listPeriods = () => http.get('/evaluations/periods').then(r => r.data)
export const upsertRecord = (data: { employeeId: number; periodId: number; items: { standardItemId: number; score: number; remark?: string }[] }) => http.post('/evaluations/records', data).then(r => r.data)
export const listRecordsByPeriod = (periodId: number) => http.get(`/evaluations/periods/${periodId}/records`).then(r => r.data)
export const exportEmployeeCsv = (periodId: number, employeeId: number) => http.get(`/evaluations/periods/${periodId}/employees/${employeeId}/export`, { responseType: 'blob' }).then(r => r.data)

