import { useEffect } from 'react'
import { useDispatch } from 'react-redux'
import { supabase } from '@/lib/supabaseClient'
import { setAuth, clearAuth, setAuthLoading } from '@/store/slices/authSlice'
import type { AuthUser } from '@/store/slices/authSlice'
import api from '@/services/api'
import type { Session } from '@supabase/supabase-js'

interface AuthUserResponse {
  userId: string
  email: string
  fullName: string | null
  avatarUrl: string | null
  roles: string[]
  permissions: string[]
}

async function loadAndDispatchAuth(session: Session, dispatch: ReturnType<typeof useDispatch>) {
  try {
    const { data } = await api.get<AuthUserResponse>('/v1/auth/me', {
      headers: { Authorization: `Bearer ${session.access_token}` },
    })

    const user: AuthUser = {
      id: data.userId,
      email: data.email,
      fullName: data.fullName,
      roles: data.roles,
      permissions: data.permissions,
    }

    dispatch(setAuth({ user, token: session.access_token }))
  } catch {
    // Spring Boot ME call failed — still set a minimal auth state from Supabase session
    const supabaseUser = session.user
    const user: AuthUser = {
      id: supabaseUser.id,
      email: supabaseUser.email ?? '',
      fullName: null,
      roles: [],
      permissions: [],
    }
    dispatch(setAuth({ user, token: session.access_token }))
  }
}

interface AuthProviderProps {
  children: React.ReactNode
}

export default function AuthProvider({ children }: AuthProviderProps) {
  const dispatch = useDispatch()

  useEffect(() => {
    dispatch(setAuthLoading(true))

    supabase.auth.getSession().then(({ data: { session } }) => {
      if (session) {
        loadAndDispatchAuth(session, dispatch).finally(() => dispatch(setAuthLoading(false)))
      } else {
        dispatch(setAuthLoading(false))
      }
    })

    const { data: { subscription } } = supabase.auth.onAuthStateChange((event, session) => {
      if (event === 'SIGNED_IN' && session) {
        loadAndDispatchAuth(session, dispatch)
      } else if (event === 'SIGNED_OUT') {
        dispatch(clearAuth())
      }
    })

    return () => subscription.unsubscribe()
  }, [dispatch])

  return <>{children}</>
}
