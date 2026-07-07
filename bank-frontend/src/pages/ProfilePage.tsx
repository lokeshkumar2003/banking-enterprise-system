import { useState } from 'react'
import { useSelector } from 'react-redux'
import { useForm } from 'react-hook-form'
import { zodResolver } from '@hookform/resolvers/zod'
import { z } from 'zod'
import { useMutation, useQuery, useQueryClient } from '@tanstack/react-query'
import {
  Alert,
  Avatar,
  Box,
  Button,
  Card,
  CardContent,
  Chip,
  CircularProgress,
  Stack,
  TextField,
  Typography,
} from '@mui/material'
import EditIcon from '@mui/icons-material/Edit'
import SaveIcon from '@mui/icons-material/Save'
import CancelIcon from '@mui/icons-material/Cancel'
import api from '@/services/api'
import type { RootState } from '@/store/store'

interface UserProfileResponse {
  id: string
  fullName: string | null
  phone: string | null
  dateOfBirth: string | null
  bio: string | null
  avatarUrl: string | null
  roles: string[]
}

interface UpdateProfileRequest {
  fullName: string
  phone?: string
  dateOfBirth?: string
  bio?: string
  avatarUrl?: string
}

const profileSchema = z.object({
  fullName: z.string().min(1, 'Full name is required').max(200),
  phone: z.string().max(20).optional().or(z.literal('')),
  dateOfBirth: z.string().optional().or(z.literal('')),
  bio: z.string().max(1000).optional().or(z.literal('')),
  avatarUrl: z.string().max(500).optional().or(z.literal('')),
})

type ProfileFormValues = z.infer<typeof profileSchema>

function getInitials(name: string | null | undefined): string {
  if (!name) return '?'
  return name
    .split(' ')
    .map((part) => part[0])
    .join('')
    .toUpperCase()
    .slice(0, 2)
}

