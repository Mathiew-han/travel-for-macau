// 智能推荐中心页面
const recommendationApi = require('../../api/recommendation');
const imageUtils = require('../../utils/image');

Page({
  data: {
    loading: false,
    recommendations: [],
    allAttractions: [], // 存储所有景点用于预算筛选
    
    // 筛选条件
    filters: {
      budgetRange: 'all', // all/economy/standard/luxury/custom
      venueType: 'auto', // auto/indoor/outdoor
      categories: [],
      openNow: false,
      minPrice: null,
      maxPrice: null
    },
    
    // 当前预算方案信息
    currentBudgetInfo: null,
    
    // 预算范围配置
    budgetRanges: [
      { 
        key: 'all', 
        label: '全部', 
        min: 0, 
        max: Infinity,
        desc: '不限预算'
      },
      { 
        key: 'economy', 
        label: '经济', 
        min: 0, 
        max: 30,
        desc: 'MOP 0-30',
        color: '#10B981',
        features: ['免费景点为主', '性价比高']
      },
      { 
        key: 'standard', 
        label: '适中', 
        min: 30, 
        max: 80,
        desc: 'MOP 30-80',
        color: '#3B82F6',
        features: ['体验均衡', '品质之选']
      },
      { 
        key: 'luxury', 
        label: '高端', 
        min: 80, 
        max: Infinity,
        desc: 'MOP 80+',
        color: '#F59E0B',
        features: ['尊享体验', '深度游览']
      }
    ],
    
    // 选项配置
    venueOptions: [
      { label: '自动', value: 'auto', icon: '🔀' },
      { label: '室内', value: 'indoor', icon: '🏠' },
      { label: '户外', value: 'outdoor', icon: '🌳' }
    ],
    categoryOptions: [
      { label: '历史文化', value: '历史文化' },
      { label: '观光娱乐', value: '观光娱乐' },
      { label: '休闲购物', value: '休闲购物' },
      { label: '休闲度假', value: '休闲度假' },
      { label: '教育娱乐', value: '教育娱乐' },
      { label: '文化艺术', value: '文化艺术' },
      { label: '宗教文化', value: '宗教文化' },
      { label: '博物馆', value: '博物馆' },
      { label: '公园', value: '公园' }
    ],
    
    // 筛选面板显示状态
    showFilterPanel: false,
    showBudgetDetail: false,
    
    // 结果统计
    stats: {
      total: 0,
      indoor: 0,
      outdoor: 0,
      openNow: 0,
      economy: 0,
      standard: 0,
      luxury: 0
    },
    
  },

  onLoad() {
    this.updateCategoryOptions();
    this.loadRecommendations();
  },

  onShow() {
    // 页面显示时刷新
    this.loadRecommendations();
  },

  // 加载推荐
  async loadRecommendations() {
    if (this.data.loading) return;
    
    this.setData({ loading: true });
    
    try {
      // 获取多条件筛选推荐
      const { filters } = this.data;
      const params = {
        budget: filters.budgetRange === 'all' ? 'all' : 
                filters.budgetRange === 'economy' ? 'low' :
                filters.budgetRange === 'standard' ? 'medium' :
                filters.budgetRange === 'luxury' ? 'high' : 'all',
        venueType: filters.venueType,
        openNow: filters.openNow,
        limit: 50
      };
 // 获取用户位置（从本地存储读取）
 const userLocation = wx.getStorageSync('userLocation');
      // 加入经纬度参数
    if (userLocation && typeof userLocation.longitude === 'number' && typeof userLocation.latitude === 'number') {
        params.longitude = userLocation.longitude;
        params.latitude = userLocation.latitude;
      }
      
      // 添加分类筛选
      if (filters.categories.length > 0) {
        params.categories = filters.categories.join(',');
      }
      
      const list = await recommendationApi.getRecommendationsByConditions(params);
      
      // 处理图片
      let processed = imageUtils.processAttractionsImages(list || []);
      
      // 确保 tags 是数组格式
      processed = processed.map(item => {
        if (item.tags && typeof item.tags === 'string') {
          item.tags = item.tags.split(',').filter(t => t.trim());
        }
        if (!item.tags || !Array.isArray(item.tags)) {
          item.tags = [];
        }
        return item;
      });
      
      // 解析价格用于预算筛选
      const withParsedPrice = processed.map(item => {
        const priceInfo = this.parsePrice(item.admissionFee);
        return { ...item, parsedPrice: priceInfo.price, isFree: priceInfo.isFree };
      });
      
      // 如果选择了特定预算范围，进一步筛选
      let filtered = withParsedPrice;
      if (filters.budgetRange !== 'all') {
        const range = this.data.budgetRanges.find(r => r.key === filters.budgetRange);
        if (range) {
          filtered = withParsedPrice.filter(item => {
            if (item.isFree) return range.min === 0;
            if (item.parsedPrice === null) return true; // 价格未知的不过滤
            return item.parsedPrice >= range.min && item.parsedPrice <= range.max;
          });
        }
      }
      
      // 计算统计
      const stats = {
        total: filtered.length,
        indoor: filtered.filter(a => a.indoor === true).length,
        outdoor: filtered.filter(a => a.indoor === false).length,
        openNow: filtered.filter(a => a.isOpenNow === true).length,
        economy: filtered.filter(a => a.priceLevel === 'low' || a.isFree).length,
        standard: filtered.filter(a => a.priceLevel === 'medium').length,
        luxury: filtered.filter(a => a.priceLevel === 'high').length
      };
      
      this.setData({
        recommendations: filtered,
        allAttractions: withParsedPrice,
        stats,
        loading: false
      });
    } catch (error) {
      console.error('加载推荐失败:', error);
      wx.showToast({
        title: '加载失败',
        icon: 'none'
      });
      this.setData({ loading: false });
    }
  },

  // 解析价格
  parsePrice(admissionFee) {
    if (!admissionFee || admissionFee === '免费' || admissionFee === '未注明') {
      return { price: 0, isFree: admissionFee === '免费' };
    }
    
    // 提取数字
    const matches = admissionFee.match(/(\d+)/g);
    if (matches && matches.length > 0) {
      // 取最大的数字作为价格
      const prices = matches.map(Number);
      const maxPrice = Math.max(...prices);
      return { price: maxPrice, isFree: false };
    }
    
    return { price: null, isFree: false };
  },

  // 切换预算范围
  changeBudgetRange(e) {
    const value = e.currentTarget.dataset.value;
    const budgetInfo = this.data.budgetRanges.find(r => r.key === value);
    
    this.setData({
      'filters.budgetRange': value,
      currentBudgetInfo: value !== 'all' ? budgetInfo : null,
      showBudgetDetail: value !== 'all'
    }, () => {
      this.loadRecommendations();
    });
  },

  // 切换场地类型
  changeVenue(e) {
    const value = e.currentTarget.dataset.value;
    this.setData({
      'filters.venueType': value
    }, () => {
      this.loadRecommendations();
    });
  },

  // 切换开放时间筛选
  toggleOpenNow() {
    this.setData({
      'filters.openNow': !this.data.filters.openNow
    }, () => {
      this.loadRecommendations();
    });
  },

  // 显示/隐藏筛选面板
  toggleFilterPanel() {
    this.setData({
      showFilterPanel: !this.data.showFilterPanel
    });
  },

  // 切换预算详情
  toggleBudgetDetail() {
    this.setData({
      showBudgetDetail: !this.data.showBudgetDetail
    });
  },

  // 更新分类选项的选中状态
  updateCategoryOptions() {
    const selected = this.data.filters.categories || [];
    const categoryOptions = this.data.categoryOptions.map(opt => ({
      ...opt,
      checked: selected.includes(opt.value)
    }));
    this.setData({ categoryOptions });
  },

  // 选择分类
  toggleCategory(e) {
    const value = e.currentTarget.dataset.value;
    const categories = this.data.filters.categories || [];
    
    const index = categories.indexOf(value);
    let newCategories;
    if (index > -1) {
      newCategories = categories.filter(item => item !== value);
    } else {
      newCategories = [...categories, value];
    }
    
    this.setData({
      'filters.categories': newCategories
    }, () => {
      this.updateCategoryOptions();
    });
  },

  // 清除分类筛选
  clearCategories() {
    this.setData({
      'filters.categories': []
    }, () => {
      this.updateCategoryOptions();
    });
  },

  // 应用筛选
  applyFilters() {
    this.setData({ showFilterPanel: false });
    this.loadRecommendations();
  },

  // 重置所有筛选
  resetFilters() {
    this.setData({
      filters: {
        budgetRange: 'all',
        venueType: 'auto',
        categories: [],
        openNow: false,
        minPrice: null,
        maxPrice: null
      },
      showFilterPanel: false,
      showBudgetDetail: false
    }, () => {
      this.updateCategoryOptions();
      this.loadRecommendations();
    });
  },

  // 跳转到景点详情
  goToDetail(e) {
    const id = e.currentTarget.dataset.id;
    wx.navigateTo({
      url: `/pages/attraction-detail/attraction-detail?id=${id}`
    });
  },

  // 跳转到兴趣调查
  goToInterestSurvey() {
    wx.navigateTo({
      url: '/pages/interest-survey/interest-survey'
    });
  },

  // 下拉刷新
  onPullDownRefresh() {
    this.loadRecommendations().then(() => {
      wx.stopPullDownRefresh();
    });
  },

  // 获取价格标签
  getPriceLabel(level) {
    const map = {
      low: '经济',
      medium: '适中',
      high: '高端',
      unknown: '',
      '': ''
    };
    return map[level] || '';
  },

  // 获取预算范围描述
  getBudgetDesc(key) {
    const range = this.data.budgetRanges.find(r => r.key === key);
    return range ? range.desc : '';
  }
});
