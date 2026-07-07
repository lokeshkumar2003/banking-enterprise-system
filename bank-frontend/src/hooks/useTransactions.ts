import { useQuery, useMutation, useQueryClient } from '@tanstack/react-query'
import { transactionService } from '@/services/transactionService'
import type { CreateTransactionRequest } from '@/types'

const KEYS = {
  all: ['transactions'] as const,
  byAccount: (accountId: string, page: number) => ['transactions', accountId, page] as const,
  detail: (id: string) => ['transactions', id] as const,
}

export function useTransactions(accountId: string, page = 0, size = 20) {
  return useQuery({
    queryKey: KEYS.byAccount(accountId, page),
    queryFn: () => transactionService.getByAccount(accountId, page, size),
    enabled: !!accountId,
  })
}

export function useCreateTransaction() {
  const qc = useQueryClient()
  return useMutation({
    mutationFn: (data: CreateTransactionRequest) => transactionService.create(data),
    onSuccess: (_, variables) => {
      qc.invalidateQueries({ queryKey: KEYS.all })
      // Refresh the account balance after a transaction
      qc.invalidateQueries({ queryKey: ['accounts', variables.accountId] })
      qc.invalidateQueries({ queryKey: ['accounts'] })
    },
  })
}
