// 景点相关API模块
const request = require('../utils/request.js')

// 获取景点列表
function getAttractions(params) {
  return request.get('/attractions', params)
}

// 获取景点详情
function getAttractionDetail(id) {
  return request.get(`/attractions/${id}`)
}

// 获取推荐景点
function getRecommendAttractions(params) {
  return request.get('/attractions/recommend', params)
}

// 获取热门景点
function getPopularAttractions(params) {
  return request.get('/attractions/popular', params)
}

// 根据分类获取景点
function getAttractionsByCategory(category, params) {
  return request.get(`/attractions/category/${category}`, params)
}

// 根据天气获取景点
function getAttractionsByWeather(weatherCondition, params) {
  return request.get('/attractions/weather', {
    weatherCondition,
    ...params
  })
}

// 根据区域获取景点
function getAttractionsByDistrict(district, params) {
  return request.get(`/attractions/district/${district}`, params)
}

// 搜索景点
function searchAttractions(params) {
  return request.get('/attractions/search', params)
}

// 分页查询景点
function getAttractionsPage(params) {
  return request.get('/attractions/page', params)
}

// 获取室内/室外景点
function getIndoorAttractions(isIndoor, params) {
  return request.get('/attractions/indoor', {
    isIndoor,
    ...params
  })
}

module.exports = {
  getAttractions,
  getAttractionDetail,
  getRecommendAttractions,
  getPopularAttractions,
  getAttractionsByCategory,
  getAttractionsByWeather,
  getAttractionsByDistrict,
  searchAttractions,
  getAttractionsPage,
  getIndoorAttractions
}