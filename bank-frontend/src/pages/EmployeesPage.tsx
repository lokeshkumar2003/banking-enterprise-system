import { useEffect, useState } from 'react'
import { useDispatch } from 'react-redux'
import { useNavigate } from 'react-router-dom'
import { setPageTitle } from '@/store/slices/uiSlice'
import { useEmployees, useCreateEmployee, useDeleteEmployee } from '@/hooks/useEmployees'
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
import Chip from '@mui/material/Chip'
import InputAdornment from '@mui/material/InputAdornment'
import AddIcon from '@mui/icons-material/Add'
import DeleteIcon from '@mui/icons-material/Delete'
import VisibilityIcon from '@mui/icons-material/Visibility'
import SearchIcon from '@mui/icons-material/Search'
import type { CreateEmployeeRequest, EmployeeStatus } from '@/types'

const STATUS_COLOR: Record<EmployeeStatus, 'success' | 'warning' | 'error'> = {
  ACTIVE: 'success', INACTIVE: 'warning', TERMINATED: 'error',
}

function CreateEmployeeDialog({ open, onClose }: { open: boolean; onClose: () => void }) {
  const { mutate, isPending, error } = useCreateEmployee()
  const [form, setForm] = useState<CreateEmployeeRequest>({ firstName: '', lastName: '', email: '' })

  const set = (k: keyof CreateEmployeeRequest) => (e: React.ChangeEvent<HTMLInputElement>) =>
    setForm(f => ({ ...f, [k]: e.target.value }))

  return (
    <Dialog open={open} onClose={onClose} maxWidth="sm" fullWidth>
      <form onSubmit={e => { e.preventDefault(); mutate(form, { onSuccess: onClose }) }}>
        <DialogTitle>Add Employee</DialogTitle>
        <DialogContent>
          <ErrorMessage error={error} />
          <TextField label="First Name" fullWidth required value={form.firstName} onChange={set('firstName')} margin="dense" size="small" />
          <TextField label="Last Name" fullWidth required value={form.lastName} onChange={set('lastName')} margin="dense" size="small" />
          <TextField label="Email" fullWidth required type="email" value={form.email} onChange={set('email')} margin="dense" size="small" />
          <TextField label="Phone" fullWidth value={form.phone ?? ''} onChange={set('phone')} margin="dense" size="small" />
          <TextField label="Position" fullWidth value={form.position ?? ''} onChange={set('position')} margin="dense" size="small" />
          <TextField label="Department" fullWidth value={form.department ?? ''} onChange={set('department')} margin="dense" size="small" />
          <TextField label="Hire Date" fullWidth type="date" value={form.hireDate ?? ''} onChange={set('hireDate')} margin="dense" size="small" slotProps={{ inputLabel: { shrink: true } }} />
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

export default function EmployeesPage() {
  const dispatch = useDispatch()
  const navigate = useNavigate()
  const [page, setPage] = useState(0)
  const [rowsPerPage, setRowsPerPage] = useState(20)
  const [query, setQuery] = useState('')
  const [dialogOpen, setDialogOpen] = useState(false)

  useEffect(() => { dispatch(setPageTitle('Employees')) }, [dispatch])

  const { data, isLoading, error } = useEmployees(query || undefined, undefined, undefined, undefined, page, rowsPerPage)
  const { mutate: deleteEmployee } = useDeleteEmployee()

  if (isLoading) return <LoadingSpinner />
  if (error) return <ErrorMessage error={error} />

  return (
    <div>
      <PageHeader
        title="Employees"
        subtitle={`${data?.totalElements ?? 0} employees`}
        action={<Button variant="contained" startIcon={<AddIcon />} onClick={() => setDialogOpen(true)}>Add Employee</Button>}
      />

      <TextField
        placeholder="Search by name, email or code…"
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
                <TableCell>Email</TableCell>
                <TableCell>Position</TableCell>
                <TableCell>Department</TableCell>
                <TableCell>Branch</TableCell>
                <TableCell>Status</TableCell>
                <TableCell align="right">Actions</TableCell>
              </TableRow>
            </TableHead>
            <TableBody>
              {data?.content.map(e => (
                <TableRow key={e.id} hover>
                  <TableCell sx={{ fontFamily: 'monospace' }}>{e.employeeCode}</TableCell>
                  <TableCell>{e.fullName}</TableCell>
                  <TableCell>{e.email}</TableCell>
                  <TableCell>{e.position ?? '—'}</TableCell>
                  <TableCell>{e.department ?? '—'}</TableCell>
                  <TableCell>{e.branchName ?? '—'}</TableCell>
                  <TableCell>
                    <Chip label={e.empStatus} color={STATUS_COLOR[e.empStatus]} size="small" />
                  </TableCell>
                  <TableCell align="right">
                    <IconButton size="small" onClick={() => navigate(`/employees/${e.id}`)} aria-label="view">
                      <VisibilityIcon fontSize="small" />
                    </IconButton>
                    <IconButton size="small" color="error" onClick={() => deleteEmployee(e.id)} aria-label="terminate">
                      <DeleteIcon fontSize="small" />
                    </IconButton>
                  </TableCell>
                </TableRow>
              ))}
              {!data?.content.length && (
                <TableRow>
                  <TableCell colSpan={8} align="center" sx={{ py: 4, color: 'text.secondary' }}>
                    No employees found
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

      <CreateEmployeeDialog open={dialogOpen} onClose={() => setDialogOpen(false)} />
    </div>
  )
}
