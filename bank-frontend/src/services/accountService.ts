import api from './api'
import type { Account, CreateAccountRequest, UpdateAccountStatusRequest, PageResponse } from '@/types'

const BASE = '/accounts'

export const accountService = {
  getAll: (customerId?: string, page = 0, size = 20) =>
    api.get<PageResponse<Account>>(BASE, { params: { customerId, page, size } }).then((r) => r.data),

  getById: (id: string) =>
    api.get<Account>(`${BASE}/${id}`).then((r) => r.data),

  create: (data: CreateAccountRequest) =>
    api.post<Account>(BASE, data).then((r) => r.data),

  updateStatus: (id: string, data: UpdateAccountStatusRequest) =>
    api.patch<Account>(`${BASE}/${id}/status`, data).then((r) => r.data),
}
