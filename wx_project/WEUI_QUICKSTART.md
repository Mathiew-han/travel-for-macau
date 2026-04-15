# WeUI 快速开始指南

## 已完成的改造

### 1. 全局配置
- ✅ 在 `app.json` 中添加了 `useExtendedLib` 配置，启用 WeUI 扩展库

### 2. 登录页面 (pages/login/login)
- ✅ 创建了 `login.json` 配置文件，声明 WeUI 组件
- ✅ 改造了 `login.wxml`，使用 WeUI 组件
- ✅ 更新了 `login.wxss`，应用 WeUI 样式

**使用的 WeUI 组件：**
- `mp-form` - 表单容器
- `mp-cells` - 单元格列表
- `mp-cell` - 单元格
- `mp-input` - 输入框
- `mp-button` - 按钮
- `mp-toptips` - 顶部提示

### 3. 首页 (pages/index/index)
- ✅ 创建了 `index.json` 配置文件，声明 WeUI 组件
- ✅ 改造了 `index.wxml`，使用 WeUI 组件
- ✅ 更新了 `index.wxss`，应用 WeUI 样式

**使用的 WeUI 组件：**
- `mp-cells` - 天气信息卡片
- `mp-cell` - 单元格
- `mp-icon` - 图标
- `mp-tag` - 标签
- `mp-loading` - 加载状态
- `mp-grids` - 网格容器
- `mp-grid` - 网格项

## 下一步改造计划

### 1. 景点列表页面 (pages/attractions/attractions)

创建 `pages/attractions/attractions.json`：
```json
{
  "navigationBarTitleText": "景点列表",
  "usingComponents": {
    "mp-cells": "weui-miniprogram/components/cells",
    "mp-cell": "weui-miniprogram/components/cell",
    "mp-icon": "weui-miniprogram/components/icon",
    "mp-tag": "weui-miniprogram/components/tag",
    "mp-loading": "weui-miniprogram/components/loading",
    "mp-search-bar": "weui-miniprogram/components/search-bar"
  }
}
```

### 2. 景点详情页面 (pages/attraction-detail/attraction-detail)

创建 `pages/attraction-detail/attraction-detail.json`：
```json
{
  "navigationBarTitleText": "景点详情",
  "usingComponents": {
    "mp-cells": "weui-miniprogram/components/cells",
    "mp-cell": "weui-miniprogram/components/cell",
    "mp-icon": "weui-miniprogram/components/icon",
    "mp-button": "weui-miniprogram/components/button",
    "mp-article": "weui-miniprogram/components/article"
  }
}
```

### 3. 天气页面 (pages/weather/weather)

创建 `pages/weather/weather.json`：
```json
{
  "navigationBarTitleText": "天气预报",
  "usingComponents": {
    "mp-cells": "weui-miniprogram/components/cells",
    "mp-cell": "weui-miniprogram/components/cell",
    "mp-icon": "weui-miniprogram/components/icon"
  }
}
```

### 4. 收藏页面 (pages/favorites/favorites)

创建 `pages/favorites/favorites.json`：
```json
{
  "navigationBarTitleText": "我的收藏",
  "usingComponents": {
    "mp-cells": "weui-miniprogram/components/cells",
    "mp-cell": "weui-miniprogram/components/cell",
    "mp-icon": "weui-miniprogram/components/icon",
    "mp-dialog": "weui-miniprogram/components/dialog"
  }
}
```

### 5. 用户页面 (pages/user/user)

创建 `pages/user/user.json`：
```json
{
  "navigationBarTitleText": "个人中心",
  "usingComponents": {
    "mp-cells": "weui-miniprogram/components/cells",
    "mp-cell": "weui-miniprogram/components/cell",
    "mp-icon": "weui-miniprogram/components/icon",
    "mp-button": "weui-miniprogram/components/button",
    "mp-dialog": "weui-miniprogram/components/dialog"
  }
}
```

### 6. 注册页面 (pages/register/register)

创建 `pages/register/register.json`：
```json
{
  "navigationBarTitleText": "注册",
  "usingComponents": {
    "mp-form": "weui-miniprogram/components/form",
    "mp-cells": "weui-miniprogram/components/cells",
    "mp-cell": "weui-miniprogram/components/cell",
    "mp-input": "weui-miniprogram/components/input",
    "mp-button": "weui-miniprogram/components/button",
    "mp-toptips": "weui-miniprogram/components/toptips"
  }
}
```

## 常用 WeUI 组件列表

### 表单组件
- `mp-form` - 表单
- `mp-input` - 输入框
- `mp-checkbox` - 复选框
- `mp-radio` - 单选框
- `mp-slider` - 滑块
- `mp-uploader` - 文件上传

### 布局组件
- `mp-cells` - 单元格列表
- `mp-cell` - 单元格
- `mp-grids` - 网格容器
- `mp-grid` - 网格项

### 操作组件
- `mp-button` - 按钮
- `mp-icon` - 图标
- `mp-tag` - 标签
- `mp-badge` - 徽章

### 反馈组件
- `mp-toptips` - 顶部提示
- `mp-dialog` - 对话框
- `mp-half-screen-dialog` - 半屏对话框
- `mp-popup` - 弹出框
- `mp-loading` - 加载中

### 展示组件
- `mp-article` - 文章
- `mp-search-bar` - 搜索栏
- `mp-navigation-bar` - 导航栏
- `mp-tabbar` - 标签栏

## 测试步骤

1. **编译小程序**
   - 在微信开发者工具中打开项目
   - 点击"编译"按钮

2. **测试登录页面**
   - 查看表单是否正确显示
   - 测试输入框功能
   - 测试按钮点击事件

3. **测试首页**
   - 查看天气卡片是否正确显示
   - 查看景点网格是否正确显示
   - 测试点击事件

4. **测试其他页面**
   - 逐个测试其他页面的功能

## 常见问题

### Q: 组件不显示？
A: 检查以下几点：
1. 确认 `app.json` 中已添加 `useExtendedLib` 配置
2. 确认页面 JSON 中已声明所需组件
3. 清除缓存，重新编译

### Q: 样式不正确？
A: 检查以下几点：
1. 确认已在 WXSS 中导入 WeUI 样式：`@import '/weui-miniprogram/weui-wxss/dist/style/weui.wxss';`
2. 检查自定义样式是否覆盖了 WeUI 样式
3. 使用浏览器开发者工具检查样式

### Q: 如何自定义组件样式？
A: 可以通过以下方式：
1. 在页面 WXSS 中添加自定义样式
2. 使用 CSS 变量覆盖默认样式
3. 使用组件的 `class` 属性添加自定义类名

## 参考资源

- [WeUI 官方文档](https://github.com/wechat-miniprogram/weui-miniprogram)
- [WeUI 样式库](https://github.com/Tencent/weui-wxss)
- [微信小程序官方文档](https://developers.weixin.qq.com/miniprogram/dev/framework/)

## 下一步

1. 按照上述计划改造其他页面
2. 测试各个功能
3. 优化用户体验
4. 发布更新版本
