# 澳门旅游推荐小程序

## 项目简介

这是澳门旅游推荐系统的微信小程序版本，提供景点查询、天气信息、收藏管理等功能。

## 技术栈

- 微信小程序原生开发
- 微信云开发（可选）
- RESTful API 与 Spring Boot 后端联调

## 项目结构

```
wx_project/
├── api/                    # API 接口封装
│   ├── attraction.js      # 景点相关 API
│   ├── favorite.js        # 收藏相关 API
│   ├── user.js            # 用户相关 API
│   └── weather.js         # 天气相关 API
├── pages/                  # 页面
│   ├── index/             # 首页
│   ├── attractions/       # 景点列表
│   ├── attraction-detail/ # 景点详情
│   ├── weather/           # 天气详情
│   ├── favorites/         # 收藏列表
│   ├── user/              # 用户中心
│   ├── login/             # 登录
│   └── register/          # 注册
├── utils/                  # 工具函数
│   ├── request.js         # 网络请求封装
│   └── util.js            # 通用工具函数
├── app.js                  # 小程序入口
├── app.json                # 全局配置
├── app.wxss                # 全局样式
├── config.js               # 配置文件
└── project.config.json     # 项目配置
```

## 功能模块

### 1. 首页
- 显示热门景点推荐
- 显示当前天气信息
- 根据天气推荐景点

### 2. 景点列表
- 景点搜索（关键词、分类、区域）
- 景点筛选（室内/室外）
- 景点排序（热度、最新）
- 分页加载

### 3. 景点详情
- 景点详细信息
- 地图位置
- 收藏功能
- 分享功能

### 4. 天气详情
- 实时天气
- 天气预报
- 旅游建议

### 5. 收藏列表
- 我的收藏
- 收藏管理（编辑、删除）
- 游览状态标记
- 笔记记录

### 6. 用户中心
- 个人信息管理
- 头像上传
- 密码修改
- 偏好设置
- 退出登录

### 7. 登录/注册
- 用户登录
- 用户注册
- Cookie 认证

## 配置说明

### 1. 后端 API 配置

编辑 `config.js` 文件，配置后端 API 地址：

```javascript
module.exports = {
  // 开发环境
  apiBaseUrl: 'http://localhost:8101/api',
  
  // 生产环境（需要配置 HTTPS）
  // apiBaseUrl: 'https://your-domain.com/api',
  
  // 图片基础 URL
  imageBaseUrl: 'http://localhost:8101'
};
```

### 2. 微信小程序配置

#### 本地开发

1. 在微信开发者工具中打开项目
2. 设置"不校验合法域名"（开发阶段）
3. 确保后端服务运行在 `http://localhost:8101`

#### 生产环境

1. 配置后端 HTTPS 域名
2. 在微信公众平台配置服务器域名：
   - request 合法域名：`https://your-domain.com`
   - uploadFile 合法域名：`https://your-domain.com`
3. 更新 `config.js` 中的 `apiBaseUrl`

## 运行步骤

### 1. 启动后端服务

```bash
cd ../springboot_init
mvn spring-boot:run
```

后端将运行在 `http://localhost:8101`

### 2. 打开微信开发者工具

1. 安装微信开发者工具
2. 打开项目目录 `wx_project/`
3. AppID 使用测试号或自己的 AppID
4. 点击"编译"按钮

### 3. 测试功能

1. **首页测试**
   - 查看热门景点是否正常加载
   - 查看天气信息是否正常显示

2. **登录/注册测试**
   - 注册新用户
   - 登录验证

3. **景点功能测试**
   - 浏览景点列表
   - 搜索景点
   - 查看景点详情
   - 收藏景点

4. **收藏功能测试**
   - 查看收藏列表
   - 编辑收藏状态
   - 删除收藏

5. **用户中心测试**
   - 修改个人信息
   - 上传头像
   - 修改密码

## API 接口说明

### 景点相关

- `GET /attractions` - 获取所有景点
- `GET /attractions/popular` - 获取热门景点
- `GET /attractions/{id}` - 获取景点详情
- `GET /attractions/page` - 分页查询景点
- `GET /attractions/search` - 搜索景点

### 天气相关

- `GET /weather/current` - 获取当前天气
- `GET /weather/recommendations` - 获取天气推荐

### 收藏相关

- `POST /favorites/add` - 添加收藏
- `DELETE /favorites/remove` - 删除收藏
- `GET /favorites/list` - 获取收藏列表
- `PUT /favorites/update` - 更新收藏

### 用户相关

- `POST /user/login` - 用户登录
- `POST /user/register` - 用户注册
- `GET /user/get/login` - 获取当前用户
- `PUT /user/update/my` - 更新用户信息
- `POST /user/upload-avatar` - 上传头像

## 常见问题

### 1. 网络请求失败

**问题**：调用 API 时提示 "request:fail url not in domain list"

**解决方案**：
- 开发阶段：在微信开发者工具中开启"不校验合法域名"
- 生产环境：在微信公众平台配置合法域名

### 2. Cookie 认证失败

**问题**：登录后请求仍然返回 401

**解决方案**：
- 检查 `utils/request.js` 中的 Cookie 处理逻辑
- 确保后端正确设置 Cookie
- 删除小程序缓存重新登录

### 3. 图片无法显示

**问题**：景点图片显示空白

**解决方案**：
- 检查 `config.js` 中的 `imageBaseUrl` 配置
- 确保后端图片路径正确
- 检查图片 URL 是否需要添加 `/api` 前缀

### 4. 跨域问题

**问题**：本地开发时请求失败

**解决方案**：
- 确保后端配置了 CORS
- 检查后端 `CorsConfig` 配置

## 开发注意事项

1. **小程序包大小限制**
   - 主包大小不超过 2MB
   - 分包总大小不超过 20MB

2. **网络请求限制**
   - 必须使用 HTTPS（生产环境）
   - request 合法域名需要在微信公众平台配置

3. **Cookie 存储**
   - 小程序会自动管理 Cookie
   - 使用 `wx.setStorageSync` 存储用户信息

4. **图片上传**
   - 使用 `wx.chooseImage` 选择图片
   - 使用 `wx.uploadFile` 上传到后端

## 后续优化

1. **性能优化**
   - 添加图片懒加载
   - 使用分包加载
   - 优化列表渲染性能

2. **功能增强**
   - 添加地图导航
   - 添加评论功能
   - 添加社交分享

3. **用户体验**
   - 添加加载动画
   - 优化错误提示
   - 添加下拉刷新

## 联系方式

如有问题，请联系项目维护者。