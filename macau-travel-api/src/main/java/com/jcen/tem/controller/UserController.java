package com.jcen.tem.controller;

import com.jcen.tem.document.UserDocument;
import com.jcen.tem.dto.LoginRequest;
import com.jcen.tem.dto.RegisterRequest;
import com.jcen.tem.response.ApiResponse;
import com.jcen.tem.service.UserService;
import com.jcen.tem.vo.WeatherVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/user")
@Api(tags = "用户模块")
public class UserController {

    @Resource
    private UserService userService;

    @PostMapping("/login")
    @ApiOperation("用户登录")
    public ApiResponse<UserDocument> login(@RequestBody LoginRequest request, HttpServletResponse response) {
        try {
            String userId = userService.login(request);
            UserDocument user = userService.getUserById(userId);
            user.setPassword(null);
            
            // 使用cookie存储用户ID
            javax.servlet.http.Cookie cookie = new javax.servlet.http.Cookie("userId", userId);
            cookie.setPath("/");
            cookie.setMaxAge(7 * 24 * 60 * 60); // 7天有效期
            cookie.setHttpOnly(true);
            response.addCookie(cookie);
            
            return ApiResponse.success("登录成功", user);
        } catch (Exception e) {
            return ApiResponse.error(400, e.getMessage());
        }
    }

    @PostMapping("/register")
    @ApiOperation("用户注册")
    public ApiResponse<UserDocument> register(@RequestBody RegisterRequest request) {
        try {
            String userId = userService.register(request);
            UserDocument user = userService.getUserById(userId);
            user.setPassword(null);
            return ApiResponse.success("注册成功", user);
        } catch (Exception e) {
            return ApiResponse.error(400, e.getMessage());
        }
    }

    @GetMapping("/get/login")
    @ApiOperation("获取当前登录用户信息")
    public ApiResponse<UserDocument> getCurrentUser(HttpServletRequest request) {
        try {
            String userId = null;
            
            // 优先从 header 中获取 userId
            userId = request.getHeader("X-User-Id");
            
            // 如果 header 中没有，从 cookie 中获取
            if (userId == null || userId.isEmpty()) {
                javax.servlet.http.Cookie[] cookies = request.getCookies();
                if (cookies != null) {
                    for (javax.servlet.http.Cookie cookie : cookies) {
                        if ("userId".equals(cookie.getName())) {
                            userId = cookie.getValue();
                            break;
                        }
                    }
                }
            }
            
            if (userId == null || userId.isEmpty()) {
                return ApiResponse.error(401, "用户不存在或未登录");
            }
            
            UserDocument user = userService.getUserById(userId);
            if (user == null) {
                return ApiResponse.error(401, "用户不存在或未登录");
            }
            user.setPassword(null);
            return ApiResponse.success(user);
        } catch (Exception e) {
            return ApiResponse.error(400, e.getMessage());
        }
    }

    @GetMapping("/{id}")
    @ApiOperation("获取用户信息")
    public ApiResponse<UserDocument> getUserById(
            @ApiParam("用户ID") @PathVariable String id) {
        return ApiResponse.success(userService.getUserById(id));
    }

    @PutMapping("/{id}")
    @ApiOperation("更新用户信息")
    public ApiResponse<Boolean> updateUser(
            @ApiParam("用户ID") @PathVariable String id,
            @RequestBody UserDocument user) {
        return ApiResponse.success(userService.updateUser(id, user));
    }

