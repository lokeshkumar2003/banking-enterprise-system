import Box from '@mui/material/Box'
import Toolbar from '@mui/material/Toolbar'
import { Outlet } from 'react-router-dom'
import { useSelector } from 'react-redux'
import type { RootState } from '@/store/store'
import Header from './Header'
import Sidebar from './Sidebar'

const DRAWER_WIDTH = 240

export default function Layout() {
  const sidebarOpen = useSelector((s: RootState) => s.ui.sidebarOpen)

  return (
    <Box sx={{ display: 'flex', minHeight: '100vh', bgcolor: 'grey.50' }}>
      <Header />
      <Sidebar open={sidebarOpen} />
      <Box
        component="main"
        sx={{
          flexGrow: 1,
          ml: sidebarOpen ? `${DRAWER_WIDTH}px` : 0,
          transition: 'margin 0.2s ease',
          minHeight: '100vh',
        }}
      >
        <Toolbar /> {/* offset for fixed AppBar */}
        <Box className="p-6 max-w-7xl mx-auto">
          <Outlet />
        </Box>
      </Box>
    </Box>
  )
}
