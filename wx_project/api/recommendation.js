// 推荐相关API模块
const request = require('../utils/request');

function getPersonalizedRecommendations(params) {
  return request.get('/recommendations/personalized', params);
}

function getWeatherBasedRecommendations(params) {
  return request.get('/recommendations/weather-based', params);
}

function getPopularRecommendations(params) {
  return request.get('/recommendations/popular', params);
}

function getNewRecommendations(params) {
  return request.get('/recommendations/new', params);
}

function getContextualRecommendations(params) {
  return request.get('/recommendations/contextual', params);
}

function submitFeedback(data) {
  return request.post('/recommendations/feedback', data);
}

// ==================== 新增接口 ====================

/**
 * 获取预算对比方案（经济/适中/豪华三档）
 */
function getBudgetComparison(params) {
  return request.get('/recommendations/budget-comparison', params);
}

/**
 * 获取兴趣调查问卷
 */
function getInterestSurvey() {
  return request.get('/recommendations/interest-survey');
}

/**
 * 提交兴趣调查问卷（新接口，需要登录）
 */
function submitInterestSurvey(data) {
  return request.post('/surveys/submit', data);
}

/**
 * 获取我的调查记录
 */
function getMySurvey() {
  return request.get('/surveys/my');
}

/**
 * 检查是否已完成调查
 */
function checkSurveyStatus() {
  return request.get('/surveys/check');
}

/**
 * 多条件筛选推荐
 */
function getRecommendationsByConditions(params) {
  return request.get('/recommendations/by-conditions', params);
}

module.exports = {
  getPersonalizedRecommendations,
  getWeatherBasedRecommendations,
  getPopularRecommendations,
  getNewRecommendations,
  getContextualRecommendations,
  submitFeedback,
  // 新增导出
  getBudgetComparison,
  getInterestSurvey,
  submitInterestSurvey,
  getMySurvey,
  checkSurveyStatus,
  getRecommendationsByConditions
};