    @PutMapping("/update/my")
    @ApiOperation("更新当前用户信息")
    public ApiResponse<Boolean> updateCurrentUser(@RequestBody UserDocument user, HttpServletRequest request) {
        try {
            String userId = null;
            
            // 先从 header 中获取 userId（微信小程序）
            userId = request.getHeader("X-User-Id");
            log.info("updateCurrentUser - X-User-Id: {}", userId);
            
            // 打印所有 headers 用于调试
            java.util.Enumeration<String> headerNames = request.getHeaderNames();
            while (headerNames.hasMoreElements()) {
                String headerName = headerNames.nextElement();
                log.info("Header: {} = {}", headerName, request.getHeader(headerName));
            }
            
            // 如果 header 中没有，再从 cookie 中获取
            if (userId == null || userId.isEmpty()) {
                javax.servlet.http.Cookie[] cookies = request.getCookies();
                if (cookies != null) {
                    for (javax.servlet.http.Cookie cookie : cookies) {
                        log.info("Cookie: {} = {}", cookie.getName(), cookie.getValue());
                        if ("userId".equals(cookie.getName())) {
                            userId = cookie.getValue();
                            break;
                        }
                    }
                }
            }
            
            if (userId == null || userId.isEmpty()) {
                log.error("updateCurrentUser - userId is null or empty");
                return ApiResponse.error(401, "用户不存在或未登录");
            }
            
            log.info("updateCurrentUser - userId: {}", userId);
            return ApiResponse.success(userService.updateUser(userId, user));
        } catch (Exception e) {
            log.error("updateCurrentUser error: {}", e.getMessage(), e);
            return ApiResponse.error(400, e.getMessage());
        }
    }

    @PutMapping("/preferences")
    @ApiOperation("更新用户兴趣偏好")
    public ApiResponse<Boolean> updatePreferences(@RequestBody com.jcen.tem.dto.UserPreferenceRequest request, HttpServletRequest httpRequest) {
        try {
            String userId = getUserIdFromRequest(httpRequest);
            if (userId == null || userId.isEmpty()) {
                return ApiResponse.error(401, "用户不存在或未登录");
            }
            boolean result = userService.updatePreferences(userId, request);
            return ApiResponse.success("偏好更新成功", result);
        } catch (Exception e) {
            log.error("updatePreferences error: {}", e.getMessage(), e);
            return ApiResponse.error(400, e.getMessage());
        }
    }

    @PutMapping("/change-password")
    @ApiOperation("修改当前用户密码")
    public ApiResponse<Boolean> changePassword(@RequestBody Map<String, String> passwordData, HttpServletRequest request) {
        try {
            String userId = null;
            
            // 先从 header 中获取 userId
            userId = request.getHeader("X-User-Id");
            
            // 如果 header 中没有，再从 cookie 中获取
            if (userId == null || userId.isEmpty()) {
                javax.servlet.http.Cookie[] cookies = request.getCookies();
                if (cookies != null) {
                    for (javax.servlet.http.Cookie cookie : cookies) {
                        if ("userId".equals(cookie.getName())) {
                            userId = cookie.getValue();
                            break;
                        }
                    }
                }
            }
            
            if (userId == null || userId.isEmpty()) {
                return ApiResponse.error(401, "用户不存在或未登录");
            }
            
            String oldPassword = passwordData.get("oldPassword");
            String newPassword = passwordData.get("newPassword");
            
            if (oldPassword == null || newPassword == null) {
                return ApiResponse.error(400, "旧密码和新密码不能为空");
            }
            
            if (newPassword.length() < 6) {
                return ApiResponse.error(400, "新密码长度不能少于6位");
            }
            
            boolean result = userService.changePassword(userId, oldPassword, newPassword);
            return ApiResponse.success("密码修改成功", result);
        } catch (Exception e) {
            return ApiResponse.error(400, e.getMessage());
        }
    }

