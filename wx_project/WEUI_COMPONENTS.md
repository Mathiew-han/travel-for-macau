# WeUI 组件参考手册

## 1. 表单组件

### mp-form（表单）

用于包装表单元素，提供表单提交功能。

**属性：**
```javascript
{
  id: 'form',           // 表单ID
  bindsubmit: 'onSubmit' // 表单提交事件
}
```

**使用示例：**
```wxml
<mp-form id="form" bindsubmit="onSubmit">
  <mp-cells>
    <mp-cell>
      <view slot="title">账号</view>
      <mp-input type="text" placeholder="请输入" slot="footer" />
    </mp-cell>
  </mp-cells>
</mp-form>
```

### mp-input（输入框）

用于接收用户输入。

**属性：**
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

**使用示例：**
```wxml
<mp-input 
  type="text"
  placeholder="请输入账号"
  value="{{username}}"
  bindinput="onUsernameInput"
/>
```

### mp-checkbox（复选框）

用于多选。

**属性：**
```javascript
{
  type: 'checkbox',
  label: '选项',
  checked: false,
  disabled: false,
  bindchange: 'onChange'
}
```

**使用示例：**
```wxml
<mp-checkbox 
  label="同意服务条款"
  checked="{{agree}}"
  bindchange="onAgreeChange"
/>
```

### mp-radio（单选框）

用于单选。

**属性：**
```javascript
{
  type: 'radio',
  label: '选项',
  checked: false,
  disabled: false,
  bindchange: 'onChange'
}
```

**使用示例：**
```wxml
<mp-radio 
  label="男"
  checked="{{gender === 'male'}}"
  bindchange="onGenderChange"
/>
```

### mp-slider（滑块）

用于选择范围值。

**属性：**
```javascript
{
  min: 0,
  max: 100,
  step: 1,
  value: 50,
  disabled: false,
  bindchange: 'onChange'
}
```

**使用示例：**
```wxml
<mp-slider 
  min="{{0}}"
  max="{{100}}"
  value="{{temperature}}"
  bindchange="onTemperatureChange"
/>
```

### mp-uploader（文件上传）

用于上传文件。

**属性：**
```javascript
{
  title: '上传文件',
  files: [],
  max: 9,
  bindupload: 'onUpload',
  binddelete: 'onDelete'
}
```

**使用示例：**
```wxml
<mp-uploader 
  title="上传头像"
  files="{{files}}"
  max="{{1}}"
  bindupload="onUpload"
  binddelete="onDelete"
/>
```

## 2. 布局组件

### mp-cells（单元格列表）

用于显示单元格列表。

**属性：**
```javascript
{
  title: '标题',
  footer: '页脚'
}
```

**使用示例：**
```wxml
<mp-cells title="基本信息">
  <mp-cell>
    <view slot="title">姓名</view>
    <view slot="footer">张三</view>
  </mp-cell>
</mp-cells>
```

### mp-cell（单元格）

用于显示单个单元格。

**属性：**
```javascript
{
  title: '标题',
  footer: '副文本',
  link: false,      // 是否显示箭头
  hover: false,     // 是否显示点击效果
  bindtap: 'onTap'
}
```

**使用示例：**
```wxml
<mp-cell 
  hover
  link
  bindtap="goToDetail"
>
  <view slot="title">景点名称</view>
  <view slot="footer">更多信息</view>
</mp-cell>
```

### mp-grids（网格容器）

用于显示网格布局。

**属性：**
```javascript
{
  columns: 3,  // 列数
  square: true // 是否正方形
}
```

**使用示例：**
```wxml
<mp-grids columns="{{3}}">
  <mp-grid 
    icon="image.png"
    text="景点"
    bindtap="goToDetail"
  />
</mp-grids>
```

### mp-grid（网格项）

用于显示单个网格项。

**属性：**
```javascript
{
  icon: 'image.png',
  text: '标题',
  bindtap: 'onTap'
}
```

**使用示例：**
```wxml
<mp-grid 
  icon="{{item.image}}"
  text="{{item.name}}"
  bindtap="goToDetail"
  data-id="{{item.id}}"
/>
```

## 3. 操作组件

### mp-button（按钮）

用于触发操作。

**属性：**
```javascript
{
  type: 'primary',    // primary, default, warn
  text: '按钮文本',
  disabled: false,
  loading: false,
  size: 'normal',     // normal, mini
  plain: false,
  bindclick: 'onClick'
}
```

**使用示例：**
```wxml
<mp-button 
  type="primary"
  text="登录"
  bindclick="handleLogin"
/>

<mp-button 
  type="warn"
  text="删除"
  bindclick="handleDelete"
/>
```

### mp-icon（图标）

用于显示图标。

**属性：**
```javascript
{
  icon: 'like',       // 图标名称
  color: '#000',      // 颜色
  size: 24            // 大小
}
```

**常用图标：**
- `like` - 点赞
- `dislike` - 不赞
- `share` - 分享
- `favorite` - 收藏
- `delete` - 删除
- `search` - 搜索
- `arrow` - 箭头
- `download` - 下载
- `upload` - 上传

