# WeUI 组件库集成指南

## 概述

WeUI 是微信官方设计团队为小程序量身设计的 UI 组件库，提供与微信原生视觉体验一致的组件。本指南将帮助你集成 WeUI 到澳门旅游推荐小程序中。

## 集成方式

### 方式一：使用扩展库（推荐）

WeUI 支持作为扩展库引入，不占用小程序包体积。

#### 1. 修改 app.json

在 `app.json` 中添加 WeUI 扩展库配置：

```json
{
  "pages": [...],
  "window": {...},
  "tabBar": {...},
  "useExtendedLib": {
    "weui": true
  },
  "sitemapLocation": "sitemap.json"
}
```

#### 2. 在页面中使用 WeUI 组件

在需要使用 WeUI 的页面的 JSON 配置中声明组件：

```json
{
  "usingComponents": {
    "mp-cell": "weui-miniprogram/components/cell",
    "mp-cells": "weui-miniprogram/components/cells",
    "mp-button": "weui-miniprogram/components/button",
    "mp-form": "weui-miniprogram/components/form",
    "mp-input": "weui-miniprogram/components/input",
    "mp-checkbox": "weui-miniprogram/components/checkbox",
    "mp-radio": "weui-miniprogram/components/radio",
    "mp-slider": "weui-miniprogram/components/slider",
    "mp-uploader": "weui-miniprogram/components/uploader",
    "mp-toptips": "weui-miniprogram/components/toptips",
    "mp-dialog": "weui-miniprogram/components/dialog",
    "mp-half-screen-dialog": "weui-miniprogram/components/half-screen-dialog",
    "mp-popup": "weui-miniprogram/components/popup",
    "mp-loading": "weui-miniprogram/components/loading",
    "mp-icon": "weui-miniprogram/components/icon",
    "mp-badge": "weui-miniprogram/components/badge",
    "mp-tag": "weui-miniprogram/components/tag",
    "mp-article": "weui-miniprogram/components/article",
    "mp-grids": "weui-miniprogram/components/grids",
    "mp-grid": "weui-miniprogram/components/grid",
    "mp-navigation-bar": "weui-miniprogram/components/navigation-bar",
    "mp-tabbar": "weui-miniprogram/components/tabbar"
  }
}
```

### 方式二：本地导入

如果扩展库方式不可用，可以下载 WeUI 源码到本地：

1. 下载 WeUI 源码：https://github.com/wechat-miniprogram/weui-miniprogram
2. 将 `components` 目录复制到项目中
3. 在页面 JSON 中配置本地路径

## 主要 WeUI 组件

### 1. 表单组件

#### mp-input（输入框）
```wxml
<mp-input 
  type="text"
  placeholder="请输入内容"
  value="{{inputValue}}"
  bindinput="onInput"
/>
```

#### mp-form（表单）
```wxml
<mp-form id="form">
  <mp-cells>
    <mp-cell>
      <view slot="title">账号</view>
      <mp-input 
        type="text"
        placeholder="请输入账号"
        value="{{username}}"
        bindinput="onUsernameInput"
      />
    </mp-cell>
    <mp-cell>
      <view slot="title">密码</view>
      <mp-input 
        type="password"
        placeholder="请输入密码"
        value="{{password}}"
        bindinput="onPasswordInput"
      />
    </mp-cell>
  </mp-cells>
</mp-form>
```

### 2. 按钮组件

#### mp-button（按钮）
```wxml
<mp-button 
  type="primary"
  text="登录"
  bindclick="handleLogin"
/>

<mp-button 
  type="default"
  text="取消"
  bindclick="handleCancel"
/>

<mp-button 
  type="warn"
  text="删除"
  bindclick="handleDelete"
/>
```

### 3. 卡片组件

#### mp-cells（单元格列表）
```wxml
<mp-cells>
  <mp-cell 
    hover
    link
    bindtap="goToDetail"
  >
    <view slot="title">景点名称</view>
    <view slot="footer">更多信息</view>
  </mp-cell>
</mp-cells>
```

### 4. 标签组件

