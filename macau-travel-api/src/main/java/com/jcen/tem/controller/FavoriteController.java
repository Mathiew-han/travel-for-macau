package com.jcen.tem.controller;

import com.jcen.tem.dto.FavoriteRequest;
import com.jcen.tem.response.ApiResponse;
import com.jcen.tem.service.FavoriteService;
import com.jcen.tem.vo.AttractionVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/favorites")
@Api(tags = "收藏模块")
public class FavoriteController {

    @Resource
    private FavoriteService favoriteService;

    @PostMapping("/add")
    @ApiOperation("添加收藏")
    public ApiResponse<Boolean> addFavorite(@RequestBody FavoriteRequest request) {
        return ApiResponse.success(favoriteService.addFavorite(request.getUserId(), request.getAttractionId()));
    }

    @PostMapping("/remove")
    @ApiOperation("取消收藏")
    public ApiResponse<Boolean> removeFavorite(@RequestBody FavoriteRequest request) {
        return ApiResponse.success(favoriteService.removeFavorite(request.getUserId(), request.getAttractionId()));
    }

    @GetMapping("/user/{userId}")
    @ApiOperation("获取用户收藏列表")
    public ApiResponse<List<AttractionVO>> getUserFavorites(
            @ApiParam("用户ID") @PathVariable String userId) {
        return ApiResponse.success(favoriteService.getUserFavorites(userId));
    }

    @GetMapping("/check")
    @ApiOperation("检查是否已收藏")
    public ApiResponse<Boolean> isFavorite(
            @ApiParam("用户ID") @RequestParam String userId,
            @ApiParam("景点ID") @RequestParam String attractionId) {
        return ApiResponse.success(favoriteService.isFavorite(userId, attractionId));
    }

    @PostMapping("/status")
    @ApiOperation("更新游览状态")
    public ApiResponse<Boolean> updateVisitStatus(@RequestBody FavoriteRequest request) {
        return ApiResponse.success(favoriteService.updateVisitStatus(request.getUserId(), request.getAttractionId(), request.getVisitStatus()));
    }

    @PutMapping("/update")
    @ApiOperation("更新收藏（游览状态和笔记）")
    public ApiResponse<Boolean> updateFavorite(@RequestBody FavoriteRequest request) {
        return ApiResponse.success(favoriteService.updateFavorite(request));
    }

    @GetMapping
    @ApiOperation("分页查询收藏列表")
    public ApiResponse<Map<String, Object>> getFavoritesPage(
            @ApiParam("用户ID") @RequestParam String userId,
            @ApiParam("页码") @RequestParam(defaultValue = "1") Integer page,
            @ApiParam("每页数量") @RequestParam(defaultValue = "10") Integer pageSize,
            @ApiParam("游览状态筛选") @RequestParam(required = false) String visitStatus,
            @ApiParam("排序方式") @RequestParam(defaultValue = "created_at_desc") String sort) {
        return ApiResponse.success(favoriteService.getFavoritesPage(userId, page, pageSize, visitStatus, sort));
    }
}
