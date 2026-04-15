/**
 * 图片处理工具函数
 */

// 后端返回的图片路径已经包含 /api 前缀，例如: /api/images/...
// 所以我们只需要添加 http://localhost:8101 前缀即可
const BASE_URL = 'http://localhost:8101'
const PLACEHOLDER_IMAGE = '/assets/images/logo.png'

/**
 * 处理单个图片URL
 * @param {string} imageUrl - 原始图片URL (来自后端，格式: /api/images/...)
 * @param {string} baseUrl - 基础URL（可选）
 * @returns {string} 处理后的完整图片URL
 */
function processImageUrl(imageUrl, baseUrl = BASE_URL) {
  // 如果没有图片URL，返回占位图
  if (!imageUrl || typeof imageUrl !== 'string') {
    return PLACEHOLDER_IMAGE
  }

  // 如果已经是完整URL，直接返回
  if (imageUrl.startsWith('http://') || imageUrl.startsWith('https://')) {
    return imageUrl
  }

  // 如果是相对路径（以 / 开头），直接添加基础URL
  if (imageUrl.startsWith('/')) {
    return `${baseUrl}${imageUrl}`
  }

  // 其他情况，添加基础URL和斜杠
  return `${baseUrl}/${imageUrl}`
}

/**
 * 处理图片数组
 * @param {array} images - 图片URL数组
 * @param {string} baseUrl - 基础URL（可选）
 * @returns {array} 处理后的图片URL数组
 */
function processImageUrls(images, baseUrl = BASE_URL) {
  if (!Array.isArray(images)) {
    return []
  }

  return images
    .filter(img => img) // 过滤掉 null/undefined
    .map(img => processImageUrl(img, baseUrl))
    .filter(img => img) // 再次过滤掉占位图之外的无效URL
}

/**
 * 处理景点对象的图片
 * @param {object} attraction - 景点对象
 * @param {string} baseUrl - 基础URL（可选）
 * @returns {object} 处理后的景点对象
 */
function processAttractionImages(attraction, baseUrl = BASE_URL) {
  if (!attraction || typeof attraction !== 'object') {
    return attraction
  }

  const processed = { ...attraction }

  // 处理 images 数组
  if (processed.images && Array.isArray(processed.images)) {
    processed.images = processImageUrls(processed.images, baseUrl)
  } else {
    processed.images = []
  }

  // 处理单个 image 字段
  if (processed.image) {
    processed.image = processImageUrl(processed.image, baseUrl)
  } else if (processed.images && processed.images.length > 0) {
    // 如果没有 image，使用 images 中的第一张
    processed.image = processed.images[0]
  } else {
    processed.image = PLACEHOLDER_IMAGE
  }

  return processed
}

/**
 * 处理景点数组的图片
 * @param {array} attractions - 景点数组
 * @param {string} baseUrl - 基础URL（可选）
 * @returns {array} 处理后的景点数组
 */
function processAttractionsImages(attractions, baseUrl = BASE_URL) {
  if (!Array.isArray(attractions)) {
    return []
  }

  return attractions.map(attraction => processAttractionImages(attraction, baseUrl))
}

/**
 * 处理收藏对象的图片
 * @param {object} favorite - 收藏对象
 * @param {string} baseUrl - 基础URL（可选）
 * @returns {object} 处理后的收藏对象
 */
function processFavoriteImages(favorite, baseUrl = BASE_URL) {
  if (!favorite || typeof favorite !== 'object') {
    return favorite
  }

  const processed = { ...favorite }

  // 获取图片URL
  let imageUrl = ''
  
  // 优先使用 attraction.image
  if (processed.attraction && processed.attraction.image) {
    imageUrl = processed.attraction.image
  } else if (processed.image) {
    imageUrl = processed.image
  }

  // 处理图片URL
  processed.image = processImageUrl(imageUrl, baseUrl)

  // 处理其他字段
  processed.name = processed.name || (processed.attraction && processed.attraction.name) || '未命名景点'
  processed.district = processed.district || (processed.attraction && processed.attraction.district) || '未知区域'
  
  // 处理 attractionId - 后端返回的是景点信息，id 就是景点 ID
  processed.attractionId = processed.attractionId || (processed.attraction && processed.attraction.id) || processed.id

  return processed
}

/**
 * 处理收藏数组的图片
 * @param {array} favorites - 收藏数组
 * @param {string} baseUrl - 基础URL（可选）
 * @returns {array} 处理后的收藏数组
 */
function processFavoritesImages(favorites, baseUrl = BASE_URL) {
  if (!Array.isArray(favorites)) {
    return []
  }

  return favorites.map(favorite => processFavoriteImages(favorite, baseUrl))
}

module.exports = {
  processImageUrl,
  processImageUrls,
  processAttractionImages,
  processAttractionsImages,
  processFavoriteImages,
  processFavoritesImages,
  BASE_URL,
  PLACEHOLDER_IMAGE
}
