# WeUI 样式导入修复说明

## 问题描述

在集成 WeUI 时，出现以下错误：
```
[ WXSS 文件编译错误] 
path `/weui-miniprogram/weui-wxss/dist/style/weui.wxss` not found from `./pages/index/index.wxss`
```

## 原因分析

WeUI 作为扩展库，其路径不应该以 `/` 开头。正确的导入方式是：
- ❌ 错误：`@import '/weui-miniprogram/weui-wxss/dist/style/weui.wxss';`
- ✅ 正确：`@import 'weui-miniprogram/weui-wxss/dist/style/weui.wxss';`

## 解决方案

### 1. 全局导入（推荐）

在 `app.wxss` 中添加 WeUI 样式导入，这样所有页面都可以使用 WeUI 样式：

```wxss
/* WeUI 样式导入 */
@import 'weui-miniprogram/weui-wxss/dist/style/weui.wxss';

/* 其他全局样式 */
```

### 2. 页面级导入

如果只在特定页面使用 WeUI，可以在页面的 WXSS 中导入：

```wxss
@import 'weui-miniprogram/weui-wxss/dist/style/weui.wxss';

/* 页面样式 */
```

## 已完成的修复

### 1. 全局样式文件
- ✅ 在 `app.wxss` 开头添加 WeUI 样式导入
- ✅ 所有页面自动继承 WeUI 样式

### 2. 页面样式文件
- ✅ 移除 `pages/index/index.wxss` 中的重复导入
- ✅ 移除 `pages/login/login.wxss` 中的重复导入

## 验证步骤

1. **清除缓存**
   - 在微信开发者工具中点击"清除缓存"

2. **重新编译**
   - 点击"编译"按钮重新编译小程序

3. **检查错误**
   - 确认控制台中没有 WXSS 编译错误

4. **测试页面**
   - 访问登录页面，检查 WeUI 样式是否正确应用
   - 访问首页，检查 WeUI 组件是否正确显示

## 常见问题

### Q: 为什么要在 app.wxss 中导入？
A: 在全局样式文件中导入 WeUI 样式有以下优点：
1. 避免重复导入
2. 所有页面自动继承 WeUI 样式
3. 减少代码冗余
4. 便于维护和管理

### Q: 可以在每个页面中单独导入吗？
A: 可以，但不推荐。原因是：
1. 会导致代码重复
2. 增加编译时间
3. 不利于维护

### Q: 如何自定义 WeUI 样式？
A: 可以在 app.wxss 中的 WeUI 导入之后添加自定义样式：

```wxss
@import 'weui-miniprogram/weui-wxss/dist/style/weui.wxss';

/* 自定义样式 */
.weui-btn {
  border-radius: 12rpx;
}
```

## 参考资源

- [WeUI 官方文档](https://github.com/wechat-miniprogram/weui-miniprogram)
- [WeUI 样式库](https://github.com/Tencent/weui-wxss)
- [微信小程序官方文档](https://developers.weixin.qq.com/miniprogram/dev/framework/)

## 下一步

现在 WeUI 样式已正确导入，可以：
1. 在微信开发者工具中测试页面
2. 根据需要调整样式
3. 继续改造其他页面

如有任何问题，请参考 WEUI_INTEGRATION.md 或 WEUI_COMPONENTS.md。
