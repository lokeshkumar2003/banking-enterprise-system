import { useEffect, useState } from 'react'
import { useDispatch } from 'react-redux'
import { useNavigate } from 'react-router-dom'
import { setPageTitle } from '@/store/slices/uiSlice'
import { useCustomers, useCreateCustomer, useDeleteCustomer } from '@/hooks/useCustomers'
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
import Box from '@mui/material/Box'
import Typography from '@mui/material/Typography'
import AddIcon from '@mui/icons-material/Add'
import DeleteIcon from '@mui/icons-material/Delete'
import VisibilityIcon from '@mui/icons-material/Visibility'
import type { CreateCustomerRequest } from '@/types'

function CreateCustomerDialog({ open, onClose }: { open: boolean; onClose: () => void }) {
  const { mutate, isPending, error } = useCreateCustomer()
  const [form, setForm] = useState<CreateCustomerRequest>({
    email: '', firstName: '', lastName: '', phone: '', address: '',
  })

  const handleSubmit = (e: React.FormEvent) => {
    e.preventDefault()
    mutate(form, { onSuccess: onClose })
  }

  const field = (label: string, key: keyof CreateCustomerRequest, required = false) => (
    <TextField
      label={label}
      fullWidth
      required={required}
      value={form[key] ?? ''}
      onChange={(e) => setForm((f) => ({ ...f, [key]: e.target.value }))}
      margin="dense"
      size="small"
    />
  )

  return (
    <Dialog open={open} onClose={onClose} maxWidth="sm" fullWidth>
      <form onSubmit={handleSubmit}>
        <DialogTitle>Add Customer</DialogTitle>
        <DialogContent>
          <ErrorMessage error={error} />
          {field('First Name', 'firstName', true)}
          {field('Last Name', 'lastName', true)}
          {field('Email', 'email', true)}
          {field('Phone', 'phone')}
          {field('Address', 'address')}
        </DialogContent>
        <DialogActions>
          <Button onClick={onClose}>Cancel</Button>
          <Button type="submit" variant="contained" disabled={isPending}>
            {isPending ? 'Saving…' : 'Create'}
          </Button>
        </DialogActions>
      </form>
    </Dialog>
  )
}

export default function CustomersPage() {
  const dispatch = useDispatch()
  const navigate = useNavigate()
  const [page, setPage] = useState(0)
  const [rowsPerPage] = useState(20)
  const [dialogOpen, setDialogOpen] = useState(false)

  const { data, isLoading, error } = useCustomers(page, rowsPerPage)
  const { mutate: deleteCustomer } = useDeleteCustomer()

  useEffect(() => { dispatch(setPageTitle('Customers')) }, [dispatch])

  if (isLoading) return <LoadingSpinner fullPage />

  return (
    <>
      <PageHeader
        title="Customers"
        subtitle={`${data?.totalElements ?? 0} total`}
        action={
          <Button variant="contained" startIcon={<AddIcon />} onClick={() => setDialogOpen(true)}>
            Add Customer
          </Button>
        }
      />

      <ErrorMessage error={error} />

      <Paper elevation={0} sx={{ border: '1px solid', borderColor: 'divider' }}>
        <TableContainer>
          <Table aria-label="customers table">
            <TableHead>
              <TableRow>
                <TableCell>Name</TableCell>
                <TableCell>Email</TableCell>
                <TableCell>Phone</TableCell>
                <TableCell>Created</TableCell>
                <TableCell align="right">Actions</TableCell>
              </TableRow>
            </TableHead>
            <TableBody>
              {data?.content.length === 0 && (
                <TableRow>
                  <TableCell colSpan={5} align="center">
                    <Typography variant="body2" color="text.secondary" className="py-4">
                      No customers yet. Add one to get started.
                    </Typography>
                  </TableCell>
                </TableRow>
              )}
              {data?.content.map((c) => (
                <TableRow key={c.id} hover>
                  <TableCell>{c.fullName}</TableCell>
                  <TableCell>{c.email}</TableCell>
                  <TableCell>{c.phone ?? '—'}</TableCell>
                  <TableCell>{new Date(c.createdAt).toLocaleDateString()}</TableCell>
                  <TableCell align="right">
                    <Box className="flex justify-end gap-1">
                      <IconButton
                        size="small"
                        aria-label={`view ${c.fullName}`}
                        onClick={() => navigate(`/customers/${c.id}`)}
                      >
                        <VisibilityIcon fontSize="small" />
                      </IconButton>
                      <IconButton
                        size="small"
                        color="error"
                        aria-label={`delete ${c.fullName}`}
                        onClick={() => {
                          if (confirm(`Delete ${c.fullName}?`)) deleteCustomer(c.id)
                        }}
                      >
                        <DeleteIcon fontSize="small" />
                      </IconButton>
                    </Box>
                  </TableCell>
                </TableRow>
              ))}
            </TableBody>
          </Table>
        </TableContainer>
        <TablePagination
          component="div"
          count={data?.totalElements ?? 0}
          page={page}
          rowsPerPage={rowsPerPage}
          rowsPerPageOptions={[20]}
          onPageChange={(_, p) => setPage(p)}
        />
      </Paper>

      <CreateCustomerDialog open={dialogOpen} onClose={() => setDialogOpen(false)} />
    </>
  )
}
