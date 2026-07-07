import api from './api'
import type { Customer, CreateCustomerRequest, UpdateCustomerRequest, PageResponse } from '@/types'

const BASE = '/customers'

export const customerService = {
  getAll: (page = 0, size = 20) =>
    api.get<PageResponse<Customer>>(BASE, { params: { page, size } }).then((r) => r.data),

  getById: (id: string) =>
    api.get<Customer>(`${BASE}/${id}`).then((r) => r.data),

  create: (data: CreateCustomerRequest) =>
    api.post<Customer>(BASE, data).then((r) => r.data),

  update: (id: string, data: UpdateCustomerRequest) =>
    api.put<Customer>(`${BASE}/${id}`, data).then((r) => r.data),

  delete: (id: string) =>
    api.delete(`${BASE}/${id}`),
}
