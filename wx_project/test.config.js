/**
 * 测试配置文件 - 开发调试使用
 * 
 * 使用方法：
 * 在 index.js 等页面文件中，替换
 * const BASE_URL = require('../../config.js').BASE_URL;
 * 为
 * const BASE_URL = require('../../test.config.js').BASE_URL;
 */

// 开发环境配置
const devConfig = {
  BASE_URL: 'http://localhost:8101/api',
  DEBUG: true,
  MOCK_DATA: false // 是否使用模拟数据（用于无后端环境测试）
};

// 生产环境配置
const prodConfig = {
  BASE_URL: 'https://your-production-domain.com/api',
  DEBUG: false,
  MOCK_DATA: false
};

// 远程测试服务器配置（用于真机调试）
const remoteTestConfig = {
  BASE_URL: 'http://192.168.1.100:8101/api', // 替换为你的局域网IP
  DEBUG: true,
  MOCK_DATA: false
};

// 导出当前环境配置
// 开发时修改这里切换环境
module.exports = devConfig; // devConfig | prodConfig | remoteTestConfig

// 模拟数据（仅当 MOCK_DATA: true 时使用）
module.exports.mockData = {
  weather: {
    city: '澳门',
    temperature: 25,
    weather_condition: '晴',
    humidity: 65,
    wind_direction: '东风',
    update_time: '14:30',
    advice: '天气宜人，适合户外游览',
    isGoodForOutdoor: true
  },
  attractions: [
    {
      id: '1',
      name: '大三巴牌坊',
      district: '澳门半岛',
      description: '澳门最具代表性的历史地标，建于1637年，是圣保禄教堂的前壁遗址。',
      image: '/images/attraction1.jpg',
      tags: ['历史', '地标', '必去'],
      popularity: 95,
      indoor: false,
      category: '历史文化'
    },
    {
      id: '2',
      name: '威尼斯人',
      district: '路氹城',
      description: '亚洲最大的综合度假村之一，拥有豪华酒店、购物中心和娱乐设施。',
      image: '/images/attraction2.jpg',
      tags: ['购物', '娱乐', '度假'],
      popularity: 90,
      indoor: true,
      category: '娱乐休闲'
    }
  ]
};