import AppBar from '@mui/material/AppBar'
import Toolbar from '@mui/material/Toolbar'
import IconButton from '@mui/material/IconButton'
import Typography from '@mui/material/Typography'
import MenuIcon from '@mui/icons-material/Menu'
import { useDispatch, useSelector } from 'react-redux'
import { toggleSidebar } from '@/store/slices/uiSlice'
import type { RootState } from '@/store/store'

export default function Header() {
  const dispatch = useDispatch()
  const { pageTitle } = useSelector((s: RootState) => s.ui)

  return (
    <AppBar
      position="fixed"
      elevation={0}
      sx={{
        zIndex: (theme) => theme.zIndex.drawer + 1,
        borderBottom: '1px solid',
        borderColor: 'divider',
        bgcolor: 'background.paper',
        color: 'text.primary',
      }}
    >
      <Toolbar>
        <IconButton
          edge="start"
          onClick={() => dispatch(toggleSidebar())}
          aria-label="toggle sidebar"
          sx={{ mr: 2 }}
        >
          <MenuIcon />
        </IconButton>
        <Typography variant="h6" component="h1" sx={{ fontWeight: 600 }}>
          {pageTitle}
        </Typography>
      </Toolbar>
    </AppBar>
  )
}
