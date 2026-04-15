const { request } = require('../utils/request.js');

/**
 * 路线规划相关API
 */

/**
 * 获取路线规划
 * @param {Object} params - 参数
 * @param {string} params.userId - 用户ID
 * @param {Array} params.attractionIds - 景点ID数组
 * @param {string} params.transportMode - 交通方式: driving/walking
 * @param {string} params.strategy - 规划策略: fastest/shortest/economical
 */
function getRoutePlan(params) {
  return request({
    url: '/routes/plan',
    method: 'POST',
    data: params
  });
}

/**
 * 保存路线规划
 * @param {Object} data - 路线数据
 */
function saveRoutePlan(data) {
  return request({
    url: '/routes/save',
    method: 'POST',
    data
  });
}

/**
 * 获取用户保存的路线
 * @param {string} userId - 用户ID
 */
function getUserRoutePlans(userId) {
  return request({
    url: `/routes/user/${userId}`,
    method: 'GET'
  });
}

/**
 * 删除路线规划
 * @param {string} routeId - 路线ID
 */
function deleteRoutePlan(routeId) {
  return request({
    url: `/routes/${routeId}`,
    method: 'DELETE'
  });
}

/**
 * 获取路线详情
 * @param {string} routeId - 路线ID
 */
function getRoutePlanDetail(routeId) {
  return request({
    url: `/routes/${routeId}`,
    method: 'GET'
  });
}

/**
 * 更新路线规划
 * @param {string} routeId - 路线ID
 * @param {Object} data - 更新数据
 */
function updateRoutePlan(routeId, data) {
  return request({
    url: `/routes/${routeId}`,
    method: 'PUT',
    data
  });
}

/**
 * 分享路线规划
 * @param {string} routeId - 路线ID
 */
function shareRoutePlan(routeId) {
  return request({
    url: `/routes/${routeId}/share`,
    method: 'POST'
  });
}

module.exports = {
  getRoutePlan,
  saveRoutePlan,
  getUserRoutePlans,
  deleteRoutePlan,
  getRoutePlanDetail,
  updateRoutePlan,
  shareRoutePlan
};
