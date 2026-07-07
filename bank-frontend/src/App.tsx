import { createTheme, ThemeProvider, CssBaseline } from '@mui/material'
import AuthProvider from './auth/AuthProvider'
import AppRoutes from './routes'

const theme = createTheme({
  palette: {
    mode: 'light',
    primary: { main: '#1565c0' },
    background: { default: '#f5f7fa' },
  },
  typography: {
    fontFamily: '"Inter", "Roboto", "Helvetica Neue", Arial, sans-serif',
  },
  components: {
    MuiTableHead: {
      styleOverrides: {
        root: { '& .MuiTableCell-root': { fontWeight: 600, backgroundColor: '#f8fafc' } },
      },
    },
    MuiCard: {
      defaultProps: { elevation: 0 },
    },
  },
})

export default function App() {
  return (
    <ThemeProvider theme={theme}>
      <CssBaseline />
      <AuthProvider>
        <AppRoutes />
      </AuthProvider>
    </ThemeProvider>
  )
}
