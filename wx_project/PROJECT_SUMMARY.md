# 澳门旅游推荐小程序 - 项目总结

## 📋 项目概述

本项目是一个完整的微信小程序，实现了与 Spring Boot 后端的前后端联调，提供澳门旅游景点推荐、天气查询、收藏管理等功能。

---

## ✅ 已完成的功能

### 1. 核心页面

| 页面 | 文件 | 功能状态 |
|-----|------|---------|
| 首页 | pages/index/ | ✅ 完成 - 推荐景点、天气卡片 |
| 景点列表 | pages/attractions/ | ✅ 完成 - 景点浏览、搜索、筛选 |
| 景点详情 | pages/attraction-detail/ | ✅ 完成 - 详细信息、收藏、导航 |
| 天气 | pages/weather/ | ✅ 完成 - 天气查询、旅游建议 |
| 收藏 | pages/favorites/ | ✅ 完成 - 收藏列表、笔记管理 |
| 用户中心 | pages/user/ | ✅ 完成 - 个人信息、设置 |
| 登录 | pages/login/ | ✅ 完成 - 用户登录 |
| 注册 | pages/register/ | ✅ 完成 - 用户注册 |
| API 测试 | pages/api-test/ | ✅ 完成 - 接口调试工具 |

### 2. API 模块

| 模块 | 文件 | 功能 |
|-----|------|------|
| 请求封装 | utils/request.js | 统一请求处理、错误拦截 |
| 用户 API | api/user.js | 登录、注册、个人信息 |
| 天气 API | api/weather.js | 天气查询、旅游建议 |
| 景点 API | api/attraction.js | 景点列表、详情、搜索 |
| 收藏 API | api/favorite.js | 收藏管理、笔记 |

### 3. 全局配置

| 文件 | 功能 |
|-----|------|
| app.js | 应用入口、全局状态管理 |
| app.json | 页面路由、底部导航栏配置 |
| app.wxss | 全局样式 |
| config.js | 后端地址配置 |
| project.config.json | 小程序项目配置 |

### 4. 测试和文档

| 文件 | 功能 |
|-----|------|
| README.md | 项目说明 |
| API.md | API 接口文档 |
| STRUCTURE.md | 项目结构说明 |
| QUICKSTART.md | 快速开始指南 |
| TROUBLESHOOTING.md | 故障排除指南 |
| DEPLOYMENT.md | 部署指南 |
| TEST_CHECKLIST.md | 测试清单 |
| test-api.js | API 测试脚本 |
| start-dev.sh | 开发启动脚本 |
| test.config.js | 测试配置 |

---

## 📁 项目结构

```
wx_project/
├── api/                           # API 模块
│   ├── attraction.js              # 景点相关 API
│   ├── favorite.js                # 收藏相关 API
│   ├── user.js                    # 用户相关 API
│   └── weather.js                 # 天气相关 API
├── assets/                        # 静态资源
│   └── README.md                  # 图标说明
├── pages/                         # 页面
│   ├── api-test/                  # API 测试页面
│   ├── attraction-detail/         # 景点详情页
│   ├── attractions/               # 景点列表页
│   ├── favorites/                 # 收藏列表页
│   ├── index/                     # 首页
│   ├── login/                     # 登录页
│   ├── logs/                      # 日志页（默认）
│   ├── register/                  # 注册页
│   ├── user/                      # 用户中心
│   └── weather/                   # 天气页
├── utils/                         # 工具模块
│   ├── request.js                 # 请求封装
│   └── util.js                    # 通用工具
├── app.js                         # 应用入口
├── app.json                       # 全局配置
├── app.wxss                       # 全局样式
├── config.js                      # 后端地址配置
├── project.config.json            # 项目配置
└── *.md                           # 文档文件
```

---

## 🚀 快速开始

### 1. 启动后端服务

```bash
cd /Users/liangquan/Desktop/cgk/b1905-500/code/springboot_init
mvn spring-boot:run
```

后端将在 `http://localhost:8101/api` 运行

### 2. 配置小程序

1. 打开微信开发者工具
2. 导入项目：`/Users/liangquan/Desktop/cgk/b1905-500/code/wx_project`
3. 配置 AppID（测试号或正式 AppID）
4. 修改 `config.js` 中的后端地址（如需要）

### 3. 运行小程序

点击微信开发者工具中的"编译"按钮即可运行

---

## 🔧 配置说明

### 后端地址配置

在 `config.js` 中修改：

```javascript
module.exports = {
  BASE_URL: 'http://localhost:8101/api',  // 后端地址
  TIMEOUT: 10000,                          // 请求超时时间（毫秒）
  DEBUG: true                              // 调试模式
};
```

### 微信小程序域名配置

在微信小程序后台配置服务器域名：

- request 合法域名：`https://your-domain.com`
- uploadFile 合法域名：`https://your-domain.com`

**注意**：开发环境可以勾选"不校验合法域名"进行测试

---

## 📊 功能对应关系

### Web 前端 → 微信小程序