#### mp-tag（标签）
```wxml
<mp-tag 
  text="推荐"
  type="primary"
/>

<mp-tag 
  text="热门"
  type="success"
/>
```

### 5. 加载组件

#### mp-loading（加载中）
```wxml
<mp-loading 
  type="circle"
  show="{{loading}}"
/>
```

### 6. 对话框组件

#### mp-dialog（对话框）
```wxml
<mp-dialog 
  title="提示"
  show="{{showDialog}}"
  bindbuttontap="onDialogButtonTap"
  buttons="{{[{text: '取消'}, {text: '确定'}]}}"
>
  <view>确定要删除吗？</view>
</mp-dialog>
```

### 7. 图标组件

#### mp-icon（图标）
```wxml
<mp-icon 
  icon="like"
  color="red"
  size="{{24}}"
/>
```

### 8. 徽章组件

#### mp-badge（徽章）
```wxml
<mp-badge 
  count="{{5}}"
  isdot="{{false}}"
>
  <view class="badge-item">消息</view>
</mp-badge>
```

## 页面改造方案

### 1. 登录页面（pages/login/login）

**改造内容：**
- 使用 `mp-form` 替代原生表单
- 使用 `mp-input` 替代原生 input
- 使用 `mp-button` 替代原生 button
- 使用 `mp-toptips` 显示错误提示

**改造后的 WXML：**
```wxml
<view class="login-container">
  <view class="login-header">
    <image class="logo" src="/assets/images/logo.png" mode="aspectFit"></image>
    <text class="title">澳门旅游推荐</text>
    <text class="subtitle">欢迎登录</text>
  </view>

  <mp-toptips 
    msg="{{tipsMsg}}"
    type="{{tipsType}}"
    show="{{showTips}}"
  />

  <mp-form id="form">
    <mp-cells>
      <mp-cell>
        <view slot="title">账号</view>
        <mp-input 
          type="text"
          placeholder="请输入账号"
          value="{{username}}"
          bindinput="onUsernameInput"
        />
      </mp-cell>
      <mp-cell>
        <view slot="title">密码</view>
        <mp-input 
          type="password"
          placeholder="请输入密码"
          value="{{password}}"
          bindinput="onPasswordInput"
        />
      </mp-cell>
    </mp-cells>
  </mp-form>

  <view class="button-group">
    <mp-button 
      type="primary"
      text="登录"
      bindclick="handleLogin"
      disabled="{{loading}}"
    />
  </view>

  <view class="form-footer">
    <text class="link" bindtap="goToRegister">还没有账号？去注册</text>
  </view>
</view>
```

### 2. 首页（pages/index/index）

**改造内容：**
- 使用 `mp-cells` 显示天气卡片
- 使用 `mp-tag` 显示景点标签
- 使用 `mp-loading` 显示加载状态
- 使用 `mp-icon` 显示图标

**改造后的 WXML：**
```wxml
<view class="container">
  <!-- 天气卡片 -->
  <mp-cells wx:if="{{weather}}" title="天气信息">
    <mp-cell hover>
      <view slot="title">
        <view class="weather-main">
          <text class="weather-icon">{{weather.icon}}</text>
          <view class="weather-info">
            <view class="weather-temp">{{weather.temperature}}°C</view>
            <view class="weather-condition">{{weather.weather_condition}}</view>
          </view>
        </view>
      </view>
    </mp-cell>
    <mp-cell>
      <view slot="title">湿度</view>
      <view slot="footer">{{weather.humidity}}%</view>
    </mp-cell>
    <mp-cell>
      <view slot="title">风向</view>
      <view slot="footer">{{weather.wind_direction}}</view>
    </mp-cell>
    <mp-cell hover bindtap="goToWeather">
      <view slot="title">查看天气预报</view>
      <mp-icon slot="footer" icon="arrow" size="{{20}}" />
    </mp-cell>
  </mp-cells>

  <!-- 推荐景点 -->
  <view class="section-title">推荐景点</view>
  <mp-grids>
    <mp-grid 
      wx:for="{{attractions}}" 
      wx:key="id"
      icon="{{item.imageUrl}}"
      text="{{item.name}}"
      bindtap="goToDetail"
      data-id="{{item.id}}"
    />
  </mp-grids>

  <!-- 加载状态 -->
  <mp-loading 
    type="circle"
    show="{{loading}}"
  />
</view>
```

