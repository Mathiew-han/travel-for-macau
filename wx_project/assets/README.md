# 图标资源说明

本目录需要放置小程序底部导航栏的图标文件。

## 需要的图标文件（每个 81px * 81px，PNG 格式）

### 首页图标
- `assets/icons/home.png` - 首页图标（未选中状态）
- `assets/icons/home-active.png` - 首页图标（选中状态）

### 景点图标
- `assets/icons/attraction.png` - 景点图标（未选中状态）
- `assets/icons/attraction-active.png` - 景点图标（选中状态）

### 天气图标
- `assets/icons/weather.png` - 天气图标（未选中状态）
- `assets/icons/weather-active.png` - 天气图标（选中状态）

### 收藏图标
- `assets/icons/favorite.png` - 收藏图标（未选中状态）
- `assets/icons/favorite-active.png` - 收藏图标（选中状态）

### 用户图标
- `assets/icons/user.png` - 用户图标（未选中状态）
- `assets/icons/user-active.png` - 用户图标（选中状态）

## 临时解决方案

如果暂时没有图标文件，可以使用以下方法：

### 方法 1：使用 emoji 图标（推荐用于开发测试）

修改 `app.json`，将 `tabBar` 配置改为使用 emoji：

```json
"tabBar": {
  "color": "#999999",
  "selectedColor": "#1296db",
  "backgroundColor": "#ffffff",
  "borderStyle": "black",
  "list": [
    {
      "pagePath": "pages/index/index",
      "text": "🏠 首页"
    },
    {
      "pagePath": "pages/attractions/attractions",
      "text": "🏛️ 景点"
    },
    {
      "pagePath": "pages/weather/weather",
      "text": "☀️ 天气"
    },
    {
      "pagePath": "pages/favorites/favorites",
      "text": "❤️ 收藏"
    },
    {
      "pagePath": "pages/user/user",
      "text": "👤 我的"
    }
  ]
}
```

### 方法 2：下载免费图标

可以从以下网站下载免费图标：
- Iconfont: https://www.iconfont.cn/
- Flaticon: https://www.flaticon.com/
- Font Awesome: https://fontawesome.com/

搜索关键词：home, attraction, weather, favorite, user

## 图标设计建议

1. **尺寸**：81px * 81px（微信小程序推荐尺寸）
2. **格式**：PNG（支持透明背景）
3. **颜色**：
   - 未选中状态：灰色 (#999999)
   - 选中状态：蓝色 (#1296db)
4. **风格**：简洁、扁平化设计