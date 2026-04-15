# 微信小程序快速开始指南

## 前提条件

1. 安装 [微信开发者工具](https://developers.weixin.qq.com/miniprogram/dev/devtools/download.html)
2. 后端服务已启动 (Spring Boot)
3. 确保后端地址可访问

## 快速开始

### 1. 配置后端地址

编辑 `config.js` 文件，设置正确的后端地址：

```javascript
module.exports = {
  // 开发环境后端地址
  BASE_URL: 'http://localhost:8101/api',
  
  // 请求超时时间（毫秒）
  TIMEOUT: 10000
}
```

### 2. 准备图标

在 `assets/icons/` 目录下准备以下图标（建议尺寸 81x81）：

| 文件名 | 说明 |
|--------|------|
| home.png | 首页图标（未选中） |
| home-active.png | 首页图标（选中） |
| attraction.png | 景点图标（未选中） |
| attraction-active.png | 景点图标（选中） |
| weather.png | 天气图标（未选中） |
| weather-active.png | 天气图标（选中） |
| favorite.png | 收藏图标（未选中） |
| favorite-active.png | 收藏图标（选中） |
| user.png | 用户图标（未选中） |
| user-active.png | 用户图标（选中） |

**临时解决方案**：如果没有图标，可以暂时注释掉 `app.json` 中的 `tabBar` 配置。

### 3. 导入项目

1. 打开微信开发者工具
2. 选择"导入项目"
3. 选择 `wx_project` 目录
4. 填写 AppID（测试号或正式 AppID）
5. 点击"导入"

### 4. 启动后端服务

在终端中运行：

```bash
# 方式1：使用开发脚本
cd wx_project
./start-dev.sh

# 方式2：手动启动
cd ../springboot_init
mvn spring-boot:run
```

### 5. 测试运行

#### 检查后端连接

在微信开发者工具中：

1. 打开"调试器" → Console
2. 查看是否有网络错误
3. 访问首页，检查天气和景点数据是否加载

#### 测试功能清单

- [ ] 首页加载
  - [ ] 天气信息显示
  - [ ] 推荐景点显示
- [ ] 景点列表
  - [ ] 景点列表加载
  - [ ] 搜索功能
  - [ ] 分类筛选
  - [ ] 景点详情跳转
- [ ] 景点详情
  - [ ] 景点信息展示
  - [ ] 收藏功能
  - [ ] 地图导航
- [ ] 收藏列表
  - [ ] 收藏列表加载
  - [ ] 取消收藏
  - [ ] 添加笔记
- [ ] 用户中心
  - [ ] 登录/注册
  - [ ] 个人信息展示
  - [ ] 修改密码

## 常见问题

### 1. 网络请求失败

**问题**：显示 "request:fail" 错误

**解决方案**：

1. 检查后端是否启动
2. 检查 `config.js` 中的 `BASE_URL` 是否正确
3. 检查是否配置了服务器域名白名单
4. 查看微信开发者工具 → 详情 → 本地设置 → 勾选"不校验合法域名"

### 2. 图标不显示

**问题**：底部导航栏图标不显示

**解决方案**：

1. 检查 `assets/icons/` 目录下是否有图标文件
2. 检查图标文件名是否与 `app.json` 中配置一致
3. 临时解决方案：注释掉 `app.json` 中的 `tabBar` 配置

### 3. 数据加载失败

**问题**：页面显示"加载失败"

**解决方案**：

1. 检查后端 API 是否正常
2. 在浏览器访问 `http://localhost:8101/api/doc.html` 查看 API 文档
3. 使用 `pages/api-test` 页面测试 API 连接
4. 查看控制台错误日志

### 4. 登录失败

**问题**：登录时提示错误

**解决方案**：

1. 确认后端用户服务正常
2. 检查用户名和密码是否正确
3. 查看后端日志确认错误原因

## 开发调试

### 开启调试模式

1. 微信开发者工具 → 右上角"详情"
2. 勾选"本地设置" → "不校验合法域名"
3. 勾选"调试基础库"

### 查看日志

1. 微信开发者工具 → 调试器 → Console
2. 查看所有 console.log 输出
3. 查看 Network 面板查看请求详情

### 测试 API

使用 API 测试页面：

1. 在 `app.json` 中添加 `pages/api-test/api-test`
2. 访问 API 测试页面
3. 点击测试按钮测试各个接口

## 部署上线

### 1. 配置服务器域名

在微信公众平台配置：

1. 登录 [微信公众平台](https://mp.weixin.qq.com/)
2. 开发 → 开发管理 → 开发设置 → 服务器域名
3. 添加以下域名：

```
request合法域名: https://your-domain.com
uploadFile合法域名: https://your-domain.com
downloadFile合法域名: https://your-domain.com
```

### 2. 修改后端地址

编辑 `config.js`：

```javascript
module.exports = {
  BASE_URL: 'https://your-domain.com/api',
  TIMEOUT: 10000
}
```

### 3. 上传代码

1. 微信开发者工具 → 上传
2. 填写版本号和备注
3. 登录微信公众平台提交审核

## 技术支持

- 后端 API 文档：http://localhost:8101/api/doc.html
- 微信小程序官方文档：https://developers.weixin.qq.com/miniprogram/dev/framework/
- 问题反馈：查看 `TEST_CHECKLIST.md` 和 `README.md`

## 下一步

- [ ] 完善用户交互体验
- [ ] 添加更多功能（如地图导航、在线预订等）
- [ ] 优化性能（如图片懒加载、数据缓存）
- [ ] 添加单元测试