### 3. 景点列表页面（pages/attractions/attractions）

**改造内容：**
- 使用 `mp-cells` 显示景点列表
- 使用 `mp-tag` 显示分类标签
- 使用 `mp-icon` 显示操作图标

### 4. 用户页面（pages/user/user）

**改造内容：**
- 使用 `mp-cells` 显示用户信息
- 使用 `mp-button` 显示操作按钮
- 使用 `mp-dialog` 显示确认对话框

## 样式定制

### 1. 全局样式

在 `app.wxss` 中添加 WeUI 样式变量：

```wxss
/* WeUI 颜色变量 */
:root {
  --weui-brand: #1296db;
  --weui-success: #09bb07;
  --weui-warning: #ffa500;
  --weui-error: #e64340;
  --weui-info: #10aeff;
  --weui-text-white: #ffffff;
  --weui-bg-color-active: #ececec;
  --weui-fg-color-disabled: #b2b2b2;
  --weui-line-color: #e5e5e5;
  --weui-border-color: #d9d9d9;
}
```

### 2. 页面样式

在各页面的 WXSS 中导入 WeUI 样式：

```wxss
@import '/weui-miniprogram/weui-wxss/dist/style/weui.wxss';

.container {
  padding: 20rpx;
}
```

## 常用组件配置

### mp-button 属性

```javascript
{
  type: 'primary',      // primary, default, warn
  text: '按钮文本',
  disabled: false,
  loading: false,
  size: 'normal',       // normal, mini
  plain: false,
  bindclick: 'handleClick'
}
```

### mp-input 属性

```javascript
{
  type: 'text',         // text, number, password, idcard, digit
  placeholder: '请输入',
  value: '',
  disabled: false,
  maxlength: -1,
  bindinput: 'onInput',
  bindfocus: 'onFocus',
  bindblur: 'onBlur'
}
```

### mp-cell 属性

```javascript
{
  title: '标题',
  footer: '副文本',
  link: false,
  hover: false,
  bindtap: 'handleTap'
}
```

## 集成步骤

### 第一步：更新 app.json

```json
{
  "useExtendedLib": {
    "weui": true
  }
}
```

### 第二步：更新页面配置

为每个需要使用 WeUI 的页面添加 JSON 配置文件，声明所需组件。

### 第三步：更新 WXML

将原生组件替换为 WeUI 组件。

### 第四步：更新样式

导入 WeUI 样式，调整页面样式。

### 第五步：测试

在微信开发者工具中测试各个页面的功能和样式。

## 常见问题

### Q1: WeUI 组件不显示？

**A:** 检查以下几点：
1. 确认 `app.json` 中已添加 `useExtendedLib` 配置
2. 确认页面 JSON 中已声明所需组件
3. 清除缓存，重新编译

### Q2: 如何自定义 WeUI 组件样式？

**A:** 可以通过以下方式自定义：
1. 使用 CSS 变量覆盖默认样式
2. 在页面 WXSS 中添加自定义样式
3. 使用组件的 `class` 属性添加自定义类名

### Q3: WeUI 组件与原生组件的区别？

**A:** 主要区别：
- WeUI 组件提供更好的视觉体验
- WeUI 组件支持更多的定制选项
- WeUI 组件与微信原生风格保持一致
- WeUI 组件作为扩展库，不占用包体积

## 参考资源

- [WeUI 官方文档](https://github.com/wechat-miniprogram/weui-miniprogram)
- [WeUI 样式库](https://github.com/Tencent/weui-wxss)
- [微信小程序官方文档](https://developers.weixin.qq.com/miniprogram/dev/framework/)

## 下一步

1. 逐个页面进行 WeUI 改造
2. 测试各个功能
3. 优化用户体验
4. 发布更新版本
