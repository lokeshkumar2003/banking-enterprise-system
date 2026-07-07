import { useState } from 'react'
import { useDispatch } from 'react-redux'
import { useNavigate } from 'react-router-dom'
import { useEffect } from 'react'
import { setPageTitle } from '@/store/slices/uiSlice'
import { useBranches, useCreateBranch, useDeleteBranch } from '@/hooks/useBranches'
import PageHeader from '@/components/common/PageHeader'
import LoadingSpinner from '@/components/common/LoadingSpinner'
import ErrorMessage from '@/components/common/ErrorMessage'
import Button from '@mui/material/Button'
import Table from '@mui/material/Table'
import TableBody from '@mui/material/TableBody'
import TableCell from '@mui/material/TableCell'
import TableContainer from '@mui/material/TableContainer'
import TableHead from '@mui/material/TableHead'
import TableRow from '@mui/material/TableRow'
import TablePagination from '@mui/material/TablePagination'
import Paper from '@mui/material/Paper'
import IconButton from '@mui/material/IconButton'
import Dialog from '@mui/material/Dialog'
import DialogTitle from '@mui/material/DialogTitle'
import DialogContent from '@mui/material/DialogContent'
import DialogActions from '@mui/material/DialogActions'
import TextField from '@mui/material/TextField'
import MenuItem from '@mui/material/MenuItem'
import Chip from '@mui/material/Chip'
import InputAdornment from '@mui/material/InputAdornment'
import AddIcon from '@mui/icons-material/Add'
import DeleteIcon from '@mui/icons-material/Delete'
import VisibilityIcon from '@mui/icons-material/Visibility'
import SearchIcon from '@mui/icons-material/Search'
import type { BranchType, CreateBranchRequest } from '@/types'

function CreateBranchDialog({ open, onClose }: { open: boolean; onClose: () => void }) {
  const { mutate, isPending, error } = useCreateBranch()
  const [form, setForm] = useState<CreateBranchRequest>({
    code: '', name: '', branchType: 'BRANCH', city: '', country: 'US',
  })

  const set = (key: keyof CreateBranchRequest) => (e: React.ChangeEvent<HTMLInputElement>) =>
    setForm(f => ({ ...f, [key]: e.target.value }))

  return (
    <Dialog open={open} onClose={onClose} maxWidth="sm" fullWidth>
      <form onSubmit={e => { e.preventDefault(); mutate(form, { onSuccess: onClose }) }}>
        <DialogTitle>Add Branch</DialogTitle>
        <DialogContent>
          <ErrorMessage error={error} />
          <TextField label="Code" fullWidth required value={form.code} onChange={set('code')} margin="dense" size="small" />
          <TextField label="Name" fullWidth required value={form.name} onChange={set('name')} margin="dense" size="small" />
          <TextField
            label="Type" fullWidth select value={form.branchType ?? 'BRANCH'}
            onChange={e => setForm(f => ({ ...f, branchType: e.target.value as BranchType }))}
            margin="dense" size="small"
          >
            {(['BRANCH', 'HQ', 'DIGITAL'] as BranchType[]).map(t => (
              <MenuItem key={t} value={t}>{t}</MenuItem>
            ))}
          </TextField>
          <TextField label="City" fullWidth value={form.city ?? ''} onChange={set('city')} margin="dense" size="small" />
          <TextField label="Phone" fullWidth value={form.phone ?? ''} onChange={set('phone')} margin="dense" size="small" />
          <TextField label="Email" fullWidth value={form.email ?? ''} onChange={set('email')} margin="dense" size="small" />
        </DialogContent>
        <DialogActions>
          <Button onClick={onClose}>Cancel</Button>
          <Button type="submit" variant="contained" disabled={isPending}>
            {isPending ? 'Creating…' : 'Create'}
          </Button>
        </DialogActions>
      </form>
    </Dialog>
  )
}

export default function BranchesPage() {
  const dispatch = useDispatch()
  const navigate = useNavigate()
  const [page, setPage] = useState(0)
  const [rowsPerPage, setRowsPerPage] = useState(20)
  const [query, setQuery] = useState('')
  const [dialogOpen, setDialogOpen] = useState(false)

  useEffect(() => { dispatch(setPageTitle('Branches')) }, [dispatch])

  const { data, isLoading, error } = useBranches(query || undefined, undefined, page, rowsPerPage)
  const { mutate: deleteBranch } = useDeleteBranch()

  if (isLoading) return <LoadingSpinner />
  if (error) return <ErrorMessage error={error} />

  return (
    <div>
      <PageHeader
        title="Branches"
        subtitle={`${data?.totalElements ?? 0} branches`}
        action={<Button variant="contained" startIcon={<AddIcon />} onClick={() => setDialogOpen(true)}>Add Branch</Button>}
      />

      <TextField
        placeholder="Search by name, code or city…"
        value={query}
        onChange={e => { setQuery(e.target.value); setPage(0) }}
        size="small"
        sx={{ mb: 2, width: 320 }}
        slotProps={{ input: { startAdornment: <InputAdornment position="start"><SearchIcon fontSize="small" /></InputAdornment> } }}
      />

      <Paper>
        <TableContainer>
          <Table size="small">
            <TableHead>
              <TableRow>
                <TableCell>Code</TableCell>
                <TableCell>Name</TableCell>
                <TableCell>Type</TableCell>
                <TableCell>City</TableCell>
                <TableCell>Phone</TableCell>
                <TableCell>Status</TableCell>
                <TableCell align="right">Actions</TableCell>
              </TableRow>
            </TableHead>
            <TableBody>
              {data?.content.map(b => (
                <TableRow key={b.id} hover>
                  <TableCell sx={{ fontFamily: 'monospace' }}>{b.code}</TableCell>
                  <TableCell>{b.name}</TableCell>
                  <TableCell>{b.branchType}</TableCell>
                  <TableCell>{b.city ?? '—'}</TableCell>
                  <TableCell>{b.phone ?? '—'}</TableCell>
                  <TableCell>
                    <Chip label={b.active ? 'Active' : 'Inactive'} color={b.active ? 'success' : 'default'} size="small" />
                  </TableCell>
                  <TableCell align="right">
                    <IconButton size="small" onClick={() => navigate(`/branches/${b.id}`)} aria-label="view">
                      <VisibilityIcon fontSize="small" />
                    </IconButton>
                    <IconButton size="small" color="error" onClick={() => deleteBranch(b.id)} aria-label="delete">
                      <DeleteIcon fontSize="small" />
                    </IconButton>
                  </TableCell>
                </TableRow>
              ))}
              {!data?.content.length && (
                <TableRow>
                  <TableCell colSpan={7} align="center" sx={{ py: 4, color: 'text.secondary' }}>
                    No branches found
                  </TableCell>
                </TableRow>
              )}
            </TableBody>
          </Table>
        </TableContainer>
        <TablePagination
          component="div"
          count={data?.totalElements ?? 0}
          page={page}
          onPageChange={(_, p) => setPage(p)}
          rowsPerPage={rowsPerPage}
          onRowsPerPageChange={e => { setRowsPerPage(+e.target.value); setPage(0) }}
          rowsPerPageOptions={[10, 20, 50]}
        />
      </Paper>

      <CreateBranchDialog open={dialogOpen} onClose={() => setDialogOpen(false)} />
    </div>
  )
}
