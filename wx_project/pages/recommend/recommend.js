// 推荐页面逻辑
const recommendationApi = require('../../api/recommendation');
const weatherApi = require('../../api/weather');
const imageUtils = require('../../utils/image');

Page({
  data: {
    contextualList: [],
    personalizedList: [],
    weatherList: [],
    popularList: [],
    newList: [],
    weatherInfo: null,
    timeRange: 'week',
    budgetFilter: 'auto',
    budgetOptions: [
      { label: '自动', value: 'auto' },
      { label: '经济', value: 'low' },
      { label: '适中', value: 'medium' },
      { label: '高端', value: 'high' }
    ],
    loading: false
  },

  onLoad() {
    this.loadAllRecommendations();
  },

  onShow() {
    // 每次显示页面时刷新推荐
    this.loadAllRecommendations();
  },

  // 加载所有推荐数据
  async loadAllRecommendations() {
    this.setData({ loading: true });
    
    try {
      await Promise.all([
        this.loadContextualRecommendations(),
        this.loadPersonalizedRecommendations(),
        this.loadWeatherRecommendations(),
        this.loadPopularRecommendations(),
        this.loadNewRecommendations()
      ]);
    } catch (error) {
      console.error('加载推荐失败:', error);
      wx.showToast({
        title: '加载失败',
        icon: 'none'
      });
    } finally {
      this.setData({ loading: false });
    }
  },

  // 加载情景化推荐
  async loadContextualRecommendations() {
    try {
      const params = {
        limit: 8,
        city: '澳门'
      };
      if (this.data.budgetFilter && this.data.budgetFilter !== 'auto') {
        params.budget = this.data.budgetFilter;
      }
      const list = await recommendationApi.getContextualRecommendations(params);
      this.setData({
        contextualList: this.normalizeAttractions(list)
      });
    } catch (error) {
      console.error('加载情景化推荐失败:', error);
    }
  },

  // 加载个性化推荐
  async loadPersonalizedRecommendations() {
    try {
      const list = await recommendationApi.getPersonalizedRecommendations({ limit: 10 });
      this.setData({
        personalizedList: this.normalizeAttractions(list)
      });
    } catch (error) {
      console.error('加载个性化推荐失败:', error);
    }
  },

  // 加载天气推荐
  async loadWeatherRecommendations() {
    try {
      // 先获取天气信息
      const weather = await weatherApi.getCurrentWeather({ city: '澳门' });
      const condition = weather.weatherCondition || weather.condition || '晴天';
      this.setData({
        weatherInfo: {
          condition,
          temperature: weather.temperature || 25,
          advice: this.getWeatherAdvice(condition)
        }
      });

      // 获取天气推荐景点
      const list = await recommendationApi.getWeatherBasedRecommendations({
        city: '澳门',
        limit: 6
      });
      this.setData({
        weatherList: this.normalizeAttractions(list)
      });
    } catch (error) {
      console.error('加载天气推荐失败:', error);
    }
  },

  // 加载热门推荐
  async loadPopularRecommendations() {
    try {
      const list = await recommendationApi.getPopularRecommendations({
        limit: 10,
        timeRange: this.data.timeRange
      });
      this.setData({
        popularList: this.normalizeAttractions(list)
      });
    } catch (error) {
      console.error('加载热门推荐失败:', error);
    }
  },

  // 加载最新推荐
  async loadNewRecommendations() {
    try {
      const list = await recommendationApi.getNewRecommendations({ limit: 6 });
      this.setData({
        newList: this.normalizeAttractions(list)
      });
    } catch (error) {
      console.error('加载最新推荐失败:', error);
    }
  },

  // 切换时间范围
  changeTimeRange(e) {
    const range = e.currentTarget.dataset.range;
    this.setData({ timeRange: range });
    this.loadPopularRecommendations();
  },

  changeBudgetFilter(e) {
    const value = e.currentTarget.dataset.value;
    this.setData({ budgetFilter: value });
    this.loadContextualRecommendations();
  },

  // 查看更多
  viewMore(e) {
    const type = e.currentTarget.dataset.type;
    wx.navigateTo({
      url: `/pages/recommend-history/recommend-history?type=${type}`
    });
  },

  // 跳转到景点详情
  goToDetail(e) {
    const id = e.currentTarget.dataset.id;
    
    // 提交推荐反馈
    this.submitFeedback(id, 'view');
    
    wx.navigateTo({
      url: `/pages/attraction-detail/attraction-detail?id=${id}`
    });
  },

  // 提交推荐反馈
  async submitFeedback(attractionId, feedbackType) {
    try {
      const userId = wx.getStorageSync('userId');
      if (!userId) return;

      await recommendationApi.submitFeedback({
        userId,
        attractionId,
        feedbackType
      });
    } catch (error) {
      console.error('提交反馈失败:', error);
    }
  },

  normalizeAttractions(list) {
    const processed = imageUtils.processAttractionsImages(list || []);
    return processed.map(item => ({
      ...item,
      recommendationReasons: Array.isArray(item.recommendationReasons)
        ? item.recommendationReasons.slice(0, 3)
        : [],
      priceLevelLabel: this.getPriceLevelLabel(item.priceLevel),
      openStatusLabel: this.getOpenStatusLabel(item.isOpenNow)
    }));
  },

  getPriceLevelLabel(level) {
    const map = {
      low: '经济',
      medium: '适中',
      high: '高端',
      unknown: '未知'
    };
    return map[level] || '';
  },

  getOpenStatusLabel(isOpenNow) {
    if (isOpenNow === true) return '营业中';
    if (isOpenNow === false) return '已闭馆';
    return '开放情况未知';
  },

  // 获取天气建议
  getWeatherAdvice(condition) {
    const adviceMap = {
      '晴': '适合户外游览',
      '晴天': '适合户外游览',
      '多云': '适合各类活动',
      '阴': '适合室内参观',
      '阴天': '适合室内参观',
      '小雨': '建议室内活动',
      '中雨': '推荐室内景点',
      '大雨': '建议室内游览',
      '雷阵雨': '建议室内活动'
    };
    return adviceMap[condition] || '适合游览';
  },

  // 下拉刷新
  onPullDownRefresh() {
    this.loadAllRecommendations().then(() => {
      wx.stopPullDownRefresh();
    });
  }
});
