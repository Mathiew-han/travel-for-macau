# API 接口文档

本文档列出了微信小程序中使用的所有后端 API 接口。

## 基础配置

- **Base URL**: `http://localhost:8101/api`
- **认证方式**: Cookie (userId)

## 用户模块

### 1. 用户登录

**接口**: `POST /user/login`

**请求参数**:
```javascript
{
  "username": "用户名",
  "password": "密码"
}
```

**响应**:
```javascript
{
  "code": 0,
  "message": "登录成功",
  "data": {
    "id": "用户ID",
    "username": "用户名",
    "nickname": "昵称",
    "avatar": "头像URL",
    "email": "邮箱",
    "phone": "手机号"
  }
}
```

### 2. 用户注册

**接口**: `POST /user/register`

**请求参数**:
```javascript
{
  "username": "用户名",
  "password": "密码",
  "nickname": "昵称"
}
```

**响应**:
```javascript
{
  "code": 0,
  "message": "注册成功",
  "data": {
    "id": "用户ID",
    "username": "用户名",
    "nickname": "昵称"
  }
}
```

### 3. 获取当前用户信息

**接口**: `GET /user/get/login`

**响应**:
```javascript
{
  "code": 0,
  "data": {
    "id": "用户ID",
    "username": "用户名",
    "nickname": "昵称",
    "avatar": "头像URL",
    "email": "邮箱",
    "phone": "手机号"
  }
}
```

### 4. 更新用户信息

**接口**: `PUT /user/update/my`

**请求参数**:
```javascript
{
  "nickname": "昵称",
  "email": "邮箱",
  "phone": "手机号"
}
```

**响应**:
```javascript
{
  "code": 0,
  "message": "更新成功",
  "data": true
}
```

### 5. 修改密码

**接口**: `PUT /user/change-password`

**请求参数**:
```javascript
{
  "oldPassword": "旧密码",
  "newPassword": "新密码"
}
```

**响应**:
```javascript
{
  "code": 0,
  "message": "密码修改成功",
  "data": true
}
```

### 6. 上传头像

**接口**: `POST /user/upload-avatar`

**请求参数**: FormData
- `file`: 图片文件

**响应**:
```javascript
{
  "code": 0,
  "message": "头像上传成功",
  "data": "/images/avatars/xxx.jpg"
}
```

## 景点模块

### 1. 获取所有景点

**接口**: `GET /attractions`

**响应**:
```javascript
{
  "code": 0,
  "data": [
    {
      "id": "景点ID",
      "name": "景点名称",
      "nameEn": "英文名称",
      "description": "描述",
      "district": "区域",
      "address": "地址",
      "image": "图片URL",
      "images": ["图片1", "图片2"],
      "category": "分类",
      "tags": ["标签1", "标签2"],
      "indoor": true/false,
      "openingHours": "开放时间",
      "admissionFee": "门票价格",
      "popularity": 100
    }
  ]
}
```

### 2. 获取热门景点

**接口**: `GET /attractions/popular?limit=6`

**响应**: 同上

### 3. 获取景点详情

**接口**: `GET /attractions/{id}`

**响应**: 同上

### 4. 按分类获取景点

**接口**: `GET /attractions/category/{category}`

**响应**: 同上

### 5. 按区域获取景点

**接口**: `GET /attractions/district/{district}`

**响应**: 同上

### 6. 搜索景点

**接口**: `GET /attractions/search?keyword=关键词&district=区域&category=分类`

**响应**: 同上

### 7. 分页查询景点

**接口**: `GET /attractions/page?page=1&page_size=10&keyword=关键词&category=分类&district=区域&indoor=true&sort=popularity_desc`

**响应**:
```javascript
{
  "code": 0,
  "data": {
    "list": [...],
    "total": 100,
    "page": 1,
    "page_size": 10,
    "total_pages": 10
  }
}
```

## 天气模块

### 1. 获取当前天气

**接口**: `GET /weather/current?city=澳门`

