const amapFile = require('../../libs/amap-wx.130.js');
const attractionApi = require('../../api/attraction.js');

const toNumber = (value, fallback = null) => {
  const num = Number(value);
  return Number.isFinite(num) ? num : fallback;
};

Page({
  data: {
    mapConfig: {
      longitude: 113.5439,
      latitude: 22.1987,
      scale: 14,
      markers: [],
      polyline: []
    },
    startPoint: null,
    endPoints: [],
    availableLocations: [],
    showLocationSelector: false,
    selectingPoint: null,
    loading: false,
    mapSelectMode: false,
    distance: '',
    duration: '',
    startPointSource: 'user',
    selectedEndIds: []
  },

  onLoad() {
    this.loadLocations();
    this.loadStoredLocation();
    this.loadSelectedAttraction();
  },

  /**
   * 加载从景点详情页选择的景点
   */
  loadSelectedAttraction() {
    const selectedAttraction = wx.getStorageSync('selectedAttractionForRoute');
    if (selectedAttraction && selectedAttraction.id) {
      // 检查是否已存在
      const exists = this.data.endPoints.some(item => item.id === selectedAttraction.id);
      if (!exists) {
        const endPoint = {
          id: selectedAttraction.id,
          name: selectedAttraction.name,
          longitude: selectedAttraction.longitude,
          latitude: selectedAttraction.latitude,
          address: selectedAttraction.address
        };
        
        this.setData({
          endPoints: [...this.data.endPoints, endPoint],
          selectedEndIds: [...this.data.selectedEndIds, selectedAttraction.id]
        }, () => {
          this.updateAvailableSelection();
          this.updateMarkers();
          wx.showToast({
            title: `已添加终点：${selectedAttraction.name}`,
            icon: 'none',
            duration: 2000
          });
        });
      }
      // 清除存储，避免重复添加
      wx.removeStorageSync('selectedAttractionForRoute');
    }
  },

  onShow() {
    if (this.data.startPointSource === 'user') {
      this.loadStoredLocation();
    }
  },

  /**
   * 使用主页选择的位置或默认位置
   */
  loadStoredLocation() {
    const stored = wx.getStorageSync('userLocation');
    const longitude = toNumber(stored && stored.longitude, 113.5439);
    const latitude = toNumber(stored && stored.latitude, 22.1987);
    const name = (stored && stored.name) || '澳门中心';

    this.setData({
      'mapConfig.longitude': longitude,
      'mapConfig.latitude': latitude,
      startPoint: {
        name: name,
        longitude: longitude,
        latitude: latitude
      },
      startPointSource: 'user'
    });
    this.updateMarkers();
  },

  /**
   * 加载景点列表
   */
  async loadLocations() {
    try {
      const result = await attractionApi.getAttractions();
      
      const list = Array.isArray(result) ? result : (result && result.list) || [];
      if (list.length > 0) {
        const locations = list.map(item => ({
          id: item.id,
          name: item.name,
          longitude: item.longitude,
          latitude: item.latitude,
          address: item.address,
          selected: false
        }));

        this.setData({
          availableLocations: locations
        });
        this.updateAvailableSelection();
      }
    } catch (error) {
      console.error('加载景点失败:', error);
    }
  },

  updateAvailableSelection() {
    const selectedSet = new Set((this.data.selectedEndIds || []).map(id => String(id)));
    const next = (this.data.availableLocations || []).map(item => ({
      ...item,
      selected: item.id !== undefined && selectedSet.has(String(item.id))
    }));
    this.setData({ availableLocations: next });
  },

  /**
   * 地图点击事件 - 选择起点或终点
   */
  onMapTap(e) {
    if (!this.data.mapSelectMode) return;

    const { longitude, latitude } = e.detail;
    const pointType = this.data.selectingPoint;

    const location = {
      name: '地图选择的位置',
      longitude: longitude,
      latitude: latitude
    };

    if (pointType === 'start') {
      this.setData({
        startPoint: location,
        startPointSource: 'custom',
        mapSelectMode: false,
        selectingPoint: null,
        'mapConfig.polyline': [],
        distance: '',
        duration: ''
      });
    } else if (pointType === 'end') {
      this.setData({
        endPoints: [...this.data.endPoints, location],
        selectedEndIds: this.data.selectedEndIds,
        mapSelectMode: false,
        selectingPoint: null,
        'mapConfig.polyline': [],
        distance: '',
        duration: ''
      });
    }

    this.updateMarkers();
  },

  /**
   * 显示位置选择器
   */
  showLocationSelector(e) {
    const pointType = e.currentTarget.dataset.type;
    this.setData({
      selectingPoint: pointType,
      showLocationSelector: true,
      mapSelectMode: false
    });
  },

  /**
   * 从地图选择位置
   */
  selectFromMap(e) {
    const pointType = e.currentTarget.dataset.type;
    this.setData({
      selectingPoint: pointType,
      mapSelectMode: true,
      showLocationSelector: false
    });
    
    wx.showToast({
      title: `点击地图选择${pointType === 'start' ? '起点' : '终点'}`,
      icon: 'none',
      duration: 2000
    });
  },

  /**
   * 关闭位置选择器
   */
  closeLocationSelector() {
    this.setData({
      showLocationSelector: false,
      selectingPoint: null
    });
  },

  /**
   * 选择位置
   */
  selectLocation(e) {
    const location = e.currentTarget.dataset.location;
    const pointType = this.data.selectingPoint;

    if (pointType === 'start') {
      this.setData({
        startPoint: location,
        startPointSource: 'custom',
        showLocationSelector: false,
        selectingPoint: null,
        'mapConfig.polyline': [],
        distance: '',
        duration: ''
      });
    } else if (pointType === 'end') {
      const hasId = location && location.id !== undefined;
      const exists = hasId && this.data.endPoints.some(item => item.id === location.id);
      const next = exists
        ? this.data.endPoints.filter(item => item.id !== location.id)
        : [...this.data.endPoints, location];
      const nextIds = hasId
        ? (exists ? this.data.selectedEndIds.filter(id => id !== location.id) : [...this.data.selectedEndIds, location.id])
        : this.data.selectedEndIds;
      this.setData({
        endPoints: next,
        selectedEndIds: nextIds,
        showLocationSelector: false,
        selectingPoint: null,
        'mapConfig.polyline': [],
        distance: '',
        duration: ''
      });
      this.updateAvailableSelection();
    }

    this.updateMarkers();
  },

  removeEndPoint(e) {
    const index = e.currentTarget.dataset.index;
    const removed = this.data.endPoints[index];
    const next = this.data.endPoints.filter((_, i) => i !== index);
    const nextIds = removed && removed.id !== undefined
      ? this.data.selectedEndIds.filter(id => id !== removed.id)
      : this.data.selectedEndIds;
    this.setData({
      endPoints: next,
      selectedEndIds: nextIds,
      'mapConfig.polyline': [],
      distance: '',
      duration: ''
    });
    this.updateAvailableSelection();
    this.updateMarkers();
  },

  /**
   * 规划步行路线
   */
  planWalkingRoute() {
    if (!this.data.startPoint) {
      wx.showToast({
        title: '请选择起点',
        icon: 'none'
      });
      return;
    }

    if (!this.data.endPoints || this.data.endPoints.length === 0) {
      wx.showToast({
        title: '请选择终点',
        icon: 'none'
      });
      return;
    }

    this.setData({ loading: true });

    const myAmapFun = new amapFile.AMapWX({
      key: '2f28e2a27dd14749e7e020c69cfb1320'
    });

    const points = [this.data.startPoint, ...this.data.endPoints];
    const segments = [];
    for (let i = 0; i < points.length - 1; i++) {
      segments.push({
        origin: `${points[i].longitude},${points[i].latitude}`,
        destination: `${points[i + 1].longitude},${points[i + 1].latitude}`
      });
    }

    let totalDistance = 0;
    let totalDuration = 0;
    const allPoints = [];

    const runSegment = (index) => {
      if (index >= segments.length) {
        this.setData({
          'mapConfig.polyline': [{
            points: allPoints,
            color: '#0091ff',
            width: 6
          }],
          distance: totalDistance > 0 ? (totalDistance / 1000).toFixed(2) + 'km' : '',
          duration: totalDuration > 0 ? Math.round(totalDuration / 60) + '分钟' : ''
        });
        this.updateMarkers();
        this.setData({ loading: false });
        return;
      }

      const seg = segments[index];
      myAmapFun.getWalkingRoute({
        origin: seg.origin,
        destination: seg.destination,
        success: (data) => {
          if (data.paths && data.paths[0]) {
            const path = data.paths[0];
            if (path.distance) totalDistance += Number(path.distance);
            if (path.duration) totalDuration += Number(path.duration);
            if (path.steps) {
              path.steps.forEach(step => {
                const poLen = step.polyline.split(';');
                poLen.forEach(pair => {
                  const [lng, lat] = pair.split(',');
                  allPoints.push({
                    longitude: parseFloat(lng),
                    latitude: parseFloat(lat)
                  });
                });
              });
            }
          }
          runSegment(index + 1);
        },
        fail: (info) => {
          console.error('路线规划失败:', info);
          this.setData({ loading: false });
          wx.showToast({
            title: '路线规划失败',
            icon: 'none'
          });
        }
      });
    };

    runSegment(0);
  },

  /**
   * 更新地图标记
   */
  updateMarkers() {
    const markers = [];

    if (this.data.startPoint) {
      markers.push({
        id: 1,
        longitude: this.data.startPoint.longitude,
        latitude: this.data.startPoint.latitude,
        title: this.data.startPoint.name,
        iconPath: '/assets/icon_png/user.png',
        width: 30,
        height: 30,
        callout: {
          content: '起点: ' + this.data.startPoint.name,
          color: '#ffffff',
          fontSize: 12,
          borderRadius: 4,
          bgColor: '#0EA5E9',
          padding: 5,
          display: 'ALWAYS'
        }
      });
    }

    if (this.data.endPoints && this.data.endPoints.length > 0) {
      this.data.endPoints.forEach((item, index) => {
        markers.push({
          id: 100 + index,
          longitude: item.longitude,
          latitude: item.latitude,
          title: item.name,
          iconPath: '/assets/icon_png/user.png',
          width: 30,
          height: 30,
          callout: {
            content: `终点${index + 1}: ${item.name}`,
            color: '#ffffff',
            fontSize: 12,
            borderRadius: 4,
            bgColor: '#10b981',
            padding: 5,
            display: 'ALWAYS'
          }
        });
      });
    }

    this.setData({
      'mapConfig.markers': markers
    });
  },

  /**
   * 清空选择
   */
  clearSelection() {
    this.setData({
      startPoint: null,
      startPointSource: 'user',
      endPoints: [],
      selectedEndIds: [],
      'mapConfig.polyline': [],
      distance: '',
      duration: '',
      'mapConfig.markers': [],
      mapSelectMode: false
    });
    this.updateAvailableSelection();
  }
});
