package com.jcen.tem.controller;

import com.jcen.tem.response.ApiResponse;
import com.jcen.tem.service.AttractionService;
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
@RequestMapping("/attractions")
@Api(tags = "景点模块")
public class AttractionController {

    @Resource
    private AttractionService attractionService;

    @GetMapping
    @ApiOperation("获取所有景点")
    public ApiResponse<List<AttractionVO>> getAllAttractions() {
        return ApiResponse.success(attractionService.getAllAttractions());
    }

    @GetMapping("/popular")
    @ApiOperation("获取热门景点")
    public ApiResponse<List<AttractionVO>> getPopularAttractions(
            @ApiParam("数量限制") @RequestParam(defaultValue = "6") Integer limit) {
        return ApiResponse.success(attractionService.getPopularAttractions(limit));
    }

    @GetMapping("/{id}")
    @ApiOperation("获取景点详情")
    public ApiResponse<AttractionVO> getAttractionById(
            @ApiParam("景点ID") @PathVariable String id) {
        return ApiResponse.success(attractionService.getAttractionById(id));
    }

    @GetMapping("/category/{category}")
    @ApiOperation("按分类获取景点")
    public ApiResponse<List<AttractionVO>> getAttractionsByCategory(
            @ApiParam("分类") @PathVariable String category) {
        return ApiResponse.success(attractionService.getAttractionsByCategory(category));
    }

    @GetMapping("/indoor")
    @ApiOperation("获取室内/室外景点")
    public ApiResponse<List<AttractionVO>> getIndoorAttractions(
            @ApiParam("是否室内") @RequestParam Boolean isIndoor) {
        return ApiResponse.success(attractionService.getIndoorAttractions(isIndoor));
    }

    @GetMapping("/weather")
    @ApiOperation("根据天气推荐景点")
    public ApiResponse<List<AttractionVO>> getAttractionsByWeather(
            @ApiParam("天气状况") @RequestParam String weatherCondition,
            @ApiParam("数量限制") @RequestParam(defaultValue = "6") Integer limit) {
        return ApiResponse.success(attractionService.getAttractionsByWeather(weatherCondition, limit));
    }

    @GetMapping("/district/{district}")
    @ApiOperation("按区域获取景点")
    public ApiResponse<List<AttractionVO>> getAttractionsByDistrict(
            @ApiParam("区域") @PathVariable String district) {
        return ApiResponse.success(attractionService.getAttractionsByDistrict(district));
    }

    @GetMapping("/search")
    @ApiOperation("搜索景点")
    public ApiResponse<List<AttractionVO>> searchAttractions(
            @ApiParam("关键词") @RequestParam(required = false) String keyword,
            @ApiParam("区域") @RequestParam(required = false) String district,
            @ApiParam("分类") @RequestParam(required = false) String category) {
        return ApiResponse.success(attractionService.searchAttractions(keyword, district, category));
    }

    @PutMapping("/{id}")
    @ApiOperation("更新景点信息")
    public ApiResponse<Boolean> updateAttraction(
            @ApiParam("景点ID") @PathVariable String id,
            @RequestBody Map<String, Object> updateData) {
        try {
            return ApiResponse.success(attractionService.updateAttraction(id, updateData));
        } catch (Exception e) {
            return ApiResponse.error(400, "更新失败: " + e.getMessage());
        }
    }

    @GetMapping("/page")
    @ApiOperation("分页查询景点")
    public ApiResponse<java.util.Map<String, Object>> getAttractionsPage(
            @ApiParam("关键词") @RequestParam(required = false) String keyword,
            @ApiParam("分类") @RequestParam(required = false) String category,
            @ApiParam("区域") @RequestParam(required = false) String district,
            @ApiParam("是否室内") @RequestParam(required = false) Boolean indoor,
            @ApiParam("排序") @RequestParam(defaultValue = "popularity_desc") String sort,
            @ApiParam("页码") @RequestParam(defaultValue = "1") Integer page,
            @ApiParam("每页数量") @RequestParam(defaultValue = "10") Integer pageSize,
            @ApiParam("用户ID") @RequestHeader(required = false) String userId) {
        return ApiResponse.success(attractionService.getAttractionsPage(keyword, category, district, indoor, sort, page, pageSize, userId));
    }
}
