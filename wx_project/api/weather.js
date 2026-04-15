const { request } = require('../utils/request');

// 获取天气信息
function getWeatherRecommendations(params) {
  return request({
    url: '/weather/recommend',
    method: 'get',
    data: params
  });
}

// 获取当前天气
function getCurrentWeather(params) {
  return request({
    url: '/weather/current',
    method: 'get',
    data: params
  });
}

// 获取天气预报
function getForecast(params) {
  return request({
    url: '/weather/forecast',
    method: 'get',
    data: params
  });
}

// 获取旅游建议
function getTravelAdvice(params) {
  return request({
    url: '/weather/advice',
    method: 'get',
    data: params
  });
}

module.exports = {
  getWeatherRecommendations,
  getCurrentWeather,
  getForecast,
  getTravelAdvice
};