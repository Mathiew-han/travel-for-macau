# 微信小程序故障排除指南

## 常见问题

### 1. 网络请求失败

**问题**：控制台显示 `request:fail` 或网络错误

**解决方案**：

1. **检查后端服务是否启动**
   ```bash
   cd ../springboot_init
   mvn spring-boot:run
   ```

2. **检查配置文件**
   - 打开 `config.js`
   - 确认 `BASE_URL` 配置正确
   - 开发环境使用 `http://localhost:8101/api`
   - 生产环境需要使用 HTTPS 地址

3. **微信开发者工具配置**
   - 打开「详情」→「本地设置」
   - 勾选「不校验合法域名、web-view（业务域名）、TLS 版本以及 HTTPS 证书」

4. **检查防火墙**
   - 确保端口 8101 未被防火墙阻止
   - Mac: 系统偏好设置 → 安全性与隐私 → 防火墙

---

### 2. 登录失败

**问题**：登录时提示错误或无响应

**解决方案**：

1. **检查用户名和密码**
   - 确认账号密码正确
   - 尝试先注册新账号

2. **检查后端日志**
   ```bash
   # 查看后端日志
   cd ../springboot_init
   tail -f logs/spring.log
   ```

3. **清除缓存**
   - 微信开发者工具 → 清除缓存 → 清除全部缓存

4. **检查 MongoDB 连接**
   ```bash
   # 检查 MongoDB 是否运行
   mongosh --eval "db.version()"
   ```

---

### 3. 图片无法加载

**问题**：景点图片显示空白或加载失败

**解决方案**：

1. **检查图片路径**
   - 后端返回的图片路径应该包含 `/api` 前缀
   - 前端会自动拼接 `BASE_URL`

2. **检查静态资源目录**
   ```bash
   # 检查静态资源目录
   ls -la ../springboot_init/src/main/resources/static/images/
   ```

3. **配置本地图片**
   - 在 `config.js` 中设置 `USE_LOCAL_IMAGES: true`
   - 确保本地图片文件存在

---

### 4. 收藏功能不工作

**问题**：点击收藏按钮后无反应或提示错误

**解决方案**：

1. **检查登录状态**
   - 确保已登录
   - 检查 `wx.getStorageSync('userId')` 是否有值

2. **检查后端 API**
   - 使用 API 测试页面测试收藏接口
   - 检查 `pages/api-test/api-test.js`

3. **查看控制台日志**
   - 微信开发者工具 → Console
   - 查看是否有错误信息

---

### 5. 天气数据不更新

**问题**：天气信息显示异常或长时间不更新

**解决方案**：

1. **检查天气 API 配置**
   - 打开 `config.js`
   - 确认天气 API 地址正确

2. **检查后端天气服务**
   ```bash
   # 测试天气 API
   curl "http://localhost:8101/api/weather/current?city=澳门"
   ```

3. **手动触发更新**
   - 在天气页面下拉刷新
   - 等待后端定时任务更新（默认每小时）

---

### 6. 页面跳转失败

**问题**：点击按钮后页面不跳转

**解决方案**：

1. **检查页面路径**
   - 确认页面已在 `app.json` 中注册
   - 路径格式：`pages/xxx/xxx`

2. **检查页面参数**
   - 确认传递的参数格式正确
   - 使用 `wx.navigateTo` 跳转

3. **查看控制台错误**
   - 检查是否有 `navigateTo:fail` 错误

---

### 7. 样式显示异常

**问题**：页面布局错乱或样式不生效

**解决方案**：

1. **检查 WXSS 文件**
   - 确认 WXSS 文件存在
   - 检查类名是否正确

2. **清除缓存**
   - 微信开发者工具 → 清除缓存 → 清除全部缓存

3. **检查全局样式**
   - 查看 `app.wxss` 是否有冲突样式

---

### 8. 数据加载慢

**问题**：页面加载时间过长

**解决方案**：

1. **检查网络连接**
   - 确认网络稳定
   - 尝试切换网络

2. **优化请求**
   - 检查是否有重复请求
   - 使用缓存减少请求

3. **检查后端性能**
   ```bash
   # 查看后端响应时间
   time curl "http://localhost:8101/api/attractions"
   ```

---

## 调试技巧

### 1. 启用调试模式

```javascript
// config.js
module.exports = {
  DEBUG: true,  // 启用调试模式
  // ...
}
```

### 2. 查看网络请求

1. 微信开发者工具 → Network
2. 查看请求详情
3. 检查请求参数和响应

### 3. 查看控制台日志

```javascript
// 在代码中添加日志
console.log('[调试信息]', data);
console.error('[错误信息]', error);
```

### 4. 使用 API 测试页面

1. 打开 `pages/api-test/api-test`
2. 测试各个 API 接口
3. 查看返回结果

### 5. 检查本地存储

```javascript
// 在 Console 中执行
wx.getStorageInfoSync()
wx.getStorageSync('userId')
wx.getStorageSync('token')
```

---

## 获取帮助

### 1. 查看文档

- [README.md](./README.md) - 项目说明
- [QUICKSTART.md](./QUICKSTART.md) - 快速开始
- [TEST_CHECKLIST.md](./TEST_CHECKLIST.md) - 测试清单

### 2. 检查后端

- 后端文档：http://localhost:8101/api/doc.html
- 后端日志：`../springboot_init/logs/`

### 3. 查看示例

- Web 前端：`../html/`
- 后端代码：`../springboot_init/src/main/java/`

---

## 常用命令

```bash
# 启动后端
cd ../springboot_init
mvn spring-boot:run

# 查看后端日志
tail -f logs/spring.log

# 测试 API
curl "http://localhost:8101/api/weather/current?city=澳门"

# 检查 MongoDB
mongosh macau_travel --eval "db.attractions.find().limit(5)"

# 重启后端
cd ../springboot_init
mvn clean compile spring-boot:run
```

---

## 联系方式

如果问题仍未解决，请：

1. 记录错误信息和复现步骤
2. 查看控制台日志
3. 检查后端日志
4. 联系开发团队