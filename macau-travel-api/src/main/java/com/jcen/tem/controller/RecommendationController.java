package com.jcen.tem.controller;

import com.jcen.tem.dto.SmartRecommendRequest;
import com.jcen.tem.response.ApiResponse;
import com.jcen.tem.service.RecommendationService;
import com.jcen.tem.vo.AttractionVO;
import com.jcen.tem.vo.BudgetComparisonVO;
import com.jcen.tem.vo.InterestSurveyVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 推荐模块控制器
 */
@Slf4j
@RestController
@RequestMapping("/recommendations")
@Api(tags = "推荐模块")
public class RecommendationController {

    @Resource
    private RecommendationService recommendationService;

    @GetMapping("/personalized")
    @ApiOperation("获取个性化推荐")
    public ApiResponse<List<AttractionVO>> getPersonalizedRecommendations(
            @ApiParam("数量限制") @RequestParam(defaultValue = "10") Integer limit,
            HttpServletRequest request) {
        try {
            // 从 Cookie 获取用户ID
            String userId = getUserIdFromRequest(request);
            
            if (userId == null) {
                // 未登录用户返回热门推荐
                log.info("未登录用户，返回热门推荐");
                return ApiResponse.success(recommendationService.getPopularRecommendations(limit, "week"));
            }
            
            // 已登录用户返回个性化推荐
            log.info("已登录用户 {}，返回个性化推荐", userId);
            return ApiResponse.success(recommendationService.getPersonalizedRecommendations(userId, limit));
        } catch (Exception e) {
            log.error("获取个性化推荐失败: {}", e.getMessage());
            return ApiResponse.error(400, "获取推荐失败: " + e.getMessage());
        }
    }

    @GetMapping("/weather-based")
    @ApiOperation("基于天气的推荐")
    public ApiResponse<List<AttractionVO>> getWeatherBasedRecommendations(
            @ApiParam("城市名称") @RequestParam(defaultValue = "澳门") String city,
            @ApiParam("数量限制") @RequestParam(defaultValue = "6") Integer limit) {
        try {
            return ApiResponse.success(recommendationService.getWeatherBasedRecommendations(city, limit));
        } catch (Exception e) {
            log.error("获取天气推荐失败: {}", e.getMessage());
            return ApiResponse.error(400, "获取推荐失败: " + e.getMessage());
        }
    }

    @GetMapping("/contextual")
    @ApiOperation("情景化推荐（天气/兴趣/开放时间/预算）")
    public ApiResponse<List<AttractionVO>> getContextualRecommendations(
            @ApiParam("城市名称") @RequestParam(defaultValue = "澳门") String city,
            @ApiParam("数量限制") @RequestParam(defaultValue = "8") Integer limit,
            @ApiParam("预算偏好：low/medium/high/auto") @RequestParam(required = false) String budget,
            HttpServletRequest request) {
        try {
            String userId = getUserIdFromRequest(request);
            return ApiResponse.success(recommendationService.getContextualRecommendations(userId, city, limit, budget));
        } catch (Exception e) {
            log.error("获取情景化推荐失败: {}", e.getMessage());
            return ApiResponse.error(400, "获取推荐失败: " + e.getMessage());
        }
    }

    @GetMapping("/category-based")
    @ApiOperation("基于分类的推荐")
    public ApiResponse<List<AttractionVO>> getCategoryBasedRecommendations(
            @ApiParam("用户ID") @RequestParam String userId,
            @ApiParam("数量限制") @RequestParam(defaultValue = "8") Integer limit) {
        try {
            return ApiResponse.success(recommendationService.getCategoryBasedRecommendations(userId, limit));
        } catch (Exception e) {
            log.error("获取分类推荐失败: {}", e.getMessage());
            return ApiResponse.error(400, "获取推荐失败: " + e.getMessage());
        }
    }

    @GetMapping("/similar")
    @ApiOperation("相似景点推荐")
    public ApiResponse<List<AttractionVO>> getSimilarAttractions(
            @ApiParam("景点ID") @RequestParam String attractionId,
            @ApiParam("数量限制") @RequestParam(defaultValue = "5") Integer limit) {
        try {
            return ApiResponse.success(recommendationService.getSimilarAttractions(attractionId, limit));
        } catch (Exception e) {
            log.error("获取相似景点推荐失败: {}", e.getMessage());
            return ApiResponse.error(400, "获取推荐失败: " + e.getMessage());
        }
    }

