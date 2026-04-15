// pages/api-test/api-test.js
const userApi = require('../../api/user')
const weatherApi = require('../../api/weather')
const attractionApi = require('../../api/attraction')
const favoriteApi = require('../../api/favorite')

Page({
  data: {
    testResults: [],
    testCount: 0,
    passCount: 0,
    failCount: 0
  },

  onLoad() {
    this.addLog('API 测试工具已加载', 'info')
  },

  // 添加日志
  addLog(message, type = 'info') {
    const timestamp = new Date().toLocaleTimeString()
    const results = this.data.testResults
    results.push({
      id: Date.now(),
      timestamp,
      message,
      type,
      success: type === 'success'
    })
    this.setData({
      testResults: results,
      testCount: results.length,
      passCount: results.filter(r => r.success).length,
      failCount: results.filter(r => !r.success && r.type === 'error').length
    })
  },

  // 清空日志
  clearLogs() {
    this.setData({
      testResults: [],
      testCount: 0,
      passCount: 0,
      failCount: 0
    })
    this.addLog('日志已清空', 'info')
  },

  // 测试天气接口
  async testWeather() {
    this.addLog('开始测试天气接口...', 'info')
    try {
      const weather = await weatherApi.getWeather()
      this.addLog(`天气接口成功: ${weather.temperature}°C ${weather.weather_condition}`, 'success')
    } catch (error) {
      this.addLog(`天气接口失败: ${error.message}`, 'error')
    }
  },

  // 测试景点列表接口
  async testAttractions() {
    this.addLog('开始测试景点列表接口...', 'info')
    try {
      const attractions = await attractionApi.getPopularAttractions({ limit: 5 })
      this.addLog(`景点列表成功: 获取到 ${attractions.length} 个景点`, 'success')
    } catch (error) {
      this.addLog(`景点列表失败: ${error.message}`, 'error')
    }
  },

  // 测试景点详情接口
  async testAttractionDetail() {
    this.addLog('开始测试景点详情接口...', 'info')
    try {
      // 先获取一个景点ID
      const attractions = await attractionApi.getPopularAttractions({ limit: 1 })
      if (attractions.length > 0) {
        const detail = await attractionApi.getAttractionDetail(attractions[0].id)
        this.addLog(`景点详情成功: ${detail.name}`, 'success')
      } else {
        this.addLog('景点详情失败: 没有可用的景点ID', 'error')
      }
    } catch (error) {
      this.addLog(`景点详情失败: ${error.message}`, 'error')
    }
  },

  // 测试登录接口
  async testLogin() {
    this.addLog('开始测试登录接口...', 'info')
    try {
      // 使用测试账号登录
      const result = await userApi.login({
        username: 'test',
        password: '123456'
      })
      this.addLog(`登录成功: ${result.nickname}`, 'success')
    } catch (error) {
      this.addLog(`登录失败: ${error.message}`, 'error')
    }
  },

  // 测试注册接口
  async testRegister() {
    this.addLog('开始测试注册接口...', 'info')
    try {
      const timestamp = Date.now()
      const result = await userApi.register({
        username: `test_${timestamp}`,
        password: '123456',
        nickname: `测试用户_${timestamp}`
      })
      this.addLog(`注册成功: ${result.nickname}`, 'success')
    } catch (error) {
      this.addLog(`注册失败: ${error.message}`, 'error')
    }
  },

  // 测试获取用户信息接口
  async testGetUserInfo() {
    this.addLog('开始测试获取用户信息接口...', 'info')
    try {
      const userInfo = await userApi.getUserInfo()
      this.addLog(`获取用户信息成功: ${userInfo.nickname || '未登录'}`, 'success')
    } catch (error) {
      this.addLog(`获取用户信息失败: ${error.message}`, 'error')
    }
  },

  // 测试收藏列表接口
  async testFavorites() {
    this.addLog('开始测试收藏列表接口...', 'info')
    try {
      const favorites = await favoriteApi.getFavorites({
        page: 1,
        page_size: 10
      })
      this.addLog(`收藏列表成功: 获取到 ${favorites.list ? favorites.list.length : 0} 条收藏`, 'success')
    } catch (error) {
      this.addLog(`收藏列表失败: ${error.message}`, 'error')
    }
  },

  // 测试添加收藏接口
  async testAddFavorite() {
    this.addLog('开始测试添加收藏接口...', 'info')
    try {
      // 先获取一个景点ID
      const attractions = await attractionApi.getPopularAttractions({ limit: 1 })
      if (attractions.length > 0) {
        await favoriteApi.addFavorite({
          attractionId: attractions[0].id
        })
        this.addLog(`添加收藏成功: ${attractions[0].name}`, 'success')
      } else {
        this.addLog('添加收藏失败: 没有可用的景点ID', 'error')
      }
    } catch (error) {
      this.addLog(`添加收藏失败: ${error.message}`, 'error')
    }
  },

  // 运行所有测试
  async runAllTests() {
    this.clearLogs()
    this.addLog('开始运行所有测试...', 'info')
    
    await this.testWeather()
    await new Promise(resolve => setTimeout(resolve, 500))
    
    await this.testAttractions()
    await new Promise(resolve => setTimeout(resolve, 500))
    
    await this.testAttractionDetail()
    await new Promise(resolve => setTimeout(resolve, 500))
    
    await this.testLogin()
    await new Promise(resolve => setTimeout(resolve, 500))
    
    await this.testGetUserInfo()
    await new Promise(resolve => setTimeout(resolve, 500))
    
    await this.testFavorites()
    await new Promise(resolve => setTimeout(resolve, 500))
    
    await this.testAddFavorite()
    
    this.addLog('所有测试完成', 'info')
  }
})