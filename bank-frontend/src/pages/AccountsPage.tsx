import { useEffect, useState } from 'react'
import { useDispatch } from 'react-redux'
import { useNavigate } from 'react-router-dom'
import { setPageTitle } from '@/store/slices/uiSlice'
import { useAccounts } from '@/hooks/useAccounts'
import PageHeader from '@/components/common/PageHeader'
import LoadingSpinner from '@/components/common/LoadingSpinner'
import ErrorMessage from '@/components/common/ErrorMessage'
import StatusChip from '@/components/common/StatusChip'
import Paper from '@mui/material/Paper'
import Table from '@mui/material/Table'
import TableBody from '@mui/material/TableBody'
import TableCell from '@mui/material/TableCell'
import TableContainer from '@mui/material/TableContainer'
import TableHead from '@mui/material/TableHead'
import TableRow from '@mui/material/TableRow'
import TablePagination from '@mui/material/TablePagination'
import Typography from '@mui/material/Typography'

export default function AccountsPage() {
  const dispatch = useDispatch()
  const navigate = useNavigate()
  const [page, setPage] = useState(0)

  const { data, isLoading, error } = useAccounts(undefined, page, 20)

  useEffect(() => { dispatch(setPageTitle('Accounts')) }, [dispatch])

  if (isLoading) return <LoadingSpinner fullPage />

  return (
    <>
      <PageHeader
        title="Accounts"
        subtitle={`${data?.totalElements ?? 0} total`}
      />

      <ErrorMessage error={error} />

      <Paper elevation={0} sx={{ border: '1px solid', borderColor: 'divider' }}>
        <TableContainer>
          <Table aria-label="accounts table">
            <TableHead>
              <TableRow>
                <TableCell>Account Number</TableCell>
                <TableCell>Customer</TableCell>
                <TableCell>Type</TableCell>
                <TableCell>Status</TableCell>
                <TableCell align="right">Balance</TableCell>
                <TableCell>Opened</TableCell>
              </TableRow>
            </TableHead>
            <TableBody>
              {data?.content.length === 0 && (
                <TableRow>
                  <TableCell colSpan={6} align="center">
                    <Typography variant="body2" color="text.secondary" className="py-4">
                      No accounts yet. Open one from a customer's profile.
                    </Typography>
                  </TableCell>
                </TableRow>
              )}
              {data?.content.map((a) => (
                <TableRow
                  key={a.id}
                  hover
                  sx={{ cursor: 'pointer' }}
                  onClick={() => navigate(`/accounts/${a.id}`)}
                >
                  <TableCell sx={{ fontFamily: 'monospace' }}>{a.accountNumber}</TableCell>
                  <TableCell>{a.customerName}</TableCell>
                  <TableCell><StatusChip value={a.accountType} /></TableCell>
                  <TableCell><StatusChip value={a.status} /></TableCell>
                  <TableCell align="right" sx={{ fontWeight: 600 }}>
                    {a.currency} {a.balance.toLocaleString('en-US', { minimumFractionDigits: 2 })}
                  </TableCell>
                  <TableCell>{new Date(a.createdAt).toLocaleDateString()}</TableCell>
                </TableRow>
              ))}
            </TableBody>
          </Table>
        </TableContainer>
        <TablePagination
          component="div"
          count={data?.totalElements ?? 0}
          page={page}
          rowsPerPage={20}
          rowsPerPageOptions={[20]}
          onPageChange={(_, p) => setPage(p)}
        />
      </Paper>
    </>
  )
}
