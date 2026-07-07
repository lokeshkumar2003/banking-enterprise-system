import { useEffect } from 'react'
import { useDispatch } from 'react-redux'
import { setPageTitle } from '@/store/slices/uiSlice'
import { useCustomers } from '@/hooks/useCustomers'
import { useAccounts } from '@/hooks/useAccounts'
import Grid from '@mui/material/Grid'
import Card from '@mui/material/Card'
import CardContent from '@mui/material/CardContent'
import Typography from '@mui/material/Typography'
import Box from '@mui/material/Box'
import PeopleIcon from '@mui/icons-material/People'
import AccountBalanceIcon from '@mui/icons-material/AccountBalance'
import TrendingUpIcon from '@mui/icons-material/TrendingUp'
import LoadingSpinner from '@/components/common/LoadingSpinner'

interface StatCardProps {
  title: string
  value: string | number
  icon: React.ReactNode
  color: string
  subtitle?: string
}

function StatCard({ title, value, icon, color, subtitle }: StatCardProps) {
  return (
    <Card elevation={0} sx={{ border: '1px solid', borderColor: 'divider' }}>
      <CardContent>
        <Box className="flex items-start justify-between">
          <Box>
            <Typography variant="body2" color="text.secondary" gutterBottom>
              {title}
            </Typography>
            <Typography variant="h4" sx={{ fontWeight: 700 }}>
              {value}
            </Typography>
            {subtitle && (
              <Typography variant="caption" color="text.secondary">
                {subtitle}
              </Typography>
            )}
          </Box>
          <Box
            sx={{
              width: 48,
              height: 48,
              borderRadius: 2,
              bgcolor: color,
              display: 'flex',
              alignItems: 'center',
              justifyContent: 'center',
              color: 'white',
            }}
          >
            {icon}
          </Box>
        </Box>
      </CardContent>
    </Card>
  )
}

export default function DashboardPage() {
  const dispatch = useDispatch()
  const { data: customers, isLoading: customersLoading } = useCustomers(0, 1)
  const { data: accounts, isLoading: accountsLoading } = useAccounts(undefined, 0, 1)

  useEffect(() => {
    dispatch(setPageTitle('Dashboard'))
  }, [dispatch])

  if (customersLoading || accountsLoading) return <LoadingSpinner fullPage />

  const totalBalance = accounts?.content.reduce((sum, a) => sum + a.balance, 0) ?? 0

  return (
    <Box>
      <Typography variant="h5" gutterBottom sx={{ fontWeight: 700 }}>
        Overview
      </Typography>
      <Typography variant="body2" color="text.secondary" className="mb-6">
        Enterprise Banking Platform — real-time summary
      </Typography>

      <Grid container spacing={3}>
        <Grid size={{ xs: 12, sm: 6, md: 4 }}>
          <StatCard
            title="Total Customers"
            value={customers?.totalElements ?? 0}
            icon={<PeopleIcon />}
            color="#1976d2"
          />
        </Grid>
        <Grid size={{ xs: 12, sm: 6, md: 4 }}>
          <StatCard
            title="Total Accounts"
            value={accounts?.totalElements ?? 0}
            icon={<AccountBalanceIcon />}
            color="#388e3c"
          />
        </Grid>
        <Grid size={{ xs: 12, sm: 6, md: 4 }}>
          <StatCard
            title="Total Balance"
            value={`$${totalBalance.toLocaleString('en-US', { minimumFractionDigits: 2 })}`}
            icon={<TrendingUpIcon />}
            color="#f57c00"
            subtitle="across visible accounts"
          />
        </Grid>
      </Grid>

      <Box className="mt-8 p-6 rounded-lg border border-gray-200 bg-white">
        <Typography variant="h6" gutterBottom sx={{ fontWeight: 600 }}>
          Quick Start
        </Typography>
        <Typography variant="body2" color="text.secondary">
          Navigate using the sidebar to manage customers, open accounts, and process transactions.
          Use the Swagger UI at <strong>/api/swagger-ui</strong> to explore the REST API directly.
        </Typography>
      </Box>
    </Box>
  )
}
