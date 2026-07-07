import { useEffect, useState } from 'react'
import { useParams, useNavigate } from 'react-router-dom'
import { useDispatch } from 'react-redux'
import { setPageTitle } from '@/store/slices/uiSlice'
import { useCustomer } from '@/hooks/useCustomers'
import { useAccounts, useCreateAccount } from '@/hooks/useAccounts'
import LoadingSpinner from '@/components/common/LoadingSpinner'
import ErrorMessage from '@/components/common/ErrorMessage'
import StatusChip from '@/components/common/StatusChip'
import Box from '@mui/material/Box'
import Button from '@mui/material/Button'
import Card from '@mui/material/Card'
import CardContent from '@mui/material/CardContent'
import Typography from '@mui/material/Typography'
import Grid from '@mui/material/Grid'
import Table from '@mui/material/Table'
import TableBody from '@mui/material/TableBody'
import TableCell from '@mui/material/TableCell'
import TableContainer from '@mui/material/TableContainer'
import TableHead from '@mui/material/TableHead'
import TableRow from '@mui/material/TableRow'
import Paper from '@mui/material/Paper'
import Dialog from '@mui/material/Dialog'
import DialogTitle from '@mui/material/DialogTitle'
import DialogContent from '@mui/material/DialogContent'
import DialogActions from '@mui/material/DialogActions'
import MenuItem from '@mui/material/MenuItem'
import Select from '@mui/material/Select'
import FormControl from '@mui/material/FormControl'
import InputLabel from '@mui/material/InputLabel'
import ArrowBackIcon from '@mui/icons-material/ArrowBack'
import AddIcon from '@mui/icons-material/Add'
import type { AccountType } from '@/types'

function OpenAccountDialog({
  customerId, open, onClose,
}: { customerId: string; open: boolean; onClose: () => void }) {
  const { mutate, isPending, error } = useCreateAccount()
  const [accountType, setAccountType] = useState<AccountType>('CHECKING')

  const handleSubmit = (e: React.FormEvent) => {
    e.preventDefault()
    mutate({ customerId, accountType, currency: 'USD' }, { onSuccess: onClose })
  }

  return (
    <Dialog open={open} onClose={onClose} maxWidth="xs" fullWidth>
      <form onSubmit={handleSubmit}>
        <DialogTitle>Open Account</DialogTitle>
        <DialogContent>
          <ErrorMessage error={error} />
          <FormControl fullWidth margin="dense" size="small">
            <InputLabel>Account Type</InputLabel>
            <Select
              value={accountType}
              label="Account Type"
              onChange={(e) => setAccountType(e.target.value as AccountType)}
            >
              <MenuItem value="CHECKING">Checking</MenuItem>
              <MenuItem value="SAVINGS">Savings</MenuItem>
            </Select>
          </FormControl>
        </DialogContent>
        <DialogActions>
          <Button onClick={onClose}>Cancel</Button>
          <Button type="submit" variant="contained" disabled={isPending}>
            {isPending ? 'Opening…' : 'Open Account'}
          </Button>
        </DialogActions>
      </form>
    </Dialog>
  )
}

function InfoRow({ label, value }: { label: string; value?: string | null }) {
  return (
    <Box className="flex justify-between py-2 border-b border-gray-100 last:border-0">
      <Typography variant="body2" color="text.secondary">{label}</Typography>
      <Typography variant="body2" sx={{ fontWeight: 500 }}>{value ?? '—'}</Typography>
    </Box>
  )
}

export default function CustomerDetailPage() {
  const { id } = useParams<{ id: string }>()
  const navigate = useNavigate()
  const dispatch = useDispatch()
  const [dialogOpen, setDialogOpen] = useState(false)

  const { data: customer, isLoading, error } = useCustomer(id!)
  const { data: accounts } = useAccounts(id)

  useEffect(() => {
    dispatch(setPageTitle(customer?.fullName ?? 'Customer Detail'))
  }, [dispatch, customer])

  if (isLoading) return <LoadingSpinner fullPage />
  if (error) return <ErrorMessage error={error} title="Failed to load customer" />
  if (!customer) return null

  return (
    <>
      <Box className="flex items-center gap-2 mb-6">
        <Button startIcon={<ArrowBackIcon />} onClick={() => navigate('/customers')}>
          Back
        </Button>
      </Box>

      <Grid container spacing={3}>
        <Grid size={{ xs: 12, md: 4 }}>
          <Card elevation={0} sx={{ border: '1px solid', borderColor: 'divider' }}>
            <CardContent>
              <Typography variant="h6" gutterBottom sx={{ fontWeight: 700 }}>
                {customer.fullName}
              </Typography>
              <InfoRow label="Email" value={customer.email} />
              <InfoRow label="Phone" value={customer.phone} />
              <InfoRow label="Date of Birth" value={customer.dateOfBirth} />
              <InfoRow label="Address" value={customer.address} />
              <InfoRow label="Member Since" value={new Date(customer.createdAt).toLocaleDateString()} />
            </CardContent>
          </Card>
        </Grid>

        <Grid size={{ xs: 12, md: 8 }}>
          <Box className="flex items-center justify-between mb-3">
            <Typography variant="h6" sx={{ fontWeight: 600 }}>Accounts</Typography>
            <Button size="small" variant="outlined" startIcon={<AddIcon />} onClick={() => setDialogOpen(true)}>
              Open Account
            </Button>
          </Box>

          <Paper elevation={0} sx={{ border: '1px solid', borderColor: 'divider' }}>
            <TableContainer>
              <Table aria-label="customer accounts">
                <TableHead>
                  <TableRow>
                    <TableCell>Account Number</TableCell>
                    <TableCell>Type</TableCell>
                    <TableCell>Status</TableCell>
                    <TableCell align="right">Balance</TableCell>
                  </TableRow>
                </TableHead>
                <TableBody>
                  {accounts?.content.map((a) => (
                    <TableRow
                      key={a.id}
                      hover
                      sx={{ cursor: 'pointer' }}
                      onClick={() => navigate(`/accounts/${a.id}`)}
                    >
                      <TableCell sx={{ fontFamily: 'monospace' }}>{a.accountNumber}</TableCell>
                      <TableCell><StatusChip value={a.accountType} /></TableCell>
                      <TableCell><StatusChip value={a.status} /></TableCell>
                      <TableCell align="right" sx={{ fontWeight: 600 }}>
                        {a.currency} {a.balance.toLocaleString('en-US', { minimumFractionDigits: 2 })}
                      </TableCell>
                    </TableRow>
                  ))}
                  {!accounts?.content.length && (
                    <TableRow>
                      <TableCell colSpan={4} align="center">
                        <Typography variant="body2" color="text.secondary" className="py-4">
                          No accounts yet.
                        </Typography>
                      </TableCell>
                    </TableRow>
                  )}
                </TableBody>
              </Table>
            </TableContainer>
          </Paper>
        </Grid>
      </Grid>

      <OpenAccountDialog
        customerId={id!}
        open={dialogOpen}
        onClose={() => setDialogOpen(false)}
      />
    </>
  )
}
