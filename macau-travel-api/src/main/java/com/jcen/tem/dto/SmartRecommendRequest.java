package com.jcen.tem.dto;

import lombok.Data;

import java.util.List;

/**
 * 智能推荐请求DTO
 */
@Data
public class SmartRecommendRequest {

    /**
     * 推荐模式：smart/weather/budget/interest/time
     */
    private String mode = "smart";

    /**
     * 城市名称
     */
    private String city = "澳门";

    /**
     * 数量限制
     */
    private Integer limit = 8;

    /**
     * 预算偏好: low/medium/high/all
     */
    private String budget = "all";

    /**
     * 强制室内/室外：indoor/outdoor/all
     */
    private String venueType = "auto";

    /**
     * 特定分类筛选
     */
    private List<String> categories;

    /**
     * 是否只返回当前开放的景点
     */
    private Boolean openNow = false;

    /**
     * 排序方式: match/popularity/distance
     */
    private String sortBy = "match";

    private Double longitude;

    private Double latitude;
}
