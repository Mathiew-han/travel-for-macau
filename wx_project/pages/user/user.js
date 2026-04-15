// user.js
const userApi = require('../../api/user')
const favoriteApi = require('../../api/favorite')
const imageUtils = require('../../utils/image')

Page({
  data: {
    userInfo: null,
    isLoggedIn: false,
    favoritesStats: {
      total: 0,
      visited: 0,
      planning: 0
    },
    showLoginModal: false
  },

  onLoad() {
    this.checkLoginStatus()
  },

  onShow() {
    this.checkLoginStatus()
  },

  // 检查登录状态
  checkLoginStatus() {
    const userId = wx.getStorageSync('userId')
    let userInfo = wx.getStorageSync('userInfo')
    
    console.log('检查登录状态:', { userId, userInfo })
    
    if (userId && userInfo) {
      // 处理头像 URL
      if (userInfo.avatar) {
        userInfo.avatar = imageUtils.processImageUrl(userInfo.avatar)
      }
      this.setData({ 
        isLoggedIn: true,
        userInfo: userInfo
      })
      this.loadFavoritesStats()
    } else if (userId) {
      // 有 userId 但没有 userInfo，尝试从服务器加载
      this.setData({ isLoggedIn: true })
      this.loadUserInfo()
      this.loadFavoritesStats()
    } else {
      this.setData({
        isLoggedIn: false,
        userInfo: null
      })
    }
  },

  // 加载用户信息
  async loadUserInfo() {
    try {
      wx.showLoading({ title: '加载中...' })
      let userInfo = await userApi.getCurrentUser()
      if (userInfo) {
        // 处理头像 URL
        if (userInfo.avatar) {
          userInfo.avatar = imageUtils.processImageUrl(userInfo.avatar)
        }
        this.setData({ userInfo })
        // 同步更新本地存储
        wx.setStorageSync('userInfo', userInfo)
      }
    } catch (error) {
      console.error('加载用户信息失败:', error)
      // 如果加载失败，尝试从本地存储获取
      let localUserInfo = wx.getStorageSync('userInfo')
      if (localUserInfo) {
        // 处理头像 URL
        if (localUserInfo.avatar) {
          localUserInfo.avatar = imageUtils.processImageUrl(localUserInfo.avatar)
        }
        this.setData({ userInfo: localUserInfo })
      } else {
        wx.showToast({ title: '加载失败', icon: 'none' })
      }
    } finally {
      wx.hideLoading()
    }
  },

  // 加载收藏统计
  async loadFavoritesStats() {
    try {
      const userId = wx.getStorageSync('userId')
      if (!userId) return

      const result = await favoriteApi.getFavorites({ userId, page: 1, page_size: 100 })
      if (result && result.list) {
        const stats = {
          total: result.total || result.list.length,
          visited: result.list.filter(item => item.visit_status === '已游览').length,
          planning: result.list.filter(item => item.visit_status === '计划中').length
        }
        this.setData({ favoritesStats: stats })
      }
    } catch (error) {
      console.error('加载收藏统计失败:', error)
    }
  },

  // 显示登录弹窗
  showLogin() {
    this.setData({ showLoginModal: true })
  },

  // 隐藏登录弹窗
  hideLoginModal() {
    this.setData({ showLoginModal: false })
  },

  // 跳转到登录页
  goToLogin() {
    wx.navigateTo({ url: '/pages/login/login' })
    this.hideLoginModal()
  },

  // 跳转到注册页
  goToRegister() {
    wx.navigateTo({ url: '/pages/register/register' })
  },

  // 跳转到收藏页
  goToFavorites() {
    wx.navigateTo({ url: '/pages/favorites/favorites' })
  },

  // 跳转到偏好设置
  goToPreferences() {
    const { isLoggedIn } = this.data
    if (!isLoggedIn) {
      this.showLogin()
      return
    }
    wx.navigateTo({ url: '/pages/preference/preference' })
  },

  // 修改头像
  changeAvatar() {
    const { isLoggedIn } = this.data
    if (!isLoggedIn) {
      this.showLogin()
      return
    }

    wx.chooseMedia({
      count: 1,
      mediaType: ['image'],
      sourceType: ['album', 'camera'],
      success: async (res) => {
        const file = res.tempFiles[0]
        if (file.size > 5 * 1024 * 1024) {
          wx.showToast({ title: '图片不能超过5MB', icon: 'none' })
          return
        }

        try {
          wx.showLoading({ title: '上传中...' })
          let avatarUrl = await userApi.uploadAvatar(file.tempFilePath)
          
          // 处理头像 URL
          avatarUrl = imageUtils.processImageUrl(avatarUrl)
          
          // 更新本地数据
          const userInfo = { ...this.data.userInfo, avatar: avatarUrl }
          this.setData({ userInfo })
          wx.setStorageSync('userInfo', userInfo)
          
          wx.showToast({ title: '上传成功', icon: 'success' })
        } catch (error) {
          console.error('上传头像失败:', error)
          wx.showToast({ title: '上传失败', icon: 'none' })
        } finally {
          wx.hideLoading()
        }
      }
    })
  },

  // 修改昵称
  changeNickname() {
    const { isLoggedIn, userInfo } = this.data
    if (!isLoggedIn) {
      this.showLogin()
      return
    }

    wx.showModal({
      title: '修改昵称',
      editable: true,
      placeholderText: '请输入新昵称',
      content: userInfo.nickname || '',
      success: async (res) => {
        if (res.confirm && res.content) {
          try {
            wx.showLoading({ title: '保存中...' })
            await userApi.updateCurrentUser({ nickname: res.content })
            
            const updatedUserInfo = { ...userInfo, nickname: res.content }
            this.setData({ userInfo: updatedUserInfo })
            wx.setStorageSync('userInfo', updatedUserInfo)
            
            wx.showToast({ title: '修改成功', icon: 'success' })
          } catch (error) {
            console.error('修改昵称失败:', error)
            wx.showToast({ title: '修改失败', icon: 'none' })
          } finally {
            wx.hideLoading()
          }
        }
      }
    })
  },

  // 修改邮箱
  changeEmail() {
    const { isLoggedIn, userInfo } = this.data
    if (!isLoggedIn) {
      this.showLogin()
      return
    }

    wx.showModal({
      title: '修改邮箱',
      editable: true,
      placeholderText: '请输入邮箱',
      content: userInfo.email || '',
      success: async (res) => {
        if (res.confirm && res.content) {
          try {
            wx.showLoading({ title: '保存中...' })
            
            // 添加日志
            const userId = wx.getStorageSync('userId')
            console.log('修改邮箱 - userId:', userId)
            console.log('修改邮箱 - 新邮箱:', res.content)
            
            await userApi.updateCurrentUser({ email: res.content })

            const updatedUserInfo = { ...userInfo, email: res.content }
            this.setData({ userInfo: updatedUserInfo })
            wx.setStorageSync('userInfo', updatedUserInfo)

            wx.showToast({ title: '修改成功', icon: 'success' })
          } catch (error) {
            console.error('修改邮箱失败:', error)
            wx.showToast({ title: '修改失败', icon: 'none' })
          } finally {
            wx.hideLoading()
          }
        }
      }
    })
  },

  // 修改手机号
  changePhone() {
    const { isLoggedIn, userInfo } = this.data
    if (!isLoggedIn) {
      this.showLogin()
      return
    }

    wx.showModal({
      title: '修改手机号',
      editable: true,
      placeholderText: '请输入手机号',
      content: userInfo.phone || '',
      success: async (res) => {
        if (res.confirm && res.content) {
          try {
            wx.showLoading({ title: '保存中...' })
            await userApi.updateCurrentUser({ phone: res.content })

            const updatedUserInfo = { ...userInfo, phone: res.content }
            this.setData({ userInfo: updatedUserInfo })
            wx.setStorageSync('userInfo', updatedUserInfo)

            wx.showToast({ title: '修改成功', icon: 'success' })
          } catch (error) {
            console.error('修改手机号失败:', error)
            wx.showToast({ title: '修改失败', icon: 'none' })
          } finally {
            wx.hideLoading()
          }
        }
      }
    })
  },

  // 修改密码
  changePassword() {
    const { isLoggedIn } = this.data
    if (!isLoggedIn) {
      this.showLogin()
      return
    }

    wx.navigateTo({ url: '/pages/password/password' })
  },

  // 退出登录
  handleLogout() {
    wx.showModal({
      title: '提示',
      content: '确定要退出登录吗？',
      success: (res) => {
        if (res.confirm) {
          wx.removeStorageSync('userId')
          wx.removeStorageSync('userInfo')
          
          this.setData({
            isLoggedIn: false,
            userInfo: null,
            favoritesStats: { total: 0, visited: 0, planning: 0 }
          })
          
          wx.showToast({ title: '已退出登录', icon: 'success' })
        }
      }
    })
  },

  // 关于我们
  showAbout() {
    wx.showModal({
      title: '关于我们',
      content: '澳门旅游推荐小程序\n版本 1.0.0\n\n为您提供澳门景点推荐、天气查询、收藏管理等服务',
      showCancel: false
    })
  },

  // 联系客服
  contactService() {
    wx.showModal({
      title: '联系客服',
      content: '客服电话：400-888-8888\n客服微信：macau_travel',
      showCancel: false
    })
  }
})