    @GetMapping("/popular")
    @ApiOperation("获取热门推荐")
    public ApiResponse<List<AttractionVO>> getPopularRecommendations(
            @ApiParam("数量限制") @RequestParam(defaultValue = "10") Integer limit,
            @ApiParam("时间范围") @RequestParam(defaultValue = "week") String timeRange) {
        try {
            return ApiResponse.success(recommendationService.getPopularRecommendations(limit, timeRange));
        } catch (Exception e) {
            log.error("获取热门推荐失败: {}", e.getMessage());
            return ApiResponse.error(400, "获取推荐失败: " + e.getMessage());
        }
    }

    @GetMapping("/new")
    @ApiOperation("获取最新推荐")
    public ApiResponse<List<AttractionVO>> getNewRecommendations(
            @ApiParam("数量限制") @RequestParam(defaultValue = "10") Integer limit) {
        try {
            return ApiResponse.success(recommendationService.getNewRecommendations(limit));
        } catch (Exception e) {
            log.error("获取最新推荐失败: {}", e.getMessage());
            return ApiResponse.error(400, "获取推荐失败: " + e.getMessage());
        }
    }

    @GetMapping("/district-based")
    @ApiOperation("基于区域的推荐")
    public ApiResponse<List<AttractionVO>> getDistrictBasedRecommendations(
            @ApiParam("用户ID") @RequestParam String userId,
            @ApiParam("数量限制") @RequestParam(defaultValue = "8") Integer limit) {
        try {
            return ApiResponse.success(recommendationService.getDistrictBasedRecommendations(userId, limit));
        } catch (Exception e) {
            log.error("获取区域推荐失败: {}", e.getMessage());
            return ApiResponse.error(400, "获取推荐失败: " + e.getMessage());
        }
    }

    @GetMapping("/mixed")
    @ApiOperation("获取混合推荐（综合多种推荐算法）")
    public ApiResponse<Map<String, Object>> getMixedRecommendations(
            @ApiParam("数量限制") @RequestParam(defaultValue = "10") Integer limit,
            HttpServletRequest request) {
        try {
            String userId = getUserIdFromRequest(request);
            Map<String, Object> result = recommendationService.getMixedRecommendations(userId, limit);
            return ApiResponse.success(result);
        } catch (Exception e) {
            log.error("获取混合推荐失败: {}", e.getMessage());
            return ApiResponse.error(400, "获取推荐失败: " + e.getMessage());
        }
    }

    @PostMapping("/feedback")
    @ApiOperation("推荐反馈")
    public ApiResponse<Boolean> submitFeedback(
            @ApiParam("用户ID") @RequestParam(required = false) String userId,
            @ApiParam("景点ID") @RequestParam(required = false) String attractionId,
            @ApiParam("反馈类型：like/dislike/view") @RequestParam(required = false) String feedbackType,
            @RequestBody(required = false) Map<String, String> body,
            HttpServletRequest request) {
        try {
            if (body != null) {
                userId = body.getOrDefault("userId", userId);
                attractionId = body.getOrDefault("attractionId", attractionId);
                feedbackType = body.getOrDefault("feedbackType", feedbackType);
            }

            if (userId == null || attractionId == null || feedbackType == null) {
                return ApiResponse.error(400, "参数不完整");
            }

            boolean result = recommendationService.submitFeedback(userId, attractionId, feedbackType);
            return ApiResponse.success("反馈提交成功", result);
        } catch (Exception e) {
            log.error("提交推荐反馈失败: {}", e.getMessage());
            return ApiResponse.error(400, "提交反馈失败: " + e.getMessage());
        }
    }

    @GetMapping("/history")
    @ApiOperation("获取推荐历史")
    public ApiResponse<List<AttractionVO>> getRecommendationHistory(
            @ApiParam("用户ID") @RequestParam String userId,
            @ApiParam("数量限制") @RequestParam(defaultValue = "20") Integer limit) {
        try {
            return ApiResponse.success(recommendationService.getRecommendationHistory(userId, limit));
        } catch (Exception e) {
            log.error("获取推荐历史失败: {}", e.getMessage());
            return ApiResponse.error(400, "获取推荐失败: " + e.getMessage());
        }
    }

