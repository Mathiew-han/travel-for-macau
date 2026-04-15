/**
 * 微信小程序 API 测试脚本
 * 在 Node.js 环境中运行，测试后端 API 是否正常工作
 */

const axios = require('axios');

// 配置
const BASE_URL = 'http://localhost:8101/api';
const TIMEOUT = 10000;

// 创建 axios 实例
const api = axios.create({
  baseURL: BASE_URL,
  timeout: TIMEOUT
});

// 测试函数
async function testAPI(name, fn) {
  console.log(`\n🧪 测试: ${name}`);
  console.log('─'.repeat(50));
  try {
    const result = await fn();
    console.log('✅ 成功:', JSON.stringify(result, null, 2));
    return result;
  } catch (error) {
    console.error('❌ 失败:', error.response?.data || error.message);
    return null;
  }
}

// 测试套件
async function runTests() {
  console.log('🚀 开始测试后端 API...');
  console.log('服务器地址:', BASE_URL);
  console.log('═'.repeat(50));

  // 1. 测试天气接口
  await testAPI('获取天气信息', async () => {
    const response = await api.get('/weather/current');
    return response.data;
  });

  // 2. 测试热门景点接口
  await testAPI('获取热门景点', async () => {
    const response = await api.get('/attractions/popular', {
      params: { limit: 3 }
    });
    return response.data;
  });

  // 3. 测试景点列表接口
  await testAPI('获取景点列表', async () => {
    const response = await api.get('/attractions/page', {
      params: { page: 1, page_size: 5 }
    });
    return response.data;
  });

  // 4. 测试景点搜索接口
  await testAPI('搜索景点', async () => {
    const response = await api.get('/attractions/search', {
      params: { keyword: '澳门' }
    });
    return response.data;
  });

  // 5. 测试用户登录接口
  const loginResult = await testAPI('用户登录', async () => {
    const response = await api.post('/user/login', {
      userAccount: 'testuser',
      password: '123456'
    });
    return response.data;
  });

  // 如果登录成功，测试需要认证的接口
  if (loginResult && loginResult.data) {
    const cookie = `userId=${loginResult.data.id}`;
    const authenticatedApi = axios.create({
      baseURL: BASE_URL,
      timeout: TIMEOUT,
      headers: { Cookie: cookie }
    });

    // 6. 测试获取用户信息接口
    await testAPI('获取用户信息', async () => {
      const response = await authenticatedApi.get('/user/get/login');
      return response.data;
    });

    // 7. 测试收藏列表接口
    await testAPI('获取收藏列表', async () => {
      const response = await authenticatedApi.get('/favorites/list', {
        params: { userId: loginResult.data.id, page: 1, page_size: 5 }
      });
      return response.data;
    });
  }

  console.log('\n' + '═'.repeat(50));
  console.log('✨ 测试完成！');
  console.log('═══════════════════════════════════════════════════');
}

// 运行测试
runTests().catch(error => {
  console.error('测试运行失败:', error.message);
  console.log('\n💡 提示：');
  console.log('1. 确保后端服务已启动 (端口 8101)');
  console.log('2. 确保数据库已连接');
  console.log('3. 安装依赖: npm install axios');
  console.log('   运行命令: node test-api.js');
  process.exit(1);
});