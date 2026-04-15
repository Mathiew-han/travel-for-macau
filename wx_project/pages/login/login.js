const userApi = require('../../api/user');
const auth = require('../../utils/auth');

Page({
  data: {
    username: '',
    password: '',
    loading: false,
    errorMsg: ''
  },

  onLoad() {
    // 检查是否已登录
    if (auth.isLoggedIn()) {
      wx.switchTab({
        url: '/pages/index/index'
      });
    }
  },

  // 输入用户名
  onUsernameInput(e) {
    this.setData({ 
      username: e.detail.value,
      errorMsg: '' // 清除错误提示
    });
  },

  // 输入密码
  onPasswordInput(e) {
    this.setData({ 
      password: e.detail.value,
      errorMsg: '' // 清除错误提示
    });
  },

  // 登录
  async handleLogin() {
    const { username, password } = this.data;

    // 验证输入
    if (!username || !password) {
      this.setData({
        errorMsg: '请输入用户名和密码'
      });
      return;
    }

    if (username.length < 3) {
      this.setData({
        errorMsg: '用户名至少3个字符'
      });
      return;
    }

    if (password.length < 6) {
      this.setData({
        errorMsg: '密码至少6个字符'
      });
      return;
    }

    this.setData({ loading: true, errorMsg: '' });

    try {
      // 调用登录 API
      const userInfo = await userApi.login({
        username,
        password
      });

      console.log('登录成功，用户信息:', userInfo);

      // 保存用户信息到本地存储
      if (userInfo && userInfo.id) {
        wx.setStorageSync('userId', userInfo.id);
        wx.setStorageSync('userInfo', userInfo);
        
        console.log('已保存用户信息:', {
          userId: userInfo.id,
          username: userInfo.username,
          nickname: userInfo.nickname
        });

        wx.showToast({
          title: '登录成功',
          icon: 'success',
          duration: 1500
        });

        // 延迟跳转到首页
        setTimeout(() => {
          wx.switchTab({
            url: '/pages/index/index'
          });
        }, 1500);
      } else {
        throw new Error('登录返回数据格式错误');
      }

    } catch (error) {
      console.error('登录失败:', error);
      this.setData({
        errorMsg: error.message || '登录失败，请检查用户名和密码'
      });
    } finally {
      this.setData({ loading: false });
    }
  },

  // 跳转到注册页
  goToRegister() {
    wx.navigateTo({
      url: '/pages/register/register'
    });
  }
});
