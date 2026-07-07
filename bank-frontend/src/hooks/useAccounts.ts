import { useQuery, useMutation, useQueryClient } from '@tanstack/react-query'
import { accountService } from '@/services/accountService'
import type { CreateAccountRequest, UpdateAccountStatusRequest } from '@/types'

const KEYS = {
  all: ['accounts'] as const,
  list: (customerId?: string, page?: number) => ['accounts', 'list', customerId, page] as const,
  detail: (id: string) => ['accounts', id] as const,
}

export function useAccounts(customerId?: string, page = 0, size = 20) {
  return useQuery({
    queryKey: KEYS.list(customerId, page),
    queryFn: () => accountService.getAll(customerId, page, size),
  })
}

export function useAccount(id: string) {
  return useQuery({
    queryKey: KEYS.detail(id),
    queryFn: () => accountService.getById(id),
    enabled: !!id,
  })
}

export function useCreateAccount() {
  const qc = useQueryClient()
  return useMutation({
    mutationFn: (data: CreateAccountRequest) => accountService.create(data),
    onSuccess: () => qc.invalidateQueries({ queryKey: KEYS.all }),
  })
}

export function useUpdateAccountStatus(id: string) {
  const qc = useQueryClient()
  return useMutation({
    mutationFn: (data: UpdateAccountStatusRequest) => accountService.updateStatus(id, data),
    onSuccess: () => {
      qc.invalidateQueries({ queryKey: KEYS.all })
      qc.invalidateQueries({ queryKey: KEYS.detail(id) })
    },
  })
}
