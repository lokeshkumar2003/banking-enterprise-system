import api from './api'
import type { Transaction, CreateTransactionRequest, PageResponse } from '@/types'

const BASE = '/transactions'

export const transactionService = {
  getByAccount: (accountId: string, page = 0, size = 20) =>
    api.get<PageResponse<Transaction>>(BASE, { params: { accountId, page, size } }).then((r) => r.data),

  getById: (id: string) =>
    api.get<Transaction>(`${BASE}/${id}`).then((r) => r.data),

  create: (data: CreateTransactionRequest) =>
    api.post<Transaction>(BASE, data).then((r) => r.data),
}
