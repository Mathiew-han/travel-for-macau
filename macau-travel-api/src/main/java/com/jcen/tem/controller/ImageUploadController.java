package com.jcen.tem.controller;

import com.jcen.tem.response.ApiResponse;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/upload")
@Api(tags = "图片上传模块")
public class ImageUploadController {

    @Value("${upload.path}")
    private String uploadPath;

    @Resource
    private com.jcen.tem.service.AttractionService attractionService;

    @PostMapping("/image")
    @ApiOperation("上传图片")
    public ApiResponse<Map<String, String>> uploadImage(
            @RequestParam("file") MultipartFile file,
            @RequestParam(value = "attractionId", required = false) String attractionId) {
        try {
            if (file.isEmpty()) {
                return ApiResponse.error(400, "请选择图片文件");
            }

            // 验证文件类型
            String contentType = file.getContentType();
            if (contentType == null || !contentType.startsWith("image/")) {
                return ApiResponse.error(400, "只支持图片文件");
            }

            // 生成唯一文件名
            String originalFilename = file.getOriginalFilename();
            String fileExtension = originalFilename.substring(originalFilename.lastIndexOf("."));
            String newFilename = UUID.randomUUID().toString() + fileExtension;

            // 创建上传目录
            File uploadDir = new File(uploadPath);
            if (!uploadDir.exists()) {
                uploadDir.mkdirs();
            }

            // 保存文件
            Path filePath = Paths.get(uploadPath, newFilename);
            Files.copy(file.getInputStream(), filePath);

            // 构建返回信息
            Map<String, String> result = new HashMap<>();
            result.put("filename", newFilename);
            result.put("originalName", originalFilename);
            result.put("filePath", filePath.toString());
            result.put("fileUrl", "/images/" + newFilename);
            result.put("size", String.valueOf(file.getSize()));

            // 如果提供了景点ID，更新景点图片
            if (attractionId != null && !attractionId.trim().isEmpty()) {
                Map<String, Object> updateData = new HashMap<>();
                updateData.put("image", "/images/" + newFilename);
                
                boolean updateSuccess = attractionService.updateAttraction(attractionId, updateData);
                if (updateSuccess) {
                    result.put("attractionUpdated", "true");
                } else {
                    result.put("attractionUpdated", "false");
                }
            }

            log.info("图片上传成功: {}", newFilename);
            return ApiResponse.success("图片上传成功", result);

        } catch (IOException e) {
            log.error("图片上传失败: {}", e.getMessage());
            return ApiResponse.error(500, "图片上传失败: " + e.getMessage());
        } catch (Exception e) {
            log.error("图片上传异常: {}", e.getMessage());
            return ApiResponse.error(500, "图片上传异常: " + e.getMessage());
        }
    }

    @GetMapping("/images")
    @ApiOperation("获取图片列表")
    public ApiResponse<Map<String, Object>> getImageList() {
        try {
            File uploadDir = new File(uploadPath);
            if (!uploadDir.exists()) {
                return ApiResponse.success("图片列表", new HashMap<>());
            }

            File[] files = uploadDir.listFiles();
            Map<String, Object> result = new HashMap<>();
            result.put("total", files.length);
            result.put("uploadPath", uploadPath);

            // 构建图片信息列表
            java.util.List<Map<String, Object>> imageList = new java.util.ArrayList<>();
            for (File file : files) {
                Map<String, Object> imageInfo = new HashMap<>();
                imageInfo.put("name", file.getName());
                imageInfo.put("size", String.valueOf(file.length()));
                imageInfo.put("lastModified", file.lastModified());
                imageInfo.put("url", "/images/" + file.getName());
                
                // 获取文件类型
                try {
                    String mimeType = Files.probeContentType(file.toPath());
                    imageInfo.put("type", mimeType);
                } catch (IOException e) {
                    imageInfo.put("type", "unknown");
                }
                
                imageList.add(imageInfo);
            }

            result.put("images", imageList);
            return ApiResponse.success("图片列表", result);

        } catch (Exception e) {
            log.error("获取图片列表失败: {}", e.getMessage());
            return ApiResponse.error(500, "获取图片列表失败: " + e.getMessage());
        }
    }

    @DeleteMapping("/image/{filename}")
    @ApiOperation("删除图片")
    public ApiResponse<String> deleteImage(@PathVariable String filename) {
        try {
            File file = new File(uploadPath, filename);
            if (file.exists() && file.delete()) {
                log.info("图片删除成功: {}", filename);
                return ApiResponse.success("图片删除成功");
            } else {
                return ApiResponse.error(404, "图片不存在");
            }
        } catch (Exception e) {
            log.error("图片删除失败: {}", e.getMessage());
            return ApiResponse.error(500, "图片删除失败: " + e.getMessage());
        }
    }
}
