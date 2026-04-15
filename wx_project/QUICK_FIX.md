# 🔧 快速修复指南

## 问题：TabBar 图标文件未找到

### 解决方案（推荐）

我已经为您移除了 TabBar 图标配置，小程序现在使用纯文字导航栏，可以正常运行。

### 当前配置

```json
{
  "tabBar": {
    "color": "#999999",
    "selectedColor": "#1296db",
    "backgroundColor": "#ffffff",
    "borderStyle": "black",
    "list": [
      {"pagePath": "pages/index/index", "text": "首页"},
      {"pagePath": "pages/attractions/attractions", "text": "景点"},
      {"pagePath": "pages/weather/weather", "text": "天气"},
      {"pagePath": "pages/favorites/favorites", "text": "收藏"},
      {"pagePath": "pages/user/user", "text": "我的"}
    ]
  }
}
```

### 立即测试

1. **重新编译小程序**
   - 在微信开发者工具中点击"编译"按钮
   - 应该可以看到底部导航栏（纯文字）

2. **测试功能**
   - 点击各个 Tab 切换页面
   - 测试景点浏览
   - 测试天气查询
   - 测试收藏功能

---

## 如需添加图标

### 方案 1：使用在线图标生成器

1. 访问 https://www.iconfont.cn/
2. 搜索以下图标：
   - 首页：home
   - 景点：attraction / place
   - 天气：weather / sun
   - 收藏：favorite / heart
   - 我的：user / person
3. 下载图标（81x81 px，PNG 格式）
4. 放到 `assets/icons/` 目录

### 方案 2：使用提供的 SVG 模板

1. 查看 `assets/icons/svg-templates.md`
2. 复制 SVG 代码
3. 使用在线工具转换为 PNG：
   - https://cloudconvert.com/svg-to-png
   - https://convertio.co/zh/svg-png/
4. 调整尺寸为 81x81 px
5. 保存到 `assets/icons/` 目录

### 方案 3：使用脚本生成（需要 ImageMagick）

```bash
# 安装 ImageMagick（macOS）
brew install imagemagick

# 运行生成脚本
cd /Users/liangquan/Desktop/cgk/b1905-500/code/wx_project
./generate-icons.sh
```

### 方案 4：使用 Emoji 作为图标（简单但不推荐）

可以使用以下 emoji 作为图标：
- 首页：🏠
- 景点：🏛️
- 天气：☀️
- 收藏：❤️
- 我的：👤

但微信小程序的 TabBar 不支持 emoji，需要转换为图片。

---

## 添加图标后的配置

准备好图标文件后，更新 `app.json`：

```json
{
  "tabBar": {
    "color": "#999999",
    "selectedColor": "#1296db",
    "backgroundColor": "#ffffff",
    "borderStyle": "black",
    "list": [
      {
        "pagePath": "pages/index/index",
        "text": "首页",
        "iconPath": "assets/icons/home.png",
        "selectedIconPath": "assets/icons/home-active.png"
      },
      {
        "pagePath": "pages/attractions/attractions",
        "text": "景点",
        "iconPath": "assets/icons/attraction.png",
        "selectedIconPath": "assets/icons/attraction-active.png"
      },
      {
        "pagePath": "pages/weather/weather",
        "text": "天气",
        "iconPath": "assets/icons/weather.png",
        "selectedIconPath": "assets/icons/weather-active.png"
      },
      {
        "pagePath": "pages/favorites/favorites",
        "text": "收藏",
        "iconPath": "assets/icons/favorite.png",
        "selectedIconPath": "assets/icons/favorite-active.png"
      },
      {
        "pagePath": "pages/user/user",
        "text": "我的",
        "iconPath": "assets/icons/user.png",
        "selectedIconPath": "assets/icons/user-active.png"
      }
    ]
  }
}
```

---

## 图标规格要求

- **尺寸**：81x81 px（推荐）
- **格式**：PNG
- **颜色**：
  - 未选中：灰色 (#999999)
  - 选中：蓝色 (#1296db)
- **背景**：透明
- **大小**：建议不超过 40KB

---

## 测试清单

- [ ] 小程序可以正常编译
- [ ] 底部导航栏显示正常
- [ ] 各个页面可以正常切换
- [ ] 景点列表可以正常加载
- [ ] 天气信息可以正常显示
- [ ] 收藏功能可以正常使用
- [ ] 登录/注册可以正常使用

---

## 常见问题

### Q: 为什么不直接提供图标文件？

A: 由于技术限制，我无法直接创建图片文件。您可以根据上述方案自己创建图标。

### Q: 可以暂时不使用图标吗？

A: 可以！我已经移除了图标配置，使用纯文字导航，完全不影响功能使用。

### Q: 在哪里可以找到免费图标？

A: 推荐以下网站：
- IconFont：https://www.iconfont.cn/
- Flaticon：https://www.flaticon.com/
- IconPark：https://iconpark.oceanengine.com/
- Remix Icon：https://remixicon.com/

---

## 快速开始（5分钟）

1. ✅ 点击"编译"按钮
2. ✅ 查看底部导航栏（纯文字）
3. ✅ 测试各个功能
4. ✅ 如果需要图标，参考上述方案添加

**现在就可以开始测试小程序了！** 🎉