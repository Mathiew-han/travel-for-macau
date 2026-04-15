// pages/register/register.js
const userAPI = require('../../api/user.js');

Page({
  data: {
    userAccount: '',
    password: '',
    confirmPassword: '',
    nickname: '',
    loading: false,
    errorMsg: ''
  },

  // 输入账号
  onUserAccountInput(e) {
    this.setData({ 
      userAccount: e.detail.value,
      errorMsg: ''
    });
  },

  // 输入密码
  onPasswordInput(e) {
    this.setData({ 
      password: e.detail.value,
      errorMsg: ''
    });
  },

  // 输入确认密码
  onConfirmPasswordInput(e) {
    this.setData({ 
      confirmPassword: e.detail.value,
      errorMsg: ''
    });
  },

  // 输入昵称
  onNicknameInput(e) {
    this.setData({ 
      nickname: e.detail.value,
      errorMsg: ''
    });
  },

  // 注册
  async onRegister() {
    const { userAccount, password, confirmPassword, nickname } = this.data;

    // 验证输入
    if (!userAccount || !password || !confirmPassword) {
      this.setData({
        errorMsg: '请填写所有必填项'
      });
      return;
    }

    if (userAccount.length < 3) {
      this.setData({
        errorMsg: '账号至少3个字符'
      });
      return;
    }

    if (password.length < 6) {
      this.setData({
        errorMsg: '密码长度至少6位'
      });
      return;
    }

    if (password !== confirmPassword) {
      this.setData({
        errorMsg: '两次密码不一致'
      });
      return;
    }

    this.setData({ loading: true, errorMsg: '' });

    try {
      // 发送注册请求，包含 confirmPassword
      const result = await userAPI.register({
        username: userAccount,
        password: password,
        confirmPassword: confirmPassword,  // 确保发送 confirmPassword
        nickname: nickname || userAccount
      });

      console.log('注册成功:', result);

      wx.showToast({ 
        title: '注册成功', 
        icon: 'success',
        duration: 1500
      });

      // 延迟跳转到登录页
      setTimeout(() => {
        wx.redirectTo({ url: '/pages/login/login' });
      }, 1500);

    } catch (error) {
      console.error('注册失败:', error);
      this.setData({
        errorMsg: error.message || '注册失败，请稍后重试'
      });
    } finally {
      this.setData({ loading: false });
    }
  },

  // 跳转到登录页
  goToLogin() {
    wx.navigateBack();
  }
});