    /**
     * 从请求中获取用户ID
     */
    private String getUserIdFromRequest(HttpServletRequest request) {
        String headerUserId = request.getHeader("X-User-Id");
        if (headerUserId != null && !headerUserId.isEmpty()) {
            return headerUserId;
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

    // ==================== 新增接口 ====================

    @GetMapping("/budget-comparison")
    @ApiOperation("获取预算对比方案（经济/适中/豪华三档）")
    public ApiResponse<BudgetComparisonVO> getBudgetComparison(
            @ApiParam("城市名称") @RequestParam(defaultValue = "澳门") String city,
            @ApiParam("每档数量") @RequestParam(defaultValue = "5") Integer limit,
            HttpServletRequest request) {
        try {
            String userId = getUserIdFromRequest(request);
            log.info("获取预算对比方案 - 用户: {}, 城市: {}", userId, city);
            return ApiResponse.success(recommendationService.getBudgetComparison(userId, city, limit));
        } catch (Exception e) {
            log.error("获取预算对比方案失败: {}", e.getMessage());
            return ApiResponse.error(400, "获取预算对比失败: " + e.getMessage());
        }
    }

    @GetMapping("/interest-survey")
    @ApiOperation("获取兴趣调查问卷")
    public ApiResponse<InterestSurveyVO> getInterestSurvey() {
        try {
            return ApiResponse.success(recommendationService.getInterestSurvey());
        } catch (Exception e) {
            log.error("获取兴趣调查问卷失败: {}", e.getMessage());
            return ApiResponse.error(400, "获取问卷失败: " + e.getMessage());
        }
    }

    @PostMapping("/interest-survey")
    @ApiOperation("提交兴趣调查问卷并更新用户偏好")
    public ApiResponse<Boolean> submitInterestSurvey(
            @RequestBody Map<String, Object> answers,
            HttpServletRequest request) {
        try {
            String userId = getUserIdFromRequest(request);
            if (userId == null) {
                return ApiResponse.error(401, "请先登录");
            }
            boolean result = recommendationService.submitInterestSurvey(userId, answers);
            if (result) {
                return ApiResponse.success("偏好设置成功", true);
            } else {
                return ApiResponse.error(400, "设置失败");
            }
        } catch (Exception e) {
            log.error("提交兴趣调查失败: {}", e.getMessage());
            return ApiResponse.error(400, "提交失败: " + e.getMessage());
        }
    }

    @GetMapping("/by-conditions")
    @ApiOperation("多条件筛选推荐（天气+预算+开放时间+类型+距离）")
    public ApiResponse<List<AttractionVO>> getRecommendationsByConditions(
            @ApiParam("城市") @RequestParam(defaultValue = "澳门") String city,
            @ApiParam("预算: low/medium/high/all") @RequestParam(defaultValue = "all") String budget,
            @ApiParam("场地: indoor/outdoor/auto") @RequestParam(defaultValue = "auto") String venueType,
            @ApiParam("分类筛选，多个用逗号分隔") @RequestParam(required = false) String categories,
            @ApiParam("只返回开放中") @RequestParam(defaultValue = "false") Boolean openNow,
            @ApiParam("数量") @RequestParam(defaultValue = "10") Integer limit,
            @ApiParam("用户经度") @RequestParam(required = false) Double longitude,
            @ApiParam("用户纬度") @RequestParam(required = false) Double latitude,
            HttpServletRequest request) {
        try {
            String userId = getUserIdFromRequest(request);

            // 解析分类参数
            List<String> categoryList = null;
            if (categories != null && !categories.isEmpty()) {
                categoryList = java.util.Arrays.asList(categories.split(","));
            }

            // 构建请求DTO
            SmartRecommendRequest req = new SmartRecommendRequest();
            req.setCity(city);
            req.setBudget(budget);
            req.setVenueType(venueType);
            req.setCategories(categoryList);
            req.setOpenNow(openNow);
            req.setLimit(limit);
            req.setLongitude(longitude);
            req.setLatitude(latitude);

            // 调用推荐服务（包含距离计算）
            List<AttractionVO> result = recommendationService.getContextualRecommendationsWithDistance(
                    userId, city, limit * 2, budget, longitude, latitude);

            // 额外筛选（分类、室内/外、开放时间）
            final List<String> finalCategoryList = categoryList;
            result = result.stream()
                    .filter(a -> {
                        if (finalCategoryList != null && !finalCategoryList.isEmpty()) {
                            return finalCategoryList.contains(a.getCategory());
                        }
                        return true;
                    })
                    .filter(a -> {
                        if ("indoor".equals(venueType)) {
                            return Boolean.TRUE.equals(a.getIndoor());
                        } else if ("outdoor".equals(venueType)) {
                            return Boolean.FALSE.equals(a.getIndoor());
                        }
                        return true;
                    })
                    .filter(a -> {
                        if (openNow) {
                            return Boolean.TRUE.equals(a.getIsOpenNow());
                        }
                        return true;
                    })
                    .limit(limit)
                    .collect(Collectors.toList());

            return ApiResponse.success(result);
        } catch (Exception e) {
            log.error("多条件筛选推荐失败: {}", e.getMessage());
            return ApiResponse.error(400, "获取推荐失败: " + e.getMessage());
        }
    }
}