**响应**:
```javascript
{
  "code": 0,
  "data": {
    "city": "澳门",
    "date": "2024-01-25",
    "weatherCondition": "晴",
    "temperature": 25.0,
    "temperatureUnit": "°C",
    "humidity": 60.0,
    "windDirection": "东风",
    "windSpeed": 3.0,
    "updateTime": "19:00"
  }
}
```

### 2. 获取天气预报

**接口**: `GET /weather/forecast?city=澳门&days=7`

**响应**:
```javascript
{
  "code": 0,
  "data": [
    {
      "date": "2024-01-25",
      "weatherCondition": "晴",
      "temperature": 25.0,
      "humidity": 60.0,
      "windDirection": "东风"
    }
  ]
}
```

### 3. 获取旅游建议

**接口**: `GET /weather/travel-advice?city=澳门`

**响应**:
```javascript
{
  "code": 0,
  "data": {
    "city": "澳门",
    "weatherCondition": "晴",
    "temperature": 25.0,
    "travelAdvice": "天气宜人，适合户外游览",
    "isGoodForOutdoor": true
  }
}
```

### 4. 获取天气推荐景点

**接口**: `GET /weather/recommendations?city=澳门&limit=6`

**响应**:
```javascript
{
  "code": 0,
  "data": {
    "weather": {...},
    "advice": "天气宜人，适合户外游览",
    "isGoodForOutdoor": true,
    "attractions": [...]
  }
}
```

## 收藏模块

### 1. 添加收藏

**接口**: `POST /favorites/add`

**请求参数**:
```javascript
{
  "userId": "用户ID",
  "attractionId": "景点ID",
  "visitStatus": "未游览",
  "notes": "备注"
}
```

**响应**:
```javascript
{
  "code": 0,
  "message": "收藏成功",
  "data": "收藏ID"
}
```

### 2. 获取收藏列表

**接口**: `GET /favorites/list?userId=用户ID&page=1&page_size=10`

**响应**:
```javascript
{
  "code": 0,
  "data": {
    "list": [
      {
        "id": "收藏ID",
        "attraction": {
          "id": "景点ID",
          "name": "景点名称",
          "image": "图片URL",
          "district": "区域"
        },
        "visitStatus": "已游览",
        "notes": "备注",
        "createdAt": "2024-01-25 19:00:00"
      }
    ],
    "total": 10
  }
}
```

### 3. 检查是否已收藏

**接口**: `GET /favorites/check?userId=用户ID&attractionId=景点ID`

**响应**:
```javascript
{
  "code": 0,
  "data": {
    "isFavorite": true,
    "favoriteId": "收藏ID"
  }
}
```

### 4. 删除收藏

**接口**: `DELETE /favorites/remove`

**请求参数**:
```javascript
{
  "userId": "用户ID",
  "attractionId": "景点ID"
}
```

**响应**:
```javascript
{
  "code": 0,
  "message": "删除成功",
  "data": true
}
```

### 5. 更新收藏

**接口**: `PUT /favorites/update`

**请求参数**:
```javascript
{
  "id": "收藏ID",
  "visitStatus": "已游览",
  "notes": "备注"
}
```

**响应**:
```javascript
{
  "code": 0,
  "message": "更新成功",
  "data": true
}
```

## 错误码说明

| 错误码 | 说明 |
|-------|------|
| 0 | 成功 |
| 400 | 请求参数错误 |
| 401 | 未授权/未登录 |
| 403 | 拒绝访问 |
| 404 | 资源不存在 |
| 500 | 服务器错误 |

## 注意事项

1. 所有接口返回格式统一为 `{ code, message, data }`
2. 登录成功后，后端会设置 Cookie，后续请求会自动携带
3. 图片 URL 需要拼接后端地址，例如：`http://localhost:8101/images/xxx.jpg`
4. 分页接口的 `page` 从 1 开始
5. 日期格式统一为 `yyyy-MM-dd HH:mm:ss`