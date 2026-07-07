import { useEffect, useState } from 'react'
import { useParams, useNavigate } from 'react-router-dom'
import { useDispatch } from 'react-redux'
import { setPageTitle } from '@/store/slices/uiSlice'
import { useBranch, useUpdateBranch } from '@/hooks/useBranches'
import LoadingSpinner from '@/components/common/LoadingSpinner'
import ErrorMessage from '@/components/common/ErrorMessage'
import Paper from '@mui/material/Paper'
import Grid from '@mui/material/Grid'
import Typography from '@mui/material/Typography'
import Button from '@mui/material/Button'
import Chip from '@mui/material/Chip'
import Divider from '@mui/material/Divider'
import TextField from '@mui/material/TextField'
import Box from '@mui/material/Box'
import ArrowBackIcon from '@mui/icons-material/ArrowBack'
import EditIcon from '@mui/icons-material/Edit'
import SaveIcon from '@mui/icons-material/Save'
import type { UpdateBranchRequest } from '@/types'

export default function BranchDetailPage() {
  const { id } = useParams<{ id: string }>()
  const navigate = useNavigate()
  const dispatch = useDispatch()
  const [editing, setEditing] = useState(false)
  const [form, setForm] = useState<UpdateBranchRequest>({})

  const { data: branch, isLoading, error } = useBranch(id!)
  const { mutate: update, isPending } = useUpdateBranch(id!)

  useEffect(() => { dispatch(setPageTitle('Branch Detail')) }, [dispatch])

  useEffect(() => {
    if (branch) {
      setForm({ name: branch.name, city: branch.city, state: branch.state, phone: branch.phone, email: branch.email })
    }
  }, [branch])

  if (isLoading) return <LoadingSpinner />
  if (error || !branch) return <ErrorMessage error={error} />

  const set = (key: keyof UpdateBranchRequest) => (e: React.ChangeEvent<HTMLInputElement>) =>
    setForm(f => ({ ...f, [key]: e.target.value }))

  const row = (label: string, value?: string | null) => (
    <Grid size={{ xs: 12, sm: 6 }}>
      <Typography variant="caption" color="text.secondary">{label}</Typography>
      <Typography variant="body2">{value || '—'}</Typography>
    </Grid>
  )

  return (
    <div>
      <Box sx={{ display: 'flex', alignItems: 'center', gap: 1, mb: 3 }}>
        <Button startIcon={<ArrowBackIcon />} onClick={() => navigate('/branches')}>Branches</Button>
        <Typography variant="h5" sx={{ flex: 1 }}>{branch.name}</Typography>
        <Chip label={branch.active ? 'Active' : 'Inactive'} color={branch.active ? 'success' : 'default'} />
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
        <Typography variant="subtitle1" sx={{ mb: 2, fontWeight: 600 }}>Branch Information</Typography>
        <Divider sx={{ mb: 2 }} />

        {editing ? (
          <Grid container spacing={2}>
            {(['name', 'city', 'state', 'phone', 'email'] as const).map(k => (
              <Grid size={{ xs: 12, sm: 6 }} key={k}>
                <TextField
                  label={k.charAt(0).toUpperCase() + k.slice(1)}
                  fullWidth size="small"
                  value={(form as Record<string, string | undefined>)[k] ?? ''}
                  onChange={set(k as keyof UpdateBranchRequest)}
                />
              </Grid>
            ))}
          </Grid>
        ) : (
          <Grid container spacing={2}>
            {row('Code', branch.code)}
            {row('Name', branch.name)}
            {row('Type', branch.branchType)}
            {row('City', branch.city)}
            {row('State', branch.state)}
            {row('Country', branch.country)}
            {row('Phone', branch.phone)}
            {row('Email', branch.email)}
          </Grid>
        )}
      </Paper>
    </div>
  )
}
