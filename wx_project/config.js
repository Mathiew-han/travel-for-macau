/**
 * API 基础配置
 */

// 根据环境切换 API 地址
// 开发环境：使用本地地址（需在开发工具中关闭域名校验）
// 生产环境：替换为实际的 HTTPS 域名
const BASE_URL = 'http://localhost:8101/api';

// 如果需要真机调试，请替换为以下格式之一：
// 1. 使用本机 IP（确保手机和电脑在同一局域网）
// const BASE_URL = 'http://192.168.x.x:8101/api';
// 2. 使用内网穿透工具（如 ngrok）
// const BASE_URL = 'https://your-ngrok-url.ngrok-free.app/api';
// 3. 生产环境（需在管理后台配置白名单）
// const BASE_URL = 'https://your-domain.com/api';

const TIMEOUT = 10000;

module.exports = {
  BASE_URL,
  TIMEOUT
};