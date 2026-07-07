import { useQuery, useMutation, useQueryClient } from '@tanstack/react-query'
import { customerService } from '@/services/customerService'
import type { CreateCustomerRequest, UpdateCustomerRequest } from '@/types'

const KEYS = {
  all: ['customers'] as const,
  list: (page: number, size: number) => ['customers', 'list', page, size] as const,
  detail: (id: string) => ['customers', id] as const,
}

export function useCustomers(page = 0, size = 20) {
  return useQuery({
    queryKey: KEYS.list(page, size),
    queryFn: () => customerService.getAll(page, size),
  })
}

export function useCustomer(id: string) {
  return useQuery({
    queryKey: KEYS.detail(id),
    queryFn: () => customerService.getById(id),
    enabled: !!id,
  })
}

export function useCreateCustomer() {
  const qc = useQueryClient()
  return useMutation({
    mutationFn: (data: CreateCustomerRequest) => customerService.create(data),
    onSuccess: () => qc.invalidateQueries({ queryKey: KEYS.all }),
  })
}

export function useUpdateCustomer(id: string) {
  const qc = useQueryClient()
  return useMutation({
    mutationFn: (data: UpdateCustomerRequest) => customerService.update(id, data),
    onSuccess: () => {
      qc.invalidateQueries({ queryKey: KEYS.all })
      qc.invalidateQueries({ queryKey: KEYS.detail(id) })
    },
  })
}

export function useDeleteCustomer() {
  const qc = useQueryClient()
  return useMutation({
    mutationFn: (id: string) => customerService.delete(id),
    onSuccess: () => qc.invalidateQueries({ queryKey: KEYS.all }),
  })
}
