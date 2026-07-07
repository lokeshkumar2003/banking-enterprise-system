import Alert from '@mui/material/Alert'
import AlertTitle from '@mui/material/AlertTitle'
import type { AxiosError } from 'axios'
import type { ApiError } from '@/types'

interface Props {
  error: Error | AxiosError<ApiError> | null
  title?: string
}

export default function ErrorMessage({ error, title = 'Error' }: Props) {
  if (!error) return null

  const axiosError = error as AxiosError<ApiError>
  const message = axiosError.response?.data?.message ?? error.message ?? 'An unexpected error occurred'

  return (
    <Alert severity="error" className="my-4">
      <AlertTitle>{title}</AlertTitle>
      {message}
    </Alert>
  )
}
