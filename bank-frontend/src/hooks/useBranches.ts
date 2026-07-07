import { useQuery, useMutation, useQueryClient } from '@tanstack/react-query'
import { branchService } from '@/services/branchService'
import type { CreateBranchRequest, UpdateBranchRequest } from '@/types'

const KEYS = {
  all: ['branches'] as const,
  list: (q?: string, active?: boolean, p = 0, s = 20) => ['branches', 'list', q, active, p, s] as const,
  detail: (id: string) => ['branches', id] as const,
}

export function useBranches(query?: string, isActive?: boolean, page = 0, size = 20) {
  return useQuery({
    queryKey: KEYS.list(query, isActive, page, size),
    queryFn: () => branchService.getAll(query, isActive, page, size),
  })
}

export function useBranch(id: string) {
  return useQuery({
    queryKey: KEYS.detail(id),
    queryFn: () => branchService.getById(id),
    enabled: !!id,
  })
}

export function useCreateBranch() {
  const qc = useQueryClient()
  return useMutation({
    mutationFn: (data: CreateBranchRequest) => branchService.create(data),
    onSuccess: () => qc.invalidateQueries({ queryKey: KEYS.all }),
  })
}

export function useUpdateBranch(id: string) {
  const qc = useQueryClient()
  return useMutation({
    mutationFn: (data: UpdateBranchRequest) => branchService.update(id, data),
    onSuccess: () => {
      qc.invalidateQueries({ queryKey: KEYS.all })
      qc.invalidateQueries({ queryKey: KEYS.detail(id) })
    },
  })
}

export function useDeleteBranch() {
  const qc = useQueryClient()
  return useMutation({
    mutationFn: (id: string) => branchService.delete(id),
    onSuccess: () => qc.invalidateQueries({ queryKey: KEYS.all }),
  })
}
