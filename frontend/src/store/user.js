import { defineStore } from 'pinia'
import { ref } from 'vue'
import { login, logout, getUserInfo } from '@/api/auth'
import router from '@/router'

export const useUserStore = defineStore('user', () => {
  const token = ref(localStorage.getItem('token') || '')
  const userInfo = ref(null)

  /**
   * 登录
   */
  async function loginAction(loginForm) {
    try {
      const res = await login(loginForm)
      const { token: newToken, ...info } = res.data
      
      token.value = newToken
      userInfo.value = info
      
      localStorage.setItem('token', newToken)
      
      return res
    } catch (error) {
      return Promise.reject(error)
    }
  }

  /**
   * 获取用户信息
   */
  async function getUserInfoAction() {
    if (!userInfo.value?.userId) return
    
    try {
      const res = await getUserInfo(userInfo.value.userId)
      userInfo.value = res.data
    } catch (error) {
      console.error('获取用户信息失败:', error)
    }
  }

  /**
   * 退出登录
   */
  async function logoutAction() {
    try {
      await logout()
    } catch (error) {
      console.error('退出登录失败:', error)
    } finally {
      token.value = ''
      userInfo.value = null
      localStorage.removeItem('token')
      router.push('/login')
    }
  }

  return {
    token,
    userInfo,
    loginAction,
    getUserInfoAction,
    logoutAction
  }
})
