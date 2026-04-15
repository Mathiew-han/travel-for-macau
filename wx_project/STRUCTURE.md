# 微信小程序项目结构说明

## 目录结构

```
wx_project/
├── api/                      # API 接口封装
│   ├── user.js              # 用户相关 API
│   ├── weather.js           # 天气相关 API
│   ├── attraction.js        # 景点相关 API
│   └── favorite.js          # 收藏相关 API
├── assets/                   # 静态资源
│   ├── icons/               # 图标文件
│   └── README.md            # 图标说明
├── pages/                    # 页面文件
│   ├── index/               # 首页
│   │   ├── index.wxml       # 页面结构
│   │   ├── index.wxss       # 页面样式
│   │   └── index.js         # 页面逻辑
│   ├── attractions/         # 景点列表页
│   ├── attraction-detail/   # 景点详情页
│   ├── weather/             # 天气页
│   ├── favorites/           # 收藏页
│   ├── user/                # 用户中心
│   ├── login/               # 登录页
│   ├── register/            # 注册页
│   └── api-test/            # API 测试页（开发调试用）
├── utils/                    # 工具函数
│   ├── request.js           # 网络请求封装
│   └── util.js              # 通用工具函数
├── app.js                    # 小程序入口文件
├── app.json                  # 小程序配置文件
├── app.wxss                  # 小程序全局样式
├── config.js                 # 配置文件
├── test.config.js            # 测试配置文件
├── test-api.js               # API 测试脚本
├── start-dev.sh              # 开发环境启动脚本
├── project.config.json       # 项目配置
├── project.private.config.json # 项目私有配置
├── sitemap.json              # 站点地图配置
├── .eslintrc.js             # ESLint 配置
├── README.md                # 项目说明
├── QUICKSTART.md            # 快速开始指南
├── TROUBLESHOOTING.md       # 故障排除指南
├── API.md                   # API 文档
├── TEST_CHECKLIST.md        # 测试清单
└── STRUCTURE.md             # 本文件
```

## 核心模块说明

### 1. API 模块 (api/)

#### user.js - 用户相关 API
- `login(data)` - 用户登录
- `register(data)` - 用户注册
- `getUserInfo()` - 获取当前用户信息
- `updateUserInfo(data)` - 更新用户信息
- `changePassword(oldPassword, newPassword)` - 修改密码
- `uploadAvatar(filePath)` - 上传头像

#### weather.js - 天气相关 API
- `getCurrentWeather()` - 获取当前天气
- `getWeatherRecommendations(limit)` - 获取天气推荐
- `getForecast(days)` - 获取天气预报

#### attraction.js - 景点相关 API
- `getAttractions(params)` - 获取景点列表
- `getAttractionDetail(id)` - 获取景点详情
- `getPopularAttractions(limit)` - 获取热门景点
- `getAttractionsByCategory(category)` - 按分类获取景点
- `getAttractionsPage(params)` - 分页查询景点

#### favorite.js - 收藏相关 API
- `getFavorites(params)` - 获取收藏列表
- `addFavorite(attractionId)` - 添加收藏
- `removeFavorite(attractionId)` - 取消收藏
- `updateFavorite(data)` - 更新收藏信息

### 2. 工具模块 (utils/)

#### request.js - 网络请求封装
- 统一的请求拦截器
- 自动添加 Cookie
- 错误处理
- Loading 状态管理

#### util.js - 通用工具函数
- `formatDate(date)` - 格式化日期
- `formatTime(date)` - 格式化时间
- `showToast(title, icon)` - 显示提示
- `showLoading(title)` - 显示加载
- `hideLoading()` - 隐藏加载

### 3. 页面模块 (pages/)

#### index - 首页
- 显示推荐景点
- 显示天气信息
- 快捷导航

#### attractions - 景点列表页
- 搜索景点
- 筛选景点（分类、区域、室内/室外）
- 分页加载
- 排序功能

#### attraction-detail - 景点详情页
- 显示景点详细信息
- 收藏/取消收藏
- 查看地图位置
- 查看评价

#### weather - 天气页
- 显示当前天气
- 显示天气预报
- 根据天气推荐景点

#### favorites - 收藏页
- 显示收藏列表
- 编辑收藏备注
- 标记游览状态
- 取消收藏

#### user - 用户中心
- 显示用户信息
- 编辑个人资料
- 修改密码
- 上传头像
- 设置偏好

#### login - 登录页
- 用户登录
- 跳转注册

#### register - 注册页
- 用户注册
- 跳转登录

#### api-test - API 测试页
- 测试各个 API 接口
- 查看返回结果
- 调试工具

### 4. 全局配置

#### app.js - 应用入口
- 全局生命周期
- 全局数据管理
- 登录状态管理

#### app.json - 应用配置
- 页面路由配置
- 窗口样式配置
- TabBar 配置
- 权限配置

#### app.wxss - 全局样式
- 通用样式
- 主题颜色
- 字体设置

#### config.js - 配置文件
- 后端 API 地址
- 超时时间
- 其他配置

## 数据流

### 1. 用户登录流程
```
用户输入 → login.js → api/user.login() → 后端验证 → 存储 Cookie → 跳转首页
```

### 2. 景点列表加载流程
```
页面加载 → attractions.js → api/attraction.getAttractionsPage() → 后端查询 → 渲染列表
```

### 3. 收藏流程
```
点击收藏 → attraction-detail.js → api/favorite.addFavorite() → 后端保存 → 更新 UI
```

## 开发规范

### 1. 命名规范
- 文件名：小写，用连字符分隔（如：attraction-detail）
- 变量名：驼峰命名（如：attractionList）
- 常量名：全大写，下划线分隔（如：BASE_URL）
- 函数名：驼峰命名（如：loadAttractions）

### 2. 代码风格
- 使用 2 空格缩进
- 使用单引号
- 函数之间空一行
- 注释说明复杂逻辑

### 3. 错误处理
- 所有 API 调用都要 try-catch
- 显示友好的错误提示
- 记录错误日志

### 4. 性能优化
- 使用分页加载
- 图片懒加载
- 防抖节流
- 缓存数据

## 扩展指南

### 添加新页面
1. 在 `pages/` 目录下创建新页面文件夹
2. 创建 `.wxml`, `.wxss`, `.js`, `.json` 文件
3. 在 `app.json` 的 `pages` 数组中注册

### 添加新 API
1. 在 `api/` 目录下创建或编辑 API 文件
2. 使用 `request()` 方法发起请求
3. 在页面中引用并调用

### 添加新图标
1. 准备 81x81px 的 PNG 图标
2. 放置在 `assets/icons/` 目录
3. 更新 `app.json` 中的 TabBar 配置

## 常见问题

### Q: 如何修改后端 API 地址？
A: 编辑 `config.js` 文件中的 `BASE_URL`。

### Q: 如何调试 API？
A: 使用 `pages/api-test/` 页面进行测试。

### Q: 如何添加新功能？
A: 参考 `QUICKSTART.md` 和现有页面代码。

## 相关文档

- [README.md](./README.md) - 项目说明
- [QUICKSTART.md](./QUICKSTART.md) - 快速开始
- [TROUBLESHOOTING.md](./TROUBLESHOOTING.md) - 故障排除
- [API.md](./API.md) - API 文档
- [TEST_CHECKLIST.md](./TEST_CHECKLIST.md) - 测试清单