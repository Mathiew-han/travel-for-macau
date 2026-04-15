const api = require('../../api/weather.js');
const attractionApi = require('../../api/attraction.js');
const imageUtils = require('../../utils/image.js');
const amapFile = require('../../libs/amap-wx.130.js');

const AMAP_KEY = '2f28e2a27dd14749e7e020c69cfb1320';

const toNumber = (value, fallback = null) => {
  const num = Number(value);
  return Number.isFinite(num) ? num : fallback;
};

const formatCoord = (value) => {
  const num = toNumber(value, null);
  return num === null ? '' : num.toFixed(3);
};

Page({
  data: {
    weather: null,
    advice: '',
    isGoodForOutdoor: true,
    popularAttractions: [],
    loading: true,
    userLocation: null,
    showLocationPicker: false,
    mapSelectMode: false,
    locationOptions: [
      { name: '中心区', value: 'center', longitude: 113.543, latitude: 22.199, displayLongitude: '113.543', displayLatitude: '22.199' },
      { name: '北区', value: 'north', longitude: 113.545, latitude: 22.210, displayLongitude: '113.545', displayLatitude: '22.210' },
      { name: '南区', value: 'south', longitude: 113.540, latitude: 22.180, displayLongitude: '113.540', displayLatitude: '22.180' },
      { name: '东区', value: 'east', longitude: 113.570, latitude: 22.195, displayLongitude: '113.570', displayLatitude: '22.195' },
      { name: '西区', value: 'west', longitude: 113.520, latitude: 22.195, displayLongitude: '113.520', displayLatitude: '22.195' }
    ],
    selectedLocationIndex: 0,
    mapConfig: {
      longitude: 113.543,
      latitude: 22.199,
      scale: 14,
      markers: []
    },
    mapCenter: {
      longitude: 113.543,
      latitude: 22.199
    },
    mapCenterName: '澳门中心',
    mapCenterDesc: ''
  },

  onLoad() {
    this.init();
  },

  onShow() {
    // 每次显示页面时刷新数据
    this.loadWeather();
    this.loadPopularAttractions();
  },

  // 初始化
  async init() {
    wx.setNavigationBarTitle({
      title: '澳门旅游推荐'
    });
    
    // 使用本地存储或默认位置
    this.loadStoredLocation();
    
    await this.loadWeather();
    await this.loadPopularAttractions();
  },

  // 读取本地位置或使用默认位置
  loadStoredLocation() {
    const stored = wx.getStorageSync('userLocation');
    if (stored && toNumber(stored.longitude, null) !== null && toNumber(stored.latitude, null) !== null) {
      const longitude = toNumber(stored.longitude, 113.543);
      const latitude = toNumber(stored.latitude, 22.199);
      const userLocation = {
        longitude: longitude,
        latitude: latitude,
        name: stored.name || '当前位置',
        displayLongitude: stored.displayLongitude || formatCoord(longitude),
        displayLatitude: stored.displayLatitude || formatCoord(latitude)
      };
      this.setData({
        userLocation: userLocation,
        'mapConfig.longitude': longitude,
        'mapConfig.latitude': latitude,
        'mapCenter.longitude': longitude,
        'mapCenter.latitude': latitude,
        mapCenterName: userLocation.name || '当前位置',
        mapCenterDesc: `${formatCoord(longitude)}, ${formatCoord(latitude)}`
      });
      return;
    }

    const defaultLocation = {
      longitude: 113.543,
      latitude: 22.199,
      name: '澳门中心',
      displayLongitude: '113.543',
      displayLatitude: '22.199'
    };
    this.setData({
      userLocation: defaultLocation,
      'mapConfig.longitude': defaultLocation.longitude,
      'mapConfig.latitude': defaultLocation.latitude,
      'mapCenter.longitude': defaultLocation.longitude,
      'mapCenter.latitude': defaultLocation.latitude,
      mapCenterName: defaultLocation.name,
      mapCenterDesc: `${defaultLocation.displayLongitude}, ${defaultLocation.displayLatitude}`
    });
    wx.setStorageSync('userLocation', defaultLocation);
  },

  // 获取用户位置
  getUserLocation() {
    wx.getLocation({
      type: 'gcj02',
      success: (res) => {
        const longitude = toNumber(res.longitude, 113.543);
        const latitude = toNumber(res.latitude, 22.199);
        const userLocation = {
          longitude: longitude,
          latitude: latitude,
          name: '当前位置',
          displayLongitude: formatCoord(longitude),
          displayLatitude: formatCoord(latitude)
        };
        this.setData({
          userLocation: userLocation,
          'mapConfig.longitude': longitude,
          'mapConfig.latitude': latitude
        });
        // 保存到本地存储
        wx.setStorageSync('userLocation', userLocation);
      },
      fail: (err) => {
        console.log('获取位置失败，使用默认位置', err);
        // 使用默认位置（澳门中心）
        const defaultLocation = {
          longitude: 113.543,
          latitude: 22.199,
          name: '澳门中心',
          displayLongitude: '113.543',
          displayLatitude: '22.199'
        };
        this.setData({ 
          userLocation: defaultLocation,
          'mapConfig.longitude': defaultLocation.longitude,
          'mapConfig.latitude': defaultLocation.latitude
        });
        wx.setStorageSync('userLocation', defaultLocation);
      }
    });
  },

  // 显示位置选择器
  showLocationPicker() {
    this.setData({ showLocationPicker: true });
  },

  // 关闭位置选择器
  closeLocationPicker() {
    this.setData({ showLocationPicker: false, mapSelectMode: false });
  },

  // 显示地图选点
  showMapSelect() {
    const mapContext = wx.createMapContext('location-map', this);
    this.mapContext = mapContext;

    this.setData({ 
      mapSelectMode: true,
      showLocationPicker: false
    });
    wx.showToast({
      title: '点击地图选择位置',
      icon: 'none',
      duration: 2000
    });
    this.refreshCenterLocation();
  },

  // 地图移动结束时更新中心点
  onMapRegionChange(e) {
    if (!this.data.mapSelectMode || !e || e.type !== 'end') return;
    this.refreshCenterLocation();
  },

  refreshCenterLocation() {
    if (!this.mapContext) return;
    this.mapContext.getCenterLocation({
      success: (res) => {
        const longitude = toNumber(res.longitude, null);
        const latitude = toNumber(res.latitude, null);
        if (longitude === null || latitude === null) return;
        this.setData({
          'mapCenter.longitude': longitude,
          'mapCenter.latitude': latitude,
          mapCenterDesc: `${formatCoord(longitude)}, ${formatCoord(latitude)}`
        });
        this.reverseGeocode(longitude, latitude);
      }
    });
  },

  reverseGeocode(longitude, latitude) {
    const amap = new amapFile.AMapWX({ key: AMAP_KEY });
    amap.getRegeo({
      location: `${longitude},${latitude}`,
      success: (data) => {
        const item = data && data[0];
        const name = item && (item.name || item.desc);
        if (name) {
          this.setData({ mapCenterName: name });
        }
      },
      fail: () => {
        // 失败时保留坐标展示
      }
    });
  },

  // 确认选择中心点
  confirmMapCenter() {
    const longitude = toNumber(this.data.mapCenter.longitude, null);
    const latitude = toNumber(this.data.mapCenter.latitude, null);
    if (longitude === null || latitude === null) {
      wx.showToast({ title: '未获取到坐标', icon: 'none' });
      return;
    }
    const userLocation = {
      longitude: longitude,
      latitude: latitude,
      name: this.data.mapCenterName || '自定义位置',
      displayLongitude: formatCoord(longitude),
      displayLatitude: formatCoord(latitude)
    };
    this.setData({
      userLocation: userLocation,
      mapSelectMode: false,
      'mapConfig.longitude': longitude,
      'mapConfig.latitude': latitude
    });
    wx.setStorageSync('userLocation', userLocation);
    wx.showToast({ title: '位置已保存', icon: 'success' });
  },

  // 选择预设位置
  selectLocation(e) {
    const index = e.currentTarget.dataset.index;
    const location = this.data.locationOptions[index];
    const longitude = toNumber(location.longitude, 113.543);
    const latitude = toNumber(location.latitude, 22.199);
    
    this.setData({
      userLocation: {
        longitude: longitude,
        latitude: latitude,
        name: location.name,
        displayLongitude: location.displayLongitude || formatCoord(longitude),
        displayLatitude: location.displayLatitude || formatCoord(latitude)
      },
      selectedLocationIndex: index,
      showLocationPicker: false,
      'mapConfig.longitude': longitude,
      'mapConfig.latitude': latitude
    });
    
    // 保存到本地存储
    wx.setStorageSync('userLocation', this.data.userLocation);
    
    wx.showToast({
      title: `已选择${location.name}`,
      icon: 'success'
    });
  },

  // 使用当前位置
  useCurrentLocation() {
    this.loadStoredLocation();
    this.setData({ showLocationPicker: false });
    wx.showToast({
      title: '已使用默认位置',
      icon: 'success'
    });
  },

  // 加载天气信息
  async loadWeather() {
    try {
      const result = await api.getWeatherRecommendations({ limit: 6 });

      if (result && result.weather) {
        this.setData({
          weather: result.weather,
          advice: result.advice || '',
          isGoodForOutdoor: result.isGoodForOutdoor !== false
        });
      }
    } catch (error) {
      console.error('加载天气信息失败:', error);
      wx.showToast({
        title: '加载天气失败',
        icon: 'none'
      });
    }
  },

  // 加载热门景点
  async loadPopularAttractions() {
    try {
      const attractions = await attractionApi.getPopularAttractions({ limit: 6 });
      
      // 使用图片处理工具处理图片
      const processedAttractions = imageUtils.processAttractionsImages(attractions);

      this.setData({
        popularAttractions: processedAttractions,
        loading: false
      });
    } catch (error) {
      console.error('加载热门景点失败:', error);
      this.setData({
        loading: false
      });
      wx.showToast({
        title: '加载景点失败',
        icon: 'none'
      });
    }
  },

  // 跳转到景点详情
  goToDetail(e) {
    const id = e.currentTarget.dataset.id;
    wx.navigateTo({
      url: `/pages/attraction-detail/attraction-detail?id=${id}`
    });
  },

  // 跳转到景点列表
  goToAttractions() {
    wx.switchTab({
      url: '/pages/attractions/attractions'
    });
  },

  // 跳转到天气详情
  goToWeather() {
    wx.switchTab({
      url: '/pages/weather/weather'
    });
  },

  // 跳转到路线规划
  goToRoutePlan() {
    wx.navigateTo({
      url: '/pages/route-plan/route-plan'
    });
  },

  // 跳转到智能推荐
  goToSmartRecommend() {
    wx.navigateTo({
      url: '/pages/smart-recommend/smart-recommend'
    });
  },

  // 跳转到兴趣调查
  goToInterestSurvey() {
    wx.navigateTo({
      url: '/pages/interest-survey/interest-survey'
    });
  },

  // 跳转到推荐页面
  goToRecommend() {
    wx.switchTab({
      url: '/pages/recommend/recommend'
    });
  },

  // 获取天气图标
  getWeatherIcon(condition) {
    if (!condition) return '☀️';
    
    if (condition.includes('晴')) return '☀️';
    if (condition.includes('多云')) return '⛅';
    if (condition.includes('阴')) return '☁️';
    if (condition.includes('小雨')) return '🌦️';
    if (condition.includes('中雨')) return '🌧️';
    if (condition.includes('大雨') || condition.includes('暴雨')) return '⛈️';
    if (condition.includes('雷')) return '⚡';
    if (condition.includes('雪')) return '❄️';
    if (condition.includes('雾')) return '🌫️';
    return '☀️';
  }
});
