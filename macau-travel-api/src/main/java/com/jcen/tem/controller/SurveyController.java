package com.jcen.tem.controller;

import com.jcen.tem.document.SurveyDocument;
import com.jcen.tem.response.ApiResponse;
import com.jcen.tem.service.SurveyService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.util.Map;

/**
 * 调查问卷控制器
 */
@Slf4j
@RestController
@RequestMapping("/surveys")
@Api(tags = "调查问卷模块")
public class SurveyController {

    @Resource
    private SurveyService surveyService;

    @PostMapping("/submit")
    @ApiOperation("提交调查问卷")
    public ApiResponse<SurveyDocument> submitSurvey(
            @RequestBody Map<String, Object> answers,
            HttpServletRequest request) {
        try {
            String userId = getUserIdFromRequest(request);
            if (userId == null || userId.isEmpty()) {
                return ApiResponse.error(401, "请先登录");
            }
            
            SurveyDocument survey = surveyService.submitSurvey(userId, answers);
            return ApiResponse.success("提交成功", survey);
        } catch (Exception e) {
            log.error("提交调查问卷失败: {}", e.getMessage());
            return ApiResponse.error(400, "提交失败: " + e.getMessage());
        }
    }

    @GetMapping("/my")
    @ApiOperation("获取我的调查记录")
    public ApiResponse<SurveyDocument> getMySurvey(HttpServletRequest request) {
        try {
            String userId = getUserIdFromRequest(request);
            if (userId == null || userId.isEmpty()) {
                return ApiResponse.error(401, "请先登录");
            }
            
            SurveyDocument survey = surveyService.getUserSurvey(userId);
            if (survey == null) {
                return ApiResponse.error(404, "暂无调查记录");
            }
            return ApiResponse.success(survey);
        } catch (Exception e) {
            log.error("获取调查记录失败: {}", e.getMessage());
            return ApiResponse.error(400, "获取失败: " + e.getMessage());
        }
    }

    @GetMapping("/check")
    @ApiOperation("检查是否已完成调查")
    public ApiResponse<Boolean> checkSurveyStatus(HttpServletRequest request) {
        try {
            String userId = getUserIdFromRequest(request);
            if (userId == null || userId.isEmpty()) {
                return ApiResponse.error(401, "请先登录");
            }
            
            boolean hasCompleted = surveyService.hasCompletedSurvey(userId);
            return ApiResponse.success(hasCompleted);
        } catch (Exception e) {
            log.error("检查调查状态失败: {}", e.getMessage());
            return ApiResponse.error(400, "检查失败: " + e.getMessage());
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
}
