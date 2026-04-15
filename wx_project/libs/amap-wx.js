/**
 * 高德地图微信小程序SDK
 * 简化版本 - 用于路线规划和导航功能
 */

class AMapWX {
  constructor(options = {}) {
    this.key = options.key;
    this.baseUrl = 'https://restapi.amap.com';
  }

  /**
   * 获取用户位置
   */
  getLocation() {
    return new Promise((resolve, reject) => {
      wx.getLocation({
        type: 'gcj02',
        success: (res) => {
          resolve({
            longitude: res.longitude,
            latitude: res.latitude,
            accuracy: res.accuracy
          });
        },
        fail: (err) => {
          reject(err);
        }
      });
    });
  }

  /**
   * 地理编码 - 地址转坐标
   */
  geocode(address, city = '澳门') {
    return new Promise((resolve, reject) => {
      wx.request({
        url: `${this.baseUrl}/v3/geocode/geo`,
        method: 'GET',
        data: {
          address,
          city,
          key: this.key,
          output: 'json'
        },
        success: (res) => {
          if (res.data.infocode === '10000' && res.data.geocodes.length > 0) {
            const location = res.data.geocodes[0].location.split(',');
            resolve({
              longitude: parseFloat(location[0]),
              latitude: parseFloat(location[1]),
              address: res.data.geocodes[0].formatted_address
            });
          } else {
            reject(new Error('地址转换失败'));
          }
        },
        fail: reject
      });
    });
  }

  /**
   * 逆地理编码 - 坐标转地址
   */
  regeocode(longitude, latitude) {
    return new Promise((resolve, reject) => {
      wx.request({
        url: `${this.baseUrl}/v3/geocode/regeo`,
        method: 'GET',
        data: {
          location: `${longitude},${latitude}`,
          key: this.key,
          output: 'json'
        },
        success: (res) => {
          if (res.data.infocode === '10000') {
            resolve({
              address: res.data.regeocode.formatted_address,
              district: res.data.regeocode.addressComponent.district,
              city: res.data.regeocode.addressComponent.city
            });
          } else {
            reject(new Error('坐标转换失败'));
          }
        },
        fail: reject
      });
    });
  }

  /**
   * 路线规划 - 驾车路线
   */
  drivingRoute(origin, destination, strategy = 0) {
    return new Promise((resolve, reject) => {
      const originStr = `${origin.longitude},${origin.latitude}`;
      const destinationStr = `${destination.longitude},${destination.latitude}`;

      wx.request({
        url: `${this.baseUrl}/v3/direction/driving`,
        method: 'GET',
        data: {
          origin: originStr,
          destination: destinationStr,
          key: this.key,
          output: 'json',
          strategy: strategy // 0:最快捷 1:最经济 2:最少收费
        },
        success: (res) => {
          if (res.data.infocode === '10000' && res.data.route) {
            const route = res.data.route;
            resolve({
              distance: route.distance,
              duration: route.duration,
              paths: route.paths,
              steps: route.paths[0]?.steps || []
            });
          } else {
            reject(new Error('路线规划失败'));
          }
        },
        fail: reject
      });
    });
  }

  /**
   * 路线规划 - 步行路线
   */
  walkingRoute(origin, destination) {
    return new Promise((resolve, reject) => {
      const originStr = `${origin.longitude},${origin.latitude}`;
      const destinationStr = `${destination.longitude},${destination.latitude}`;

      wx.request({
        url: `${this.baseUrl}/v3/direction/walking`,
        method: 'GET',
        data: {
          origin: originStr,
          destination: destinationStr,
          key: this.key,
          output: 'json'
        },
        success: (res) => {
          if (res.data.infocode === '10000' && res.data.route) {
            const route = res.data.route;
            resolve({
              distance: route.distance,
              duration: route.duration,
              paths: route.paths,
              steps: route.paths[0]?.steps || []
            });
          } else {
            reject(new Error('步行路线规划失败'));
          }
        },
        fail: reject
      });
    });
  }

  /**
   * 多点路线规划（TSP问题 - 旅行商问题）
   * 用于规划多个景点的最优访问顺序
   */
  multiPointRoute(points, strategy = 0) {
    return new Promise((resolve, reject) => {
      // 构建坐标字符串
      const originStr = `${points[0].longitude},${points[0].latitude}`;
      const destinationStr = `${points[points.length - 1].longitude},${points[points.length - 1].latitude}`;
      
      // 中间点
      const waypointsStr = points.slice(1, -1)
        .map(p => `${p.longitude},${p.latitude}`)
        .join(';');

      wx.request({
        url: `${this.baseUrl}/v3/direction/driving`,
        method: 'GET',
        data: {
          origin: originStr,
          destination: destinationStr,
          waypoints: waypointsStr,
          key: this.key,
          output: 'json',
          strategy: strategy
        },
        success: (res) => {
          if (res.data.infocode === '10000' && res.data.route) {
            const route = res.data.route;
            resolve({
              distance: route.distance,
              duration: route.duration,
              paths: route.paths,
              steps: route.paths[0]?.steps || []
            });
          } else {
            reject(new Error('多点路线规划失败'));
          }
        },
        fail: reject
      });
    });
  }

  /**
   * 距离计算
   */
  calculateDistance(origin, destination) {
    const R = 6371; // 地球半径（km）
    const dLat = (destination.latitude - origin.latitude) * Math.PI / 180;
    const dLng = (destination.longitude - origin.longitude) * Math.PI / 180;
    const a = Math.sin(dLat / 2) * Math.sin(dLat / 2) +
              Math.cos(origin.latitude * Math.PI / 180) * Math.cos(destination.latitude * Math.PI / 180) *
              Math.sin(dLng / 2) * Math.sin(dLng / 2);
    const c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
    return R * c;
  }

  /**
   * 打开导航
   */
  openNavigation(destination, name = '目的地') {
    wx.openLocation({
      longitude: destination.longitude,
      latitude: destination.latitude,
      name: name,
      address: destination.address || '',
      scale: 18
    });
  }
}

module.exports = {
  AMapWX
};