| Web 前端 | 微信小程序 | 说明 |
|---------|-----------|------|
| index.html | pages/index/ | 首页 |
| attractions.html | pages/attractions/ | 景点列表 |
| attraction-detail.html | pages/attraction-detail/ | 景点详情 |
| weather.html | pages/weather/ | 天气 |
| favorites.html | pages/favorites/ | 收藏 |
| user.html | pages/user/ | 用户中心 |
| login.html | pages/login/ | 登录 |
| register.html | pages/register/ | 注册 |

### API 对应关系

| 后端 API | 微信小程序 API | 说明 |
|---------|---------------|------|
| POST /user/login | user.login | 用户登录 |
| POST /user/register | user.register | 用户注册 |
| GET /user/get/login | user.getCurrentUser | 获取当前用户 |
| GET /attractions | attraction.getAll | 获取景点列表 |
| GET /attractions/{id} | attraction.getDetail | 获取景点详情 |
| GET /attractions/popular | attraction.getPopular | 获取热门景点 |
| GET /weather/recommendations | weather.getRecommendations | 天气推荐 |
| POST /favorites/add | favorite.add | 添加收藏 |
| GET /favorites/list | favorite.getList | 获取收藏列表 |
| DELETE /favorites/remove | favorite.remove | 取消收藏 |

---

## 🧪 测试指南

### 1. 功能测试

参考 `TEST_CHECKLIST.md` 进行完整的功能测试

### 2. API 测试

使用 `test-api.js` 脚本测试后端接口：

```bash
cd /Users/liangquan/Desktop/cgk/b1905-500/code/wx_project
node test-api.js
```

### 3. 小程序内测试

使用 `pages/api-test/` 页面进行接口调试

---

## 📝 注意事项

### 1. 图标资源

小程序需要以下图标文件（参考 `assets/README.md`）：

- home.png, home-active.png
- attraction.png, attraction-active.png
- weather.png, weather-active.png
- favorite.png, favorite-active.png
- user.png, user-active.png

### 2. 后端依赖

- 确保 Spring Boot 后端正在运行
- MongoDB 服务已启动
- 后端地址配置正确

### 3. 网络请求

- 开发环境：勾选"不校验合法域名"
- 生产环境：配置合法域名（必须是 HTTPS）

### 4. 用户认证

- 使用 Cookie 进行认证
- 登录成功后，Cookie 自动存储
- 需要登录的页面会自动跳转到登录页

---

## 📱 核心功能说明

### 1. 首页

- 显示热门景点推荐
- 显示天气卡片
- 根据天气自动推荐室内/室外景点

### 2. 景点列表

- 景点浏览（分页加载）
- 景点搜索（关键词）
- 景点筛选（分类、区域、室内/室外）
- 景点排序（热度、时间等）

### 3. 景点详情

- 景点详细信息（名称、描述、地址、价格等）
- 景点图片展示
- 景点标签
- 收藏/取消收藏
- 查看地图导航

### 4. 天气

- 实时天气信息
- 天气预报（未来几天）
- 旅游建议（根据天气）
- 适合室内/室外游玩建议

### 5. 收藏

- 收藏列表（分页）
- 收藏状态管理（未游览、计划中、已游览）
- 收藏笔记
- 取消收藏

### 6. 用户中心

- 个人信息展示
- 个人信息编辑
- 头像上传
- 密码修改
- 登出

---

## 🔍 常见问题

### 1. 后端连接失败

- 检查后端是否启动
- 检查 `config.js` 中的地址配置
- 检查网络连接

### 2. 无法登录

- 检查用户名密码是否正确
- 检查后端日志
- 检查网络请求

### 3. 图片无法显示

- 检查图片路径是否正确
- 检查后端图片资源是否可访问
- 检查域名配置

### 4. 收藏功能异常

- 检查是否已登录
- 检查后端数据库
- 检查网络请求

更多问题请参考 `TROUBLESHOOTING.md`

---

## 📚 相关文档

- [README.md](./README.md) - 项目说明
- [API.md](./API.md) - API 接口文档
- [STRUCTURE.md](./STRUCTURE.md) - 项目结构说明
- [QUICKSTART.md](./QUICKSTART.md) - 快速开始指南
- [TROUBLESHOOTING.md](./TROUBLESHOOTING.md) - 故障排除指南
- [DEPLOYMENT.md](./DEPLOYMENT.md) - 部署指南
- [TEST_CHECKLIST.md](./TEST_CHECKLIST.md) - 测试清单

---

## 🎯 下一步计划

### 优化建议

1. **性能优化**
   - 图片懒加载
   - 列表虚拟滚动
   - 请求缓存

2. **功能增强**
   - 地图导航集成
   - 分享功能
   - 评论功能
   - 评分功能

3. **用户体验**
   - 加载动画优化
   - 错误提示优化
   - 界面美化

4. **安全增强**
   - 请求签名
   - 数据加密
   - 防重放攻击

---

## 📞 技术支持

如有问题，请参考：
- 项目文档：查看 `docs/` 目录
- API 文档：查看 `API.md`
- 故障排除：查看 `TROUBLESHOOTING.md`

---

## 📄 许可证

本项目仅供学习和参考使用。

---

**创建时间**：2025-01-25
**版本**：v1.0.0
**状态**：✅ 完成前后端联调