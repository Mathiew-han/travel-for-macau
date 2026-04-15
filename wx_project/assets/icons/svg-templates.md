# SVG 图标模板

使用以下 SVG 模板生成图标，然后转换为 PNG 格式。

## 方法 1：在线工具转换

1. 复制下面的 SVG 代码
2. 访问 [SVG 转 PNG 在线工具](https://convertio.co/zh/svg-png/)
3. 粘贴 SVG 代码并转换为 PNG
4. 将生成的 PNG 文件保存到 `assets/icons/` 目录

## 方法 2：使用 ImageMagick

```bash
# 安装 ImageMagick
brew install imagemagick

# 转换 SVG 到 PNG
convert -background none -size 81x81 icon.svg icon.png
```

## 方法 3：使用 Python 脚本

```python
from svglib.svglib import svg2rlg
from reportlab.graphics import renderPM

# 读取 SVG 并转换为 PNG
drawing = svg2rlg("icon.svg")
renderPM.drawToFile(drawing, "icon.png", fmt="PNG")
```

---

## 图标模板

### 1. 首页图标 (home.svg)

```xml
<svg xmlns="http://www.w3.org/2000/svg" width="81" height="81" viewBox="0 0 81 81">
  <path fill="#999999" d="M40.5 15 L15 40 L20 40 L20 65 L35 65 L35 50 L46 50 L46 65 L61 65 L61 40 L66 40 Z"/>
</svg>
```

**激活状态 (home-active.svg)**：
```xml
<svg xmlns="http://www.w3.org/2000/svg" width="81" height="81" viewBox="0 0 81 81">
  <path fill="#1296db" d="M40.5 15 L15 40 L20 40 L20 65 L35 65 L35 50 L46 50 L46 65 L61 65 L61 40 L66 40 Z"/>
</svg>
```

---

### 2. 景点图标 (attraction.svg)

```xml
<svg xmlns="http://www.w3.org/2000/svg" width="81" height="81" viewBox="0 0 81 81">
  <path fill="#999999" d="M40.5 15 L55 35 L50 35 L50 55 L31 55 L31 35 L26 35 Z"/>
  <rect x="35" y="20" width="11" height="15" fill="#999999"/>
</svg>
```

**激活状态 (attraction-active.svg)**：
```xml
<svg xmlns="http://www.w3.org/2000/svg" width="81" height="81" viewBox="0 0 81 81">
  <path fill="#1296db" d="M40.5 15 L55 35 L50 35 L50 55 L31 55 L31 35 L26 35 Z"/>
  <rect x="35" y="20" width="11" height="15" fill="#1296db"/>
</svg>
```

---

### 3. 天气图标 (weather.svg)

```xml
<svg xmlns="http://www.w3.org/2000/svg" width="81" height="81" viewBox="0 0 81 81">
  <circle cx="35" cy="40" r="12" fill="#999999"/>
  <path fill="#999999" d="M45 40 Q45 25 55 25 Q65 25 65 40 Q65 55 55 55 Q45 55 45 40 Z"/>
</svg>
```

**激活状态 (weather-active.svg)**：
```xml
<svg xmlns="http://www.w3.org/2000/svg" width="81" height="81" viewBox="0 0 81 81">
  <circle cx="35" cy="40" r="12" fill="#1296db"/>
  <path fill="#1296db" d="M45 40 Q45 25 55 25 Q65 25 65 40 Q65 55 55 55 Q45 55 45 40 Z"/>
</svg>
```

---

### 4. 收藏图标 (favorite.svg)

```xml
<svg xmlns="http://www.w3.org/2000/svg" width="81" height="81" viewBox="0 0 81 81">
  <path fill="#999999" d="M40.5 65 L20 45 L20 25 L40.5 15 L61 25 L61 45 Z" transform="rotate(45 40.5 40) scale(0.8)"/>
</svg>
```

**激活状态 (favorite-active.svg)**：
```xml
<svg xmlns="http://www.w3.org/2000/svg" width="81" height="81" viewBox="0 0 81 81">
  <path fill="#1296db" d="M40.5 65 L20 45 L20 25 L40.5 15 L61 25 L61 45 Z" transform="rotate(45 40.5 40) scale(0.8)"/>
</svg>
```

---

### 5. 用户图标 (user.svg)

```xml
<svg xmlns="http://www.w3.org/2000/svg" width="81" height="81" viewBox="0 0 81 81">
  <circle cx="40.5" cy="28" r="12" fill="#999999"/>
  <path fill="#999999" d="M20 65 Q20 45 40.5 45 Q61 45 61 65 Z"/>
</svg>
```

**激活状态 (user-active.svg)**：
```xml
<svg xmlns="http://www.w3.org/2000/svg" width="81" height="81" viewBox="0 0 81 81">
  <circle cx="40.5" cy="28" r="12" fill="#1296db"/>
  <path fill="#1296db" d="M20 65 Q20 45 40.5 45 Q61 45 61 65 Z"/>
</svg>
```

---

## 使用方法

### 1. 使用 generate-icons.sh 脚本

```bash
cd /Users/liangquan/Desktop/cgk/b1905-500/code/wx_project
./generate-icons.sh
```

### 2. 手动创建图标

1. 复制上面的 SVG 代码
2. 保存为 `.svg` 文件
3. 使用在线工具转换为 PNG
4. 将 PNG 文件保存到 `assets/icons/` 目录

### 3. 使用网络图标

也可以从以下网站下载图标：
- [Iconfont](https://www.iconfont.cn/)
- [IconPark](https://iconpark.oceanengine.com/)
- [Flaticon](https://www.flaticon.com/)

搜索关键词：home, attraction, weather, favorite, user

---

## 图标规格

微信小程序 TabBar 图标要求：
- 尺寸：81px × 81px
- 格式：PNG
- 颜色：灰色 (#999999) 和 主题色 (#1296db)
- 背景：透明

---

## 添加图标后

添加图标后，修改 `app.json`：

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