export default function ProfilePage() {
  const queryClient = useQueryClient()
  const authUser = useSelector((state: RootState) => state.auth.user)
  const [editMode, setEditMode] = useState(false)

  const { data: profile, isLoading, error } = useQuery<UserProfileResponse>({
    queryKey: ['profile', 'me'],
    queryFn: async () => {
      const { data } = await api.get<UserProfileResponse>('/v1/users/me')
      return data
    },
  })

  const {
    register,
    handleSubmit,
    reset,
    formState: { errors },
  } = useForm<ProfileFormValues>({
    resolver: zodResolver(profileSchema),
    values: profile
      ? {
          fullName: profile.fullName ?? '',
          phone: profile.phone ?? '',
          dateOfBirth: profile.dateOfBirth ?? '',
          bio: profile.bio ?? '',
          avatarUrl: profile.avatarUrl ?? '',
        }
      : undefined,
  })

  const mutation = useMutation({
    mutationFn: async (values: ProfileFormValues) => {
      const payload: UpdateProfileRequest = {
        fullName: values.fullName,
        phone: values.phone || undefined,
        dateOfBirth: values.dateOfBirth || undefined,
        bio: values.bio || undefined,
        avatarUrl: values.avatarUrl || undefined,
      }
      const { data } = await api.put<UserProfileResponse>('/v1/users/me', payload)
      return data
    },
    onSuccess: (updated) => {
      queryClient.setQueryData(['profile', 'me'], updated)
      setEditMode(false)
    },
  })

  const handleCancel = () => {
    reset()
    setEditMode(false)
    mutation.reset()
  }

  if (isLoading) {
    return (
      <Box sx={{ display: 'flex', justifyContent: 'center', mt: 8 }}>
        <CircularProgress />
      </Box>
    )
  }

  if (error) {
    return (
      <Box sx={{ mt: 4 }}>
        <Alert severity="error">Failed to load profile. Please try again.</Alert>
      </Box>
    )
  }

  const displayName = profile?.fullName ?? authUser?.fullName ?? 'Unknown'
  const displayEmail = authUser?.email ?? ''
  const displayRoles = profile?.roles ?? authUser?.roles ?? []

  return (
    <Box sx={{ maxWidth: 600, mx: 'auto', mt: 4, px: 2 }}>
      <Card>
        <CardContent sx={{ p: { xs: 3, sm: 4 } }}>
          <Stack spacing={3}>
            {/* Header */}
            <Stack direction="row" spacing={2} sx={{ alignItems: 'center' }}>
              <Avatar
                src={profile?.avatarUrl ?? undefined}
                sx={{ width: 72, height: 72, bgcolor: 'primary.main', fontSize: 28 }}
              >
                {!profile?.avatarUrl && getInitials(displayName)}
              </Avatar>
              <Box sx={{ flex: 1 }}>
                <Typography variant="h6" sx={{ fontWeight: 600 }}>
                  {displayName}
                </Typography>
                <Typography variant="body2" color="text.secondary">
                  {displayEmail}
                </Typography>
                <Stack direction="row" spacing={0.5} sx={{ mt: 0.5, flexWrap: 'wrap' }}>
                  {displayRoles.map((role) => (
                    <Chip key={role} label={role} size="small" color="primary" variant="outlined" />
                  ))}
                </Stack>
              </Box>
              {!editMode && (
                <Button
                  startIcon={<EditIcon />}
                  variant="outlined"
                  size="small"
                  onClick={() => setEditMode(true)}
                >
                  Edit
                </Button>
              )}
            </Stack>

            {/* Mutation error */}
            {mutation.isError && (
              <Alert severity="error">Failed to save profile. Please try again.</Alert>
            )}

            {/* Form / Read-only view */}
            {editMode ? (
              <Box
                component="form"
                onSubmit={handleSubmit((v) => mutation.mutate(v))}
                noValidate
              >
                <Stack spacing={2}>
                  <TextField
                    label="Full name"
                    fullWidth
                    error={!!errors.fullName}
                    helperText={errors.fullName?.message}
                    {...register('fullName')}
                  />
                  <TextField
                    label="Phone"
                    fullWidth
                    error={!!errors.phone}
                    helperText={errors.phone?.message}
                    {...register('phone')}
                  />
                  <TextField
                    label="Date of birth"
                    type="date"
                    fullWidth
                    slotProps={{ inputLabel: { shrink: true } }}
                    error={!!errors.dateOfBirth}
                    helperText={errors.dateOfBirth?.message}
                    {...register('dateOfBirth')}
                  />
                  <TextField
                    label="Bio"
                    fullWidth
                    multiline
                    rows={3}
                    error={!!errors.bio}
                    helperText={errors.bio?.message}
                    {...register('bio')}
                  />
                  <TextField
                    label="Avatar URL"
                    fullWidth
                    error={!!errors.avatarUrl}
                    helperText={errors.avatarUrl?.message}
                    {...register('avatarUrl')}
                  />
                  <Stack direction="row" spacing={1} sx={{ justifyContent: 'flex-end' }}>
                    <Button
                      startIcon={<CancelIcon />}
                      variant="outlined"
                      color="inherit"
                      onClick={handleCancel}
                      disabled={mutation.isPending}
                    >
                      Cancel
                    </Button>
                    <Button
                      type="submit"
                      startIcon={
                        mutation.isPending ? (
                          <CircularProgress size={16} color="inherit" />
                        ) : (
                          <SaveIcon />
                        )
                      }
                      variant="contained"
                      disabled={mutation.isPending}
                    >
                      {mutation.isPending ? 'Saving…' : 'Save'}
                    </Button>
                  </Stack>
                </Stack>
              </Box>
            ) : (
              <Stack spacing={1.5}>
                <InfoRow label="Phone" value={profile?.phone} />
                <InfoRow label="Date of birth" value={profile?.dateOfBirth} />
                <InfoRow label="Bio" value={profile?.bio} />
              </Stack>
            )}
          </Stack>
        </CardContent>
      </Card>
    </Box>
  )
}

function InfoRow({ label, value }: { label: string; value: string | null | undefined }) {
  return (
    <Box>
      <Typography variant="caption" color="text.secondary" sx={{ display: 'block' }}>
        {label}
      </Typography>
      <Typography variant="body2">{value || '—'}</Typography>
    </Box>
  )
}
