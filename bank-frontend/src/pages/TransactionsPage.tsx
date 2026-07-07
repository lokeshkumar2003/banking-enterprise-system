import { useEffect, useState } from 'react'
import { useDispatch } from 'react-redux'
import { setPageTitle } from '@/store/slices/uiSlice'
import { useTransactions } from '@/hooks/useTransactions'
import { useAccounts } from '@/hooks/useAccounts'
import PageHeader from '@/components/common/PageHeader'
import LoadingSpinner from '@/components/common/LoadingSpinner'
import ErrorMessage from '@/components/common/ErrorMessage'
import StatusChip from '@/components/common/StatusChip'
import Box from '@mui/material/Box'
import Paper from '@mui/material/Paper'
import Table from '@mui/material/Table'
import TableBody from '@mui/material/TableBody'
import TableCell from '@mui/material/TableCell'
import TableContainer from '@mui/material/TableContainer'
import TableHead from '@mui/material/TableHead'
import TableRow from '@mui/material/TableRow'
import TablePagination from '@mui/material/TablePagination'
import Typography from '@mui/material/Typography'
import MenuItem from '@mui/material/MenuItem'
import Select from '@mui/material/Select'
import FormControl from '@mui/material/FormControl'
import InputLabel from '@mui/material/InputLabel'

export default function TransactionsPage() {
  const dispatch = useDispatch()
  const [selectedAccountId, setSelectedAccountId] = useState('')
  const [page, setPage] = useState(0)

  const { data: accounts } = useAccounts(undefined, 0, 100)
  const { data: transactions, isLoading, error } = useTransactions(selectedAccountId, page)

  useEffect(() => { dispatch(setPageTitle('Transactions')) }, [dispatch])

  return (
    <>
      <PageHeader
        title="Transactions"
        subtitle="Select an account to view its transaction history"
      />

      <Box className="mb-4">
        <FormControl size="small" sx={{ minWidth: 320 }}>
          <InputLabel>Filter by Account</InputLabel>
          <Select
            value={selectedAccountId}
            label="Filter by Account"
            onChange={(e) => { setSelectedAccountId(e.target.value); setPage(0) }}
          >
            <MenuItem value=""><em>Select an account…</em></MenuItem>
            {accounts?.content.map((a) => (
              <MenuItem key={a.id} value={a.id}>
                {a.accountNumber} — {a.customerName}
              </MenuItem>
            ))}
          </Select>
        </FormControl>
      </Box>

      <ErrorMessage error={error} />

      {!selectedAccountId && (
        <Box className="text-center py-16">
          <Typography variant="body1" color="text.secondary">
            Select an account above to see its transactions.
          </Typography>
        </Box>
      )}

      {selectedAccountId && isLoading && <LoadingSpinner />}

      {selectedAccountId && !isLoading && (
        <Paper elevation={0} sx={{ border: '1px solid', borderColor: 'divider' }}>
          <TableContainer>
            <Table aria-label="transactions table">
              <TableHead>
                <TableRow>
                  <TableCell>Type</TableCell>
                  <TableCell>Description</TableCell>
                  <TableCell>Reference</TableCell>
                  <TableCell align="right">Amount</TableCell>
                  <TableCell>Status</TableCell>
                  <TableCell>Date</TableCell>
                </TableRow>
              </TableHead>
              <TableBody>
                {transactions?.content.length === 0 && (
                  <TableRow>
                    <TableCell colSpan={6} align="center">
                      <Typography variant="body2" color="text.secondary" className="py-4">
                        No transactions found.
                      </Typography>
                    </TableCell>
                  </TableRow>
                )}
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
                        {isCredit ? '+' : '-'} {t.currency} {t.amount.toLocaleString('en-US', { minimumFractionDigits: 2 })}
                      </TableCell>
                      <TableCell><StatusChip value={t.status} /></TableCell>
                      <TableCell>{new Date(t.createdAt).toLocaleDateString()}</TableCell>
                    </TableRow>
                  )
                })}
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
      )}
    </>
  )
}
