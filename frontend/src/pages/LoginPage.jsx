import { useState } from 'react'
import { dashboardPathFor, LOGIN_PATH } from '../auth/routes'
import { useAuth } from '../auth/useAuth'
import LoginForm from '../components/auth/LoginForm'
import RegisterForm from '../components/auth/RegisterForm'
import '../styles/auth.css'

export default function LoginPage({ navigate }) {
  const { clearSession, login, register } = useAuth()
  const [activeTab, setActiveTab] = useState('login')
  const [successMessage, setSuccessMessage] = useState('')
  const [placeholderMessage, setPlaceholderMessage] = useState('')

  async function handleLogin(credentials) {
    const user = await login(credentials)
    const nextPath = dashboardPathFor(user.role)
    if (nextPath === LOGIN_PATH) {
      clearSession()
      navigate(LOGIN_PATH, true)
      return
    }
    navigate(nextPath, true)
  }

  async function handleRegister(payload) {
    await register(payload)
    setSuccessMessage('Tạo tài khoản thành công. Vui lòng đăng nhập.')
    setPlaceholderMessage('')
    setActiveTab('login')
  }

  function switchTab(tab) {
    setActiveTab(tab)
    setPlaceholderMessage('')
    if (tab === 'register') {
      setSuccessMessage('')
    }
  }

  function showForgotPasswordPlaceholder() {
    setSuccessMessage('')
    setPlaceholderMessage('Vui lòng liên hệ quản trị viên để được cấp lại mật khẩu.')
  }

  return (
    <main className="auth-page">
      <section className="auth-card" aria-labelledby="auth-title">
        <header className="auth-card-header">
          <h1 id="auth-title">UniBooking</h1>
          <p>Đặt phòng học, phòng họp nhanh và minh bạch trong trường.</p>
        </header>

        <div className="auth-tabs" role="tablist" aria-label="Đăng nhập hoặc đăng ký">
          <button
            aria-selected={activeTab === 'login'}
            className={activeTab === 'login' ? 'auth-tab auth-tab-active' : 'auth-tab'}
            onClick={() => switchTab('login')}
            role="tab"
            type="button"
          >
            Đăng nhập
          </button>
          <button
            aria-selected={activeTab === 'register'}
            className={activeTab === 'register' ? 'auth-tab auth-tab-active' : 'auth-tab'}
            onClick={() => switchTab('register')}
            role="tab"
            type="button"
          >
            Đăng ký
          </button>
        </div>

        <div className="auth-card-body">
          {placeholderMessage && <p className="auth-note">{placeholderMessage}</p>}

          {activeTab === 'login' ? (
            <LoginForm
              message={successMessage}
              onForgotPassword={showForgotPasswordPlaceholder}
              onLogin={handleLogin}
              onSwitchMode={() => switchTab('register')}
            />
          ) : (
            <RegisterForm onRegister={handleRegister} />
          )}
        </div>
      </section>
    </main>
  )
}
