import api from './api'
import type { Employee, CreateEmployeeRequest, UpdateEmployeeRequest, PageResponse, EmployeeStatus } from '@/types'

const BASE = '/employees'

export const employeeService = {
  getAll: (query?: string, branchId?: string, status?: EmployeeStatus, department?: string, page = 0, size = 20) =>
    api.get<PageResponse<Employee>>(BASE, { params: { query, branchId, status, department, page, size } }).then(r => r.data),

  getById: (id: string) =>
    api.get<Employee>(`${BASE}/${id}`).then(r => r.data),

  create: (data: CreateEmployeeRequest) =>
    api.post<Employee>(BASE, data).then(r => r.data),

  update: (id: string, data: UpdateEmployeeRequest) =>
    api.put<Employee>(`${BASE}/${id}`, data).then(r => r.data),

  delete: (id: string) =>
    api.delete(`${BASE}/${id}`),
}
