// 认证相关工具函数

// 保存用户信息
function setUserInfo(userInfo) {
  if (userInfo) {
    wx.setStorageSync('userId', userInfo.id)
    wx.setStorageSync('userInfo', userInfo)
  }
}

// 获取用户信息
function getUserInfo() {
  return wx.getStorageSync('userInfo') || null
}

// 获取用户ID
function getUserId() {
  return wx.getStorageSync('userId') || null
}

// 检查是否已登录
function isLoggedIn() {
  const userId = wx.getStorageSync('userId')
  return !!userId
}

// 清除登录信息
function clearLoginInfo() {
  wx.removeStorageSync('userId')
  wx.removeStorageSync('userInfo')
}

// 退出登录
function logout() {
  clearLoginInfo()
  wx.showToast({
    title: '已退出登录',
    icon: 'success'
  })
  // 跳转到首页
  setTimeout(() => {
    wx.switchTab({
      url: '/pages/index/index'
    })
  }, 1500)
}

// 检查登录状态，如果未登录则跳转到登录页
function requireLogin() {
  if (!isLoggedIn()) {
    wx.showModal({
      title: '提示',
      content: '请先登录',
      confirmText: '去登录',
      success: (res) => {
        if (res.confirm) {
          wx.navigateTo({
            url: '/pages/login/login'
          })
        }
      }
    })
    return false
  }
  return true
}

module.exports = {
  setUserInfo,
  getUserInfo,
  getUserId,
  isLoggedIn,
  clearLoginInfo,
  logout,
  requireLogin
}