**使用示例：**
```wxml
<mp-icon 
  icon="like"
  color="red"
  size="{{24}}"
/>
```

### mp-tag（标签）

用于显示标签。

**属性：**
```javascript
{
  text: '标签文本',
  type: 'primary',    // primary, success, warning, danger
  disabled: false,
  bindclose: 'onClose'
}
```

**使用示例：**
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

### mp-badge（徽章）

用于显示徽章。

**属性：**
```javascript
{
  count: 5,           // 数字
  isdot: false,       // 是否显示圆点
  maxcount: 99        // 最大显示数字
}
```

**使用示例：**
```wxml
<mp-badge count="{{5}}">
  <view class="badge-item">消息</view>
</mp-badge>
```

## 4. 反馈组件

### mp-toptips（顶部提示）

用于显示顶部提示信息。

**属性：**
```javascript
{
  msg: '提示信息',
  type: 'success',    // success, error, warning, info
  show: false,
  duration: 3000      // 显示时长（毫秒）
}
```

**使用示例：**
```wxml
<mp-toptips 
  msg="{{tipsMsg}}"
  type="{{tipsType}}"
  show="{{showTips}}"
/>
```

**JavaScript 代码：**
```javascript
showTips(msg, type = 'success') {
  this.setData({
    tipsMsg: msg,
    tipsType: type,
    showTips: true
  });
  
  setTimeout(() => {
    this.setData({ showTips: false });
  }, 3000);
}
```

### mp-dialog（对话框）

用于显示对话框。

**属性：**
```javascript
{
  title: '标题',
  show: false,
  buttons: [
    { text: '取消' },
    { text: '确定' }
  ],
  bindbuttontap: 'onButtonTap'
}
```

**使用示例：**
```wxml
<mp-dialog 
  title="提示"
  show="{{showDialog}}"
  buttons="{{[{text: '取消'}, {text: '确定'}]}}"
  bindbuttontap="onDialogButtonTap"
>
  <view>确定要删除吗？</view>
</mp-dialog>
```

### mp-loading（加载中）

用于显示加载状态。

**属性：**
```javascript
{
  type: 'circle',     // circle, ring
  show: false
}
```

**使用示例：**
```wxml
<mp-loading 
  type="circle"
  show="{{loading}}"
/>
```

### mp-popup（弹出框）

用于显示弹出框。

**属性：**
```javascript
{
  show: false,
  position: 'bottom',  // bottom, center, top
  bindclose: 'onClose'
}
```

**使用示例：**
```wxml
<mp-popup 
  show="{{showPopup}}"
  position="bottom"
  bindclose="onPopupClose"
>
  <view class="popup-content">
    <!-- 内容 -->
  </view>
</mp-popup>
```

## 5. 展示组件

### mp-article（文章）

用于显示文章内容。

**属性：**
```javascript
{
  title: '文章标题',
  content: '文章内容'
}
```

**使用示例：**
```wxml
<mp-article 
  title="{{article.title}}"
  content="{{article.content}}"
/>
```

### mp-search-bar（搜索栏）

用于搜索功能。

**属性：**
```javascript
{
  placeholder: '搜索',
  value: '',
  bindinput: 'onInput',
  bindsearch: 'onSearch'
}
```

**使用示例：**
```wxml
<mp-search-bar 
  placeholder="搜索景点"
  value="{{searchText}}"
  bindinput="onSearchInput"
  bindsearch="onSearch"
/>
```

## 常用样式类

### 文本样式
```wxss
.weui-text-primary { color: #1296db; }
.weui-text-success { color: #09bb07; }
.weui-text-warning { color: #ffa500; }
.weui-text-error { color: #e64340; }
```

### 背景颜色
```wxss
.weui-bg-primary { background-color: #1296db; }
.weui-bg-success { background-color: #09bb07; }
.weui-bg-warning { background-color: #ffa500; }
.weui-bg-error { background-color: #e64340; }
```

### 间距
```wxss
.weui-margin { margin: 20rpx; }
.weui-margin-top { margin-top: 20rpx; }
.weui-margin-bottom { margin-bottom: 20rpx; }
.weui-padding { padding: 20rpx; }
```

## 最佳实践

1. **使用 mp-cells 组织内容**
   - 使用 `mp-cells` 和 `mp-cell` 组织列表内容
   - 提供清晰的视觉层次

2. **使用 mp-button 进行操作**
   - 使用不同的 `type` 表示不同的操作
   - 提供清晰的操作反馈

3. **使用 mp-toptips 显示提示**
   - 使用不同的 `type` 表示不同的提示类型
   - 设置合理的显示时长

4. **使用 mp-loading 显示加载状态**
   - 在异步操作时显示加载状态
   - 操作完成后隐藏加载状态

5. **使用 mp-dialog 确认操作**
   - 在删除等危险操作前显示确认对话框
   - 提供清晰的操作选项

## 参考资源

- [WeUI 官方文档](https://github.com/wechat-miniprogram/weui-miniprogram)
- [WeUI 样式库](https://github.com/Tencent/weui-wxss)
- [微信小程序官方文档](https://developers.weixin.qq.com/miniprogram/dev/framework/)
