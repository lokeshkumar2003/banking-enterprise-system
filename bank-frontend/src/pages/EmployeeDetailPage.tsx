import { useEffect, useState } from 'react'
import { useParams, useNavigate } from 'react-router-dom'
import { useDispatch } from 'react-redux'
import { setPageTitle } from '@/store/slices/uiSlice'
import { useEmployee, useUpdateEmployee } from '@/hooks/useEmployees'
import LoadingSpinner from '@/components/common/LoadingSpinner'
import ErrorMessage from '@/components/common/ErrorMessage'
import Paper from '@mui/material/Paper'
import Grid from '@mui/material/Grid'
import Typography from '@mui/material/Typography'
import Button from '@mui/material/Button'
import Chip from '@mui/material/Chip'
import Divider from '@mui/material/Divider'
import TextField from '@mui/material/TextField'
import MenuItem from '@mui/material/MenuItem'
import Box from '@mui/material/Box'
import ArrowBackIcon from '@mui/icons-material/ArrowBack'
import EditIcon from '@mui/icons-material/Edit'
import SaveIcon from '@mui/icons-material/Save'
import type { EmployeeStatus, UpdateEmployeeRequest } from '@/types'

const STATUS_COLOR: Record<EmployeeStatus, 'success' | 'warning' | 'error'> = {
  ACTIVE: 'success', INACTIVE: 'warning', TERMINATED: 'error',
}

export default function EmployeeDetailPage() {
  const { id } = useParams<{ id: string }>()
  const navigate = useNavigate()
  const dispatch = useDispatch()
  const [editing, setEditing] = useState(false)
  const [form, setForm] = useState<UpdateEmployeeRequest>({})

  const { data: employee, isLoading, error } = useEmployee(id!)
  const { mutate: update, isPending } = useUpdateEmployee(id!)

  useEffect(() => { dispatch(setPageTitle('Employee Detail')) }, [dispatch])

  useEffect(() => {
    if (employee) {
      setForm({
        firstName: employee.firstName, lastName: employee.lastName,
        phone: employee.phone, position: employee.position,
        department: employee.department, empStatus: employee.empStatus,
      })
    }
  }, [employee])

  if (isLoading) return <LoadingSpinner />
  if (error || !employee) return <ErrorMessage error={error} />

  const set = (k: keyof UpdateEmployeeRequest) => (e: React.ChangeEvent<HTMLInputElement>) =>
    setForm(f => ({ ...f, [k]: e.target.value }))

  const row = (label: string, value?: string | null) => (
    <Grid size={{ xs: 12, sm: 6 }}>
      <Typography variant="caption" color="text.secondary">{label}</Typography>
      <Typography variant="body2">{value || '—'}</Typography>
    </Grid>
  )

  return (
    <div>
      <Box sx={{ display: 'flex', alignItems: 'center', gap: 1, mb: 3 }}>
        <Button startIcon={<ArrowBackIcon />} onClick={() => navigate('/employees')}>Employees</Button>
        <Typography variant="h5" sx={{ flex: 1 }}>{employee.fullName}</Typography>
        <Chip label={employee.empStatus} color={STATUS_COLOR[employee.empStatus]} />
        <Button
          variant={editing ? 'contained' : 'outlined'}
          startIcon={editing ? <SaveIcon /> : <EditIcon />}
          onClick={editing ? () => update(form, { onSuccess: () => setEditing(false) }) : () => setEditing(true)}
          disabled={isPending}
        >
          {editing ? (isPending ? 'Saving…' : 'Save') : 'Edit'}
        </Button>
        {editing && <Button onClick={() => setEditing(false)}>Cancel</Button>}
      </Box>

      <Paper sx={{ p: 3 }}>
        <Typography variant="subtitle1" sx={{ mb: 2, fontWeight: 600 }}>Employee Information</Typography>
        <Divider sx={{ mb: 2 }} />

        {editing ? (
          <Grid container spacing={2}>
            {(['firstName', 'lastName', 'phone', 'position', 'department'] as const).map(k => (
              <Grid size={{ xs: 12, sm: 6 }} key={k}>
                <TextField
                  label={k.replace(/([A-Z])/g, ' $1').replace(/^./, s => s.toUpperCase())}
                  fullWidth size="small"
                  value={(form as Record<string, string | undefined>)[k] ?? ''}
                  onChange={set(k)}
                />
              </Grid>
            ))}
            <Grid size={{ xs: 12, sm: 6 }}>
              <TextField
                label="Status" fullWidth select size="small"
                value={form.empStatus ?? 'ACTIVE'}
                onChange={e => setForm(f => ({ ...f, empStatus: e.target.value as EmployeeStatus }))}
              >
                {(['ACTIVE', 'INACTIVE', 'TERMINATED'] as EmployeeStatus[]).map(s => (
                  <MenuItem key={s} value={s}>{s}</MenuItem>
                ))}
              </TextField>
            </Grid>
          </Grid>
        ) : (
          <Grid container spacing={2}>
            {row('Employee Code', employee.employeeCode)}
            {row('Full Name', employee.fullName)}
            {row('Email', employee.email)}
            {row('Phone', employee.phone)}
            {row('Position', employee.position)}
            {row('Department', employee.department)}
            {row('Branch', employee.branchName)}
            {row('Hire Date', employee.hireDate)}
          </Grid>
        )}
      </Paper>
    </div>
  )
}
