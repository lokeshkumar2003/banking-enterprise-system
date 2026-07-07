import { useQuery, useMutation, useQueryClient } from '@tanstack/react-query'
import { employeeService } from '@/services/employeeService'
import type { CreateEmployeeRequest, UpdateEmployeeRequest, EmployeeStatus } from '@/types'

const KEYS = {
  all: ['employees'] as const,
  list: (q?: string, b?: string, s?: EmployeeStatus, d?: string, p = 0, sz = 20) =>
    ['employees', 'list', q, b, s, d, p, sz] as const,
  detail: (id: string) => ['employees', id] as const,
}

export function useEmployees(
  query?: string, branchId?: string, status?: EmployeeStatus, department?: string, page = 0, size = 20
) {
  return useQuery({
    queryKey: KEYS.list(query, branchId, status, department, page, size),
    queryFn: () => employeeService.getAll(query, branchId, status, department, page, size),
  })
}

export function useEmployee(id: string) {
  return useQuery({
    queryKey: KEYS.detail(id),
    queryFn: () => employeeService.getById(id),
    enabled: !!id,
  })
}

export function useCreateEmployee() {
  const qc = useQueryClient()
  return useMutation({
    mutationFn: (data: CreateEmployeeRequest) => employeeService.create(data),
    onSuccess: () => qc.invalidateQueries({ queryKey: KEYS.all }),
  })
}

export function useUpdateEmployee(id: string) {
  const qc = useQueryClient()
  return useMutation({
    mutationFn: (data: UpdateEmployeeRequest) => employeeService.update(id, data),
    onSuccess: () => {
      qc.invalidateQueries({ queryKey: KEYS.all })
      qc.invalidateQueries({ queryKey: KEYS.detail(id) })
    },
  })
}

export function useDeleteEmployee() {
  const qc = useQueryClient()
  return useMutation({
    mutationFn: (id: string) => employeeService.delete(id),
    onSuccess: () => qc.invalidateQueries({ queryKey: KEYS.all }),
  })
}
