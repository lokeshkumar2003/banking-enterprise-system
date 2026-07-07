import Chip from '@mui/material/Chip'
import type { AccountStatus, TransactionStatus, TransactionType } from '@/types'

type Status = AccountStatus | TransactionStatus | TransactionType

const colorMap: Record<string, 'success' | 'warning' | 'error' | 'default' | 'info'> = {
  ACTIVE: 'success',
  INACTIVE: 'warning',
  CLOSED: 'error',
  COMPLETED: 'success',
  FAILED: 'error',
  DEPOSIT: 'success',
  WITHDRAWAL: 'warning',
  TRANSFER_OUT: 'info',
  TRANSFER_IN: 'info',
  CHECKING: 'default',
  SAVINGS: 'default',
}

const labelMap: Record<string, string> = {
  TRANSFER_OUT: 'Transfer Out',
  TRANSFER_IN: 'Transfer In',
}

interface Props {
  value: Status | string
  size?: 'small' | 'medium'
}

export default function StatusChip({ value, size = 'small' }: Props) {
  return (
    <Chip
      label={labelMap[value] ?? value}
      color={colorMap[value] ?? 'default'}
      size={size}
      variant="outlined"
    />
  )
}
