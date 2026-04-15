const weatherAPI = require('../../api/weather')
const attractionAPI = require('../../api/attraction')
const imageUtils = require('../../utils/image')

Page({
  data: {
    weather: null,
    forecast: [],
    recommendedAttractions: [],
    loading: true
  },

  onLoad() {
    this.loadWeatherData()
  },

  onShow() {
    // 每次显示页面刷新天气
    this.loadWeatherData()
  },

  onPullDownRefresh() {
    this.loadWeatherData().then(() => {
      wx.stopPullDownRefresh()
    })
  },

  async loadWeatherData() {
    this.setData({ loading: true })

    try {
      // 加载天气信息和推荐景点
      const weatherData = await weatherAPI.getWeatherRecommendations({ limit: 6 })
      console.log('天气推荐数据:', weatherData)
      
      // 加载天气预报
      const forecastData = await weatherAPI.getForecast()
      console.log('天气预报数据:', forecastData)

      // 提取天气信息
      const weather = weatherData.weather || {}
      let recommendations = weatherData.recommendations || []

      // 使用图片处理工具处理图片
      recommendations = imageUtils.processAttractionsImages(recommendations)

      // 计算天气图标
      const weatherIcon = this.getWeatherIcon(weather.weatherCondition)

      this.setData({
        weather: weather,
        weatherIcon: weatherIcon,
        forecast: forecastData || [],
        recommendedAttractions: recommendations,
        loading: false
      })

      console.log('设置的数据:', {
        weather,
        weatherIcon,
        forecast: forecastData,
        recommendedAttractions: recommendations
      })
    } catch (error) {
      console.error('加载天气数据失败:', error)
      wx.showToast({
        title: '加载失败',
        icon: 'none'
      })
      this.setData({ loading: false })
    }
  },

  getWeatherIcon(condition) {
    if (!condition) return '☀️'

    if (condition.includes('晴')) return '☀️'
    if (condition.includes('多云')) return '⛅'
    if (condition.includes('阴')) return '☁️'
    if (condition.includes('小雨')) return '🌦️'
    if (condition.includes('中雨')) return '🌧️'
    if (condition.includes('大雨') || condition.includes('暴雨')) return '⛈️'
    if (condition.includes('雷')) return '⚡'
    if (condition.includes('雪')) return '❄️'
    if (condition.includes('雾')) return '🌫️'
    return '☀️'
  },

  goToAttractionDetail(e) {
    const id = e.currentTarget.dataset.id
    wx.navigateTo({
      url: `/pages/attraction-detail/attraction-detail?id=${id}`
    })
  },

  goToAttractions() {
    wx.switchTab({
      url: '/pages/attractions/attractions'
    })
  }
})