# 图标配置指南

## 当前状态

为了快速启动项目，我已经移除了 tabBar 的图标配置，使用纯文字导航。小程序可以正常运行。

## 如何添加图标

### 方案 1：使用在线图标库（推荐）

1. 访问 iconfont.cn 或其他图标库
2. 搜索需要的图标：首页、景点、天气、收藏、用户
3. 下载 PNG 格式图标（81x81 像素）
4. 保存到 `assets/icons/` 目录：

```
assets/icons/
├── home.png                  # 首页图标（未选中）
├── home-active.png           # 首页图标（选中）
├── attraction.png            # 景点图标（未选中）
├── attraction-active.png     # 景点图标（选中）
├── weather.png               # 天气图标（未选中）
├── weather-active.png        # 天气图标（选中）
├── favorite.png              # 收藏图标（未选中）
├── favorite-active.png       # 收藏图标（选中）
├── user.png                  # 用户图标（未选中）
└── user-active.png           # 用户图标（选中）
```

5. 更新 `app.json`，添加图标配置：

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

### 方案 2：使用 SVG 模板转换

1. 查看 `assets/icons/svg-templates.md` 文件
2. 复制 SVG 代码
3. 在线转换为 PNG：
   - 访问 https://svgtopng.com/
   - 粘贴 SVG 代码
   - 设置尺寸为 81x81 像素
   - 下载 PNG 文件
4. 按方案 1 的步骤保存和配置

### 方案 3：使用 Figma 或 Sketch 设计

1. 打开 Figma 或 Sketch
2. 创建 81x81 像素的画布
3. 设计图标（建议使用简单的线条图标）
4. 导出为 PNG 格式
5. 按方案 1 的步骤保存和配置

### 方案 4：使用 Python 脚本生成

如果安装了 Python 和 Pillow 库，可以使用脚本生成简单图标：

```bash
# 安装依赖
pip install pillow

# 运行脚本
chmod +x generate-icons.sh
./generate-icons.sh
```

## 图标设计规范

### 尺寸要求

- 图标尺寸：81x81 像素（推荐）
- 最小尺寸：40x40 像素
- 最大尺寸：200x200 像素

### 颜色规范

- 未选中状态：灰色 (#999999)
- 选中状态：蓝色 (#1296db)
- 背景色：白色 (#ffffff)

### 设计建议

1. **简洁性**：使用简单的线条图标
2. **一致性**：保持所有图标的风格一致
3. **识别性**：图标应该易于识别
4. **对比度**：确保图标与背景有足够的对比度

## 快速测试

如果暂时不想添加图标，可以直接使用当前的纯文字导航，小程序功能完全正常。

## 推荐图标资源

1. **Iconfont**：https://www.iconfont.cn/
2. **Flaticon**：https://www.flaticon.com/
3. **Icons8**：https://icons8.com/
4. **Material Icons**：https://material.io/resources/icons/

## 常见问题

### Q: 图标显示模糊怎么办？

A: 确保图标尺寸正确，使用 81x81 像素的高清图标。

### Q: 图标颜色不对？

A: 检查图标的颜色是否符合规范，未选中状态建议使用灰色。

### Q: 图标无法显示？

A: 检查文件路径是否正确，确保图标文件存在于 `assets/icons/` 目录。

### Q: 可以使用彩色图标吗？

A: 不建议，微信小程序的 tabBar 图标只支持单色。

## 联系支持

如有其他问题，请参考：
- 微信小程序官方文档：https://developers.weixin.qq.com/miniprogram/dev/reference/configuration/app.html
- 项目 README.md