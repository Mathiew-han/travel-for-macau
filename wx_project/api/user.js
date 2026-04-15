/**
 * 用户相关API
 */
const request = require('../utils/request').request;

/**
 * 用户登录
 */
function login(data) {
  return request({
    url: '/user/login',
    method: 'POST',
    data
  });
}

/**
 * 用户注册
 */
function register(data) {
  return request({
    url: '/user/register',
    method: 'POST',
    data
  });
}

/**
 * 获取当前登录用户信息
 */
function getCurrentUser() {
  return request({
    url: '/user/get/login',
    method: 'GET'
  });
}

/**
 * 获取用户信息
 */
function getUserById(id) {
  return request({
    url: `/user/${id}`,
    method: 'GET'
  });
}

/**
 * 更新用户信息
 */
function updateUser(id, data) {
  return request({
    url: `/user/${id}`,
    method: 'PUT',
    data
  });
}

/**
 * 更新当前用户信息
 */
function updateCurrentUser(data) {
  return request({
    url: '/user/update/my',
    method: 'PUT',
    data
  });
}

/**
 * 更新用户兴趣偏好
 */
function updatePreferences(data) {
  return request({
    url: '/user/preferences',
    method: 'PUT',
    data
  });
}

/**
 * 修改密码
 */
function changePassword(data) {
  return request({
    url: '/user/change-password',
    method: 'PUT',
    data
  });
}

/**
 * 上传头像
 */
function uploadAvatar(filePath) {
  return new Promise((resolve, reject) => {
    const userId = wx.getStorageSync('userId');
    if (!userId) {
      reject(new Error('用户未登录'));
      return;
    }

    wx.uploadFile({
      url: getApp().globalData.baseUrl + '/user/upload-avatar',
      filePath: filePath,
      name: 'file',
      header: {
        'X-User-Id': userId,
        'cookie': wx.getStorageSync('cookie') || ''
      },
      success: (res) => {
        try {
          const data = JSON.parse(res.data);
          if (data.code === 0 || data.code === 200) {
            resolve(data.data);
          } else {
            reject(new Error(data.message || '上传失败'));
          }
        } catch (e) {
          reject(e);
        }
      },
      fail: reject
    });
  });
}

/**
 * 从本地存储获取用户信息（同步）
 */
function getUserInfo() {
  const userInfo = wx.getStorageSync('userInfo') || {};
  const userId = wx.getStorageSync('userId');
  if (userId && !userInfo.id) {
    userInfo.id = userId;
  }
  return userInfo;
}

module.exports = {
  login,
  register,
  getCurrentUser,
  getUserById,
  updateUser,
  updateCurrentUser,
  updatePreferences,
  changePassword,
  uploadAvatar,
  getUserInfo
};
