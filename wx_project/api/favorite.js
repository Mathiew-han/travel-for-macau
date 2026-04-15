const { request } = require('../utils/request.js');

function getFavorites(params) {
  return request({
    url: '/favorites',
    method: 'GET',
    data: params
  })
}

function addFavorite(data) {
  return request({
    url: '/favorites/add',
    method: 'POST',
    data
  })
}

function removeFavorite(data) {
  return request({
    url: '/favorites/remove',
    method: 'POST',
    data
  })
}

function updateFavorite(data) {
  return request({
    url: '/favorites/update',
    method: 'PUT',
    data
  })
}

function checkFavorite(params) {
  return request({
    url: '/favorites/check',
    method: 'GET',
    data: params
  })
}

module.exports = {
  getFavorites,
  addFavorite,
  removeFavorite,
  updateFavorite,
  checkFavorite
}