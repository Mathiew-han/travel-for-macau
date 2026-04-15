// app.js
const userApi = require('./api/user.js')

App({
  globalData: {
    userInfo: null,
    isLoggedIn: false,
    baseUrl: 'http://localhost:8101/api'
  },

  onLaunch() {
    console.log('[App] 小程序启动')
    
    // 检查登录状态
    this.checkLoginStatus()
  },

  onShow() {
    console.log('[App] 小程序显示')
    
    // 检查登录状态
    this.checkLoginStatus()
  },

  // 检查登录状态
  checkLoginStatus() {
    const token = wx.getStorageSync('token')
    const userInfo = wx.getStorageSync('userInfo')

    if (token && userInfo) {
      this.globalData.isLoggedIn = true
      this.globalData.userInfo = userInfo
      
      // 同步获取最新用户信息
      this.syncUserInfo()
    } else {
      this.globalData.isLoggedIn = false
      this.globalData.userInfo = null
    }
  },

  // 同步用户信息
  async syncUserInfo() {
    try {
      const userInfo = await userApi.getCurrentUserInfo()
      if (userInfo) {
        this.globalData.userInfo = userInfo
        wx.setStorageSync('userInfo', userInfo)
      }
    } catch (error) {
      console.error('[App] 同步用户信息失败:', error)
    }
  },

  // 设置用户信息
  setUserInfo(userInfo) {
    this.globalData.userInfo = userInfo
    this.globalData.isLoggedIn = true
    wx.setStorageSync('userInfo', userInfo)
  },

  // 清除用户信息
  clearUserInfo() {
    this.globalData.userInfo = null
    this.globalData.isLoggedIn = false
    wx.removeStorageSync('userInfo')
    wx.removeStorageSync('token')
  },

  // 显示加载提示
  showLoading(title = '加载中...') {
    wx.showLoading({
      title,
      mask: true
    })
  },

  // 隐藏加载提示
  hideLoading() {
    wx.hideLoading()
  },

  // 显示消息提示
  showToast(title, icon = 'none', duration = 2000) {
    wx.showToast({
      title,
      icon,
      duration
    })
  },

  // 显示确认对话框
  showConfirm(content, title = '提示') {
    return new Promise((resolve) => {
      wx.showModal({
        title,
        content,
        success(res) {
          resolve(res.confirm)
        },
        fail() {
          resolve(false)
        }
      })
    })
  },

  // 跳转到登录页
  navigateToLogin() {
    const pages = getCurrentPages()
    const currentPage = pages[pages.length - 1]
    const currentRoute = currentPage ? currentPage.route : ''

    wx.navigateTo({
      url: `/pages/login/login?redirect=${encodeURIComponent('/' + currentRoute)}`
    })
  }
})