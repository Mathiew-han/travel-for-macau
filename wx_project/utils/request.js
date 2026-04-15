/**
 * 微信小程序网络请求封装
 */

const config = require('../config.js')

// 全局加载计数器
let loadingCount = 0

/**
 * 网络请求封装
 * @param {Object} options 请求配置
 * @returns {Promise} Promise对象
 */
function request(options) {
  return new Promise((resolve, reject) => {
    // 获取存储的userId和cookie
    const token = wx.getStorageSync('token')
    const userId = wx.getStorageSync('userId') || ''
    const cookie = wx.getStorageSync('cookie') || ''

    console.log('Request:', options.url, 'userId:', userId, 'cookie:', cookie)

    // 只在没有指定showLoading时才显示
    const shouldShowLoading = options.showLoading !== false
    if (shouldShowLoading) {
      loadingCount++
      if (loadingCount === 1) {
        wx.showLoading({
          title: '加载中...',
          mask: true
        })
      }
    }

    // 构建请求headers
    const headers = {
      'content-type': 'application/json',
      'Cookie': cookie,
      'X-User-Id': userId,
      ...options.headers
    }

    // 如果有token，添加到请求头
    if (token) {
      headers['Authorization'] = `Bearer ${token}`
    }

    // 构建完整URL
    let url = options.url
    if (!url.startsWith('http')) {
      url = config.BASE_URL + url
    }

    // 发起请求
    wx.request({
      url: url,
      method: options.method || 'GET',
      data: options.data || options.params || {},
      header: headers,
      success: (res) => {
        // 确保 hideLoading 被调用
        if (shouldShowLoading) {
          loadingCount--
          if (loadingCount === 0) {
            wx.hideLoading()
          }
        }

        const response = res.data

        // 检查响应状态码
        if (response.code === 0 || response.code === 200) {
          // 请求成功，返回数据
          resolve(response.data)
        } else {
          // 请求失败
          wx.showToast({
            title: response.message || '请求失败',
            icon: 'none',
            duration: 2000
          })

          // 处理401未授权错误
          if (response.code === 401) {
            // 清除本地存储
            wx.removeStorageSync('token')
            wx.removeStorageSync('userId')
            wx.removeStorageSync('userInfo')

            // 跳转到登录页
            wx.redirectTo({
              url: '/pages/login/login'
            })
          }

          reject(new Error(response.message || '请求失败'))
        }
      },
      fail: (err) => {
        // 确保 hideLoading 被调用
        if (shouldShowLoading) {
          loadingCount--
          if (loadingCount === 0) {
            wx.hideLoading()
          }
        }

        console.error('请求失败:', err)

        // 显示错误提示
        wx.showToast({
          title: '网络异常，请检查网络连接',
          icon: 'none',
          duration: 2000
        })

        reject(err)
      }
    })
  })
}

/**
 * GET请求
 */
function get(url, params) {
  return request({
    url,
    method: 'GET',
    params
  })
}

/**
 * POST请求
 */
function post(url, data) {
  return request({
    url,
    method: 'POST',
    data
  })
}

/**
 * PUT请求
 */
function put(url, data) {
  return request({
    url,
    method: 'PUT',
    data
  })
}

/**
 * DELETE请求
 */
function del(url, data) {
  return request({
    url,
    method: 'DELETE',
    data
  })
}

module.exports = {
  request,
  get,
  post,
  put,
  delete: del
}