import { useEffect, useState } from 'react'
import { useParams, useNavigate } from 'react-router-dom'
import { useDispatch } from 'react-redux'
import { setPageTitle } from '@/store/slices/uiSlice'
import { useAccount, useUpdateAccountStatus } from '@/hooks/useAccounts'
import { useTransactions, useCreateTransaction } from '@/hooks/useTransactions'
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
import TablePagination from '@mui/material/TablePagination'
import Dialog from '@mui/material/Dialog'
import DialogTitle from '@mui/material/DialogTitle'
import DialogContent from '@mui/material/DialogContent'
import DialogActions from '@mui/material/DialogActions'
import TextField from '@mui/material/TextField'
import MenuItem from '@mui/material/MenuItem'
import Select from '@mui/material/Select'
import FormControl from '@mui/material/FormControl'
import InputLabel from '@mui/material/InputLabel'
import ArrowBackIcon from '@mui/icons-material/ArrowBack'
import AddIcon from '@mui/icons-material/Add'
import type { CreateTransactionRequest } from '@/types'

function TransactionDialog({
  accountId, open, onClose,
}: { accountId: string; open: boolean; onClose: () => void }) {
  const { mutate, isPending, error } = useCreateTransaction()
  const [form, setForm] = useState<Omit<CreateTransactionRequest, 'accountId'>>({
    type: 'DEPOSIT', amount: 0, description: '', targetAccountId: undefined,
  })

  const handleSubmit = (e: React.FormEvent) => {
    e.preventDefault()
    mutate({ ...form, accountId }, { onSuccess: onClose })
  }

  return (
    <Dialog open={open} onClose={onClose} maxWidth="xs" fullWidth>
      <form onSubmit={handleSubmit}>
        <DialogTitle>New Transaction</DialogTitle>
        <DialogContent>
          <ErrorMessage error={error} />
          <FormControl fullWidth margin="dense" size="small">
            <InputLabel>Type</InputLabel>
            <Select
              value={form.type}
              label="Type"
              onChange={(e) => setForm((f) => ({ ...f, type: e.target.value as typeof f.type }))}
            >
              <MenuItem value="DEPOSIT">Deposit</MenuItem>
              <MenuItem value="WITHDRAWAL">Withdrawal</MenuItem>
              <MenuItem value="TRANSFER_OUT">Transfer Out</MenuItem>
            </Select>
          </FormControl>

          <TextField
            label="Amount"
            type="number"
            slotProps={{ htmlInput: { min: 0.01, step: 0.01 } }}
            fullWidth required
            value={form.amount || ''}
            onChange={(e) => setForm((f) => ({ ...f, amount: parseFloat(e.target.value) }))}
            margin="dense" size="small"
          />

          {form.type === 'TRANSFER_OUT' && (
            <TextField
              label="Target Account ID"
              fullWidth required
              value={form.targetAccountId ?? ''}
              onChange={(e) => setForm((f) => ({ ...f, targetAccountId: e.target.value }))}
              margin="dense" size="small"
              helperText="Enter the destination account UUID"
            />
          )}

          <TextField
            label="Description"
            fullWidth
            value={form.description ?? ''}
            onChange={(e) => setForm((f) => ({ ...f, description: e.target.value }))}
            margin="dense" size="small"
          />
        </DialogContent>
        <DialogActions>
          <Button onClick={onClose}>Cancel</Button>
          <Button type="submit" variant="contained" disabled={isPending}>
            {isPending ? 'Processing…' : 'Submit'}
          </Button>
        </DialogActions>
      </form>
    </Dialog>
  )
}

export default function AccountDetailPage() {
  const { id } = useParams<{ id: string }>()
  const navigate = useNavigate()
  const dispatch = useDispatch()
  const [page, setPage] = useState(0)
  const [txDialogOpen, setTxDialogOpen] = useState(false)

  const { data: account, isLoading, error } = useAccount(id!)
  const { data: transactions } = useTransactions(id!, page)
  const { mutate: updateStatus } = useUpdateAccountStatus(id!)

  useEffect(() => {
    dispatch(setPageTitle(account?.accountNumber ?? 'Account Detail'))
  }, [dispatch, account])

  if (isLoading) return <LoadingSpinner fullPage />
  if (error) return <ErrorMessage error={error} title="Failed to load account" />
  if (!account) return null

  return (
    <>
      <Box className="flex items-center gap-2 mb-6">
        <Button startIcon={<ArrowBackIcon />} onClick={() => navigate('/accounts')}>
          Back
        </Button>
      </Box>

      <Grid container spacing={3}>
        <Grid size={{ xs: 12, md: 4 }}>
          <Card elevation={0} sx={{ border: '1px solid', borderColor: 'divider' }}>
            <CardContent>
              <Typography variant="body2" color="text.secondary" gutterBottom>Account</Typography>
              <Typography variant="h5" gutterBottom sx={{ fontWeight: 700, fontFamily: 'monospace' }}>
                {account.accountNumber}
              </Typography>

              <Box className="my-2">
                <StatusChip value={account.status} size="medium" />
                <StatusChip value={account.accountType} size="medium" />
              </Box>

              <Typography variant="h4" color="primary" className="my-3" sx={{ fontWeight: 700 }}>
                {account.currency} {account.balance.toLocaleString('en-US', { minimumFractionDigits: 2 })}
              </Typography>

              <Typography variant="body2" color="text.secondary">
                Owner: <strong>{account.customerName}</strong>
              </Typography>
              <Typography variant="body2" color="text.secondary">
                Opened: {new Date(account.createdAt).toLocaleDateString()}
              </Typography>

              {account.status !== 'CLOSED' && (
                <Box className="mt-4 flex gap-2">
                  {account.status === 'ACTIVE' ? (
                    <Button
                      size="small"
                      variant="outlined"
                      color="warning"
                      onClick={() => updateStatus({ status: 'INACTIVE' })}
                    >
                      Deactivate
                    </Button>
                  ) : (
                    <Button
                      size="small"
                      variant="outlined"
                      color="success"
                      onClick={() => updateStatus({ status: 'ACTIVE' })}
                    >
                      Activate
                    </Button>
                  )}
                  <Button
                    size="small"
                    variant="outlined"
                    color="error"
                    onClick={() => {
                      if (confirm('Close this account? This cannot be undone.')) {
                        updateStatus({ status: 'CLOSED' })
                      }
                    }}
                  >
                    Close
                  </Button>
                </Box>
              )}
            </CardContent>
          </Card>
        </Grid>

        <Grid size={{ xs: 12, md: 8 }}>
          <Box className="flex items-center justify-between mb-3">
            <Typography variant="h6" sx={{ fontWeight: 600 }}>Transaction History</Typography>
            {account.status === 'ACTIVE' && (
              <Button size="small" variant="outlined" startIcon={<AddIcon />} onClick={() => setTxDialogOpen(true)}>
                New Transaction
              </Button>
            )}
          </Box>

          <Paper elevation={0} sx={{ border: '1px solid', borderColor: 'divider' }}>
            <TableContainer>
              <Table aria-label="transactions">
                <TableHead>
                  <TableRow>
                    <TableCell>Type</TableCell>
                    <TableCell>Description</TableCell>
                    <TableCell>Reference</TableCell>
                    <TableCell align="right">Amount</TableCell>
                    <TableCell>Date</TableCell>
                  </TableRow>
                </TableHead>
                <TableBody>
                  {transactions?.content.map((t) => {
                    const isCredit = t.transactionType === 'DEPOSIT' || t.transactionType === 'TRANSFER_IN'
                    return (
                      <TableRow key={t.id} hover>
                        <TableCell><StatusChip value={t.transactionType} /></TableCell>
                        <TableCell>{t.description ?? '—'}</TableCell>
                        <TableCell sx={{ fontFamily: 'monospace', fontSize: 12 }}>
                          {t.referenceNumber}
                        </TableCell>
                        <TableCell
                          align="right"
                          sx={{ fontWeight: 600, color: isCredit ? 'success.main' : 'error.main' }}
                        >
                          {isCredit ? '+' : '-'}{t.currency} {t.amount.toLocaleString('en-US', { minimumFractionDigits: 2 })}
                        </TableCell>
                        <TableCell>{new Date(t.createdAt).toLocaleDateString()}</TableCell>
                      </TableRow>
                    )
                  })}
                  {!transactions?.content.length && (
                    <TableRow>
                      <TableCell colSpan={5} align="center">
                        <Typography variant="body2" color="text.secondary" className="py-4">
                          No transactions yet.
                        </Typography>
                      </TableCell>
                    </TableRow>
                  )}
                </TableBody>
              </Table>
            </TableContainer>
            <TablePagination
              component="div"
              count={transactions?.totalElements ?? 0}
              page={page}
              rowsPerPage={20}
              rowsPerPageOptions={[20]}
              onPageChange={(_, p) => setPage(p)}
            />
          </Paper>
        </Grid>
      </Grid>

      <TransactionDialog
        accountId={id!}
        open={txDialogOpen}
        onClose={() => setTxDialogOpen(false)}
      />
    </>
  )
}
