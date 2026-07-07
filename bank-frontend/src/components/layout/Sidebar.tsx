import { NavLink } from 'react-router-dom'
import Drawer from '@mui/material/Drawer'
import List from '@mui/material/List'
import ListItemButton from '@mui/material/ListItemButton'
import ListItemIcon from '@mui/material/ListItemIcon'
import ListItemText from '@mui/material/ListItemText'
import Divider from '@mui/material/Divider'
import Typography from '@mui/material/Typography'
import Box from '@mui/material/Box'
import DashboardIcon from '@mui/icons-material/Dashboard'
import PeopleIcon from '@mui/icons-material/People'
import AccountBalanceIcon from '@mui/icons-material/AccountBalance'
import ReceiptLongIcon from '@mui/icons-material/ReceiptLong'
import BusinessIcon from '@mui/icons-material/Business'
import BadgeIcon from '@mui/icons-material/Badge'

const DRAWER_WIDTH = 240

const NAV = [
  { label: 'Dashboard',    path: '/',            icon: <DashboardIcon /> },
  { label: 'Customers',    path: '/customers',   icon: <PeopleIcon /> },
  { label: 'Accounts',     path: '/accounts',    icon: <AccountBalanceIcon /> },
  { label: 'Transactions', path: '/transactions', icon: <ReceiptLongIcon /> },
  { label: 'Branches',     path: '/branches',    icon: <BusinessIcon /> },
  { label: 'Employees',    path: '/employees',   icon: <BadgeIcon /> },
]

interface Props {
  open: boolean
}

export default function Sidebar({ open }: Props) {
  return (
    <Drawer
      variant="persistent"
      anchor="left"
      open={open}
      sx={{
        width: open ? DRAWER_WIDTH : 0,
        flexShrink: 0,
        '& .MuiDrawer-paper': {
          width: DRAWER_WIDTH,
          boxSizing: 'border-box',
          borderRight: '1px solid',
          borderColor: 'divider',
        },
      }}
    >
      <Box className="flex items-center px-4 py-5 gap-2">
        <AccountBalanceIcon color="primary" />
        <Typography variant="h6" color="primary" sx={{ fontWeight: 700 }}>
          BankPro
        </Typography>
      </Box>

      <Divider />

      <List sx={{ pt: 1 }}>
        {NAV.map(({ label, path, icon }) => (
          <NavLink
            key={path}
            to={path}
            end={path === '/'}
            style={{ textDecoration: 'none', color: 'inherit' }}
          >
            {({ isActive }) => (
              <ListItemButton
                selected={isActive}
                sx={{ mx: 1, my: 0.25, borderRadius: 1 }}
              >
                <ListItemIcon sx={{ minWidth: 36, color: isActive ? 'primary.main' : 'text.secondary' }}>
                  {icon}
                </ListItemIcon>
                <ListItemText
                  primary={label}
                  slotProps={{
                    primary: {
                      sx: {
                        fontSize: 14,
                        fontWeight: isActive ? 600 : 400,
                        color: isActive ? 'primary.main' : 'text.primary',
                      },
                    },
                  }}
                />
              </ListItemButton>
            )}
          </NavLink>
        ))}
      </List>
    </Drawer>
  )
}
