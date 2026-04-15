package com.jcen.tem.controller;

import com.jcen.tem.dto.RoutePlanRequest;
import com.jcen.tem.response.ApiResponse;
import com.jcen.tem.service.RouteService;
import com.jcen.tem.vo.RouteVO;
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
@RequestMapping("/routes")
@Api(tags = "路线规划模块")
public class RouteController {

    @Resource
    private RouteService routeService;

    @PostMapping("/plan")
    @ApiOperation("规划路线")
    public ApiResponse<Map<String, Object>> planRoute(@RequestBody RoutePlanRequest request) {
        try {
            Map<String, Object> result = routeService.planRoute(request);
            return ApiResponse.success(result);
        } catch (Exception e) {
            return ApiResponse.error(400, e.getMessage());
        }
    }

    @PostMapping("/save")
    @ApiOperation("保存路线")
    public ApiResponse<Boolean> saveRoute(@RequestBody RoutePlanRequest.SaveRouteRequest request) {
        try {
            Boolean result = routeService.saveRoute(request);
            return ApiResponse.success(result);
        } catch (Exception e) {
            return ApiResponse.error(400, e.getMessage());
        }
    }

    @GetMapping("/user/{userId}")
    @ApiOperation("获取用户的路线列表")
    public ApiResponse<List<RouteVO>> getUserRoutes(
            @ApiParam("用户ID") @PathVariable String userId) {
        try {
            List<RouteVO> routes = routeService.getUserRoutes(userId);
            return ApiResponse.success(routes);
        } catch (Exception e) {
            return ApiResponse.error(400, e.getMessage());
        }
    }

    @GetMapping("/{routeId}")
    @ApiOperation("获取路线详情")
    public ApiResponse<RouteVO> getRouteDetail(
            @ApiParam("路线ID") @PathVariable String routeId) {
        try {
            RouteVO route = routeService.getRouteDetail(routeId);
            return ApiResponse.success(route);
        } catch (Exception e) {
            return ApiResponse.error(400, e.getMessage());
        }
    }

    @PutMapping("/{routeId}")
    @ApiOperation("更新路线")
    public ApiResponse<Boolean> updateRoute(
            @ApiParam("路线ID") @PathVariable String routeId,
            @RequestBody RoutePlanRequest.UpdateRouteRequest request) {
        try {
            Boolean result = routeService.updateRoute(routeId, request);
            return ApiResponse.success(result);
        } catch (Exception e) {
            return ApiResponse.error(400, e.getMessage());
        }
    }

    @DeleteMapping("/{routeId}")
    @ApiOperation("删除路线")
    public ApiResponse<Boolean> deleteRoute(
            @ApiParam("路线ID") @PathVariable String routeId) {
        try {
            Boolean result = routeService.deleteRoute(routeId);
            return ApiResponse.success(result);
        } catch (Exception e) {
            return ApiResponse.error(400, e.getMessage());
        }
    }

    @PostMapping("/{routeId}/share")
    @ApiOperation("分享路线")
    public ApiResponse<Boolean> shareRoute(
            @ApiParam("路线ID") @PathVariable String routeId) {
        try {
            Boolean result = routeService.shareRoute(routeId);
            return ApiResponse.success(result);
        } catch (Exception e) {
            return ApiResponse.error(400, e.getMessage());
        }
    }

    @GetMapping("/popular")
    @ApiOperation("获取热门路线")
    public ApiResponse<List<RouteVO>> getPopularRoutes(
            @ApiParam("数量限制") @RequestParam(defaultValue = "10") Integer limit) {
        try {
            List<RouteVO> routes = routeService.getPopularRoutes(limit);
            return ApiResponse.success(routes);
        } catch (Exception e) {
            return ApiResponse.error(400, e.getMessage());
        }
    }

    @GetMapping("/search")
    @ApiOperation("搜索路线")
    public ApiResponse<List<RouteVO>> searchRoutes(
            @ApiParam("关键词") @RequestParam String keyword) {
        try {
            List<RouteVO> routes = routeService.searchRoutes(keyword);
            return ApiResponse.success(routes);
        } catch (Exception e) {
            return ApiResponse.error(400, e.getMessage());
        }
    }
}
