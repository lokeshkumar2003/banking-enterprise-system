import CircularProgress from '@mui/material/CircularProgress'
import Box from '@mui/material/Box'

interface Props {
  size?: number
  fullPage?: boolean
}

export default function LoadingSpinner({ size = 40, fullPage = false }: Props) {
  if (fullPage) {
    return (
      <Box className="flex items-center justify-center min-h-[60vh]">
        <CircularProgress size={size} />
      </Box>
    )
  }
  return (
    <Box className="flex items-center justify-center p-8">
      <CircularProgress size={size} />
    </Box>
  )
}