    @PostMapping("/upload-avatar")
    @ApiOperation("上传用户头像")
    public ApiResponse<String> uploadAvatar(@RequestParam("file") org.springframework.web.multipart.MultipartFile file, HttpServletRequest request) {
        try {
            // 从 cookie 或 header 中获取 userId
            String userId = null;
            javax.servlet.http.Cookie[] cookies = request.getCookies();
            if (cookies != null) {
                for (javax.servlet.http.Cookie cookie : cookies) {
                    if ("userId".equals(cookie.getName())) {
                        userId = cookie.getValue();
                        break;
                    }
                }
            }

            // 如果 cookie 中没有，尝试从 header 中获取
            if (userId == null || userId.isEmpty()) {
                userId = request.getHeader("X-User-Id");
            }

            if (userId == null || userId.isEmpty()) {
                return ApiResponse.error(401, "用户不存在或未登录");
            }

            // 验证文件
            if (file.isEmpty()) {
                return ApiResponse.error(400, "请选择头像文件");
            }

            // 验证文件类型
            String contentType = file.getContentType();
            if (contentType == null || !contentType.startsWith("image/")) {
                return ApiResponse.error(400, "请上传图片文件");
            }

            // 验证文件大小 (5MB)
            if (file.getSize() > 5 * 1024 * 1024) {
                return ApiResponse.error(400, "头像文件大小不能超过5MB");
            }

            // 生成文件名
            String originalFilename = file.getOriginalFilename();
            String extension = originalFilename.substring(originalFilename.lastIndexOf("."));
            String fileName = "avatar_" + userId + "_" + System.currentTimeMillis() + extension;

            // 保存文件到静态资源目录
            // 使用多种方式尝试找到正确的路径
            String uploadPath = null;

            // 方式1: 尝试使用 classpath 资源路径
            try {
                String classPath = this.getClass().getClassLoader().getResource("").getPath();
                uploadPath = classPath + "../../src/main/resources/static/images/avatars/";
            } catch (Exception e) {
                log.warn("无法获取 classpath 路径: {}", e.getMessage());
            }

            // 方式2: 如果方式1失败，使用项目根目录
            if (uploadPath == null) {
                uploadPath = System.getProperty("user.dir") + "/src/main/resources/static/images/avatars/";
            }

            // 方式3: 如果是 JAR 运行，保存到临时目录
            if (!new java.io.File(uploadPath).exists() && !new java.io.File(uploadPath).mkdirs()) {
                uploadPath = System.getProperty("java.io.tmpdir") + "/macau-travel/avatars/";
                new java.io.File(uploadPath).mkdirs();
                log.warn("使用临时目录保存头像: {}", uploadPath);
            }

            java.io.File uploadDir = new java.io.File(uploadPath);
            if (!uploadDir.exists()) {
                uploadDir.mkdirs();
            }

            java.io.File destinationFile = new java.io.File(uploadDir, fileName);
            file.transferTo(destinationFile);

            log.info("头像已保存到: {}", destinationFile.getAbsolutePath());

            // 更新用户头像URL
            String avatarUrl = "/api/images/avatars/" + fileName;
            boolean result = userService.updateAvatar(userId, avatarUrl);

            if (result) {
                return ApiResponse.success("头像上传成功", avatarUrl);
            } else {
                return ApiResponse.error(400, "头像更新失败");
            }

        } catch (Exception e) {
            log.error("头像上传失败: {}", e.getMessage(), e);
            return ApiResponse.error(400, "头像上传失败: " + e.getMessage());
        }
    }

    @GetMapping("/{id}/recommendations")
    @ApiOperation("获取用户推荐")
    public ApiResponse<WeatherVO> getUserRecommendations(
            @ApiParam("用户ID") @PathVariable String id) {
        return ApiResponse.success(userService.getUserRecommendations(id));
    }

    private String getUserIdFromRequest(HttpServletRequest request) {
        String userId = request.getHeader("X-User-Id");
        if (userId != null && !userId.isEmpty()) {
            return userId;
        }
        javax.servlet.http.Cookie[] cookies = request.getCookies();
        if (cookies != null) {
            for (javax.servlet.http.Cookie cookie : cookies) {
                if ("userId".equals(cookie.getName())) {
                    return cookie.getValue();
                }
            }
        }
        return null;
    }
}
