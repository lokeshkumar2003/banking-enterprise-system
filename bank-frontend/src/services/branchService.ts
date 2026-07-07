import api from './api'
import type { Branch, CreateBranchRequest, UpdateBranchRequest, PageResponse } from '@/types'

const BASE = '/branches'

export const branchService = {
  getAll: (query?: string, isActive?: boolean, page = 0, size = 20) =>
    api.get<PageResponse<Branch>>(BASE, { params: { query, isActive, page, size } }).then(r => r.data),

  getById: (id: string) =>
    api.get<Branch>(`${BASE}/${id}`).then(r => r.data),

  create: (data: CreateBranchRequest) =>
    api.post<Branch>(BASE, data).then(r => r.data),

  update: (id: string, data: UpdateBranchRequest) =>
    api.put<Branch>(`${BASE}/${id}`, data).then(r => r.data),

  delete: (id: string) =>
    api.delete(`${BASE}/${id}`),
}
