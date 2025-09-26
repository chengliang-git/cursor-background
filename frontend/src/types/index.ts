export interface Department {
  id?: number
  name: string
  description?: string
}

export interface Employee {
  id?: number
  name: string
  employeeNumber: string
  email?: string
  phone?: string
  department?: Department
  departmentId?: number
  isActive?: boolean
}

export interface EvaluationStandard {
  id?: number
  category: string
  content: string
  referenceValue?: string
  scoreValue: number
  isActive?: boolean
}

export interface EvaluationRecord {
  id?: number
  employee?: Employee
  employeeId?: number
  standard?: EvaluationStandard
  standardId?: number
  score: number
  remark?: string
  evaluationMonth: string
  createdAt?: string
  updatedAt?: string
}

export interface ApiResponse<T> {
  data: T
  message?: string
  code?: number
}