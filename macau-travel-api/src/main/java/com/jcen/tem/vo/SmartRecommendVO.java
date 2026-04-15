package com.jcen.tem.vo;

import lombok.Data;

import java.util.List;
import java.util.Map;

/**
 * 智能推荐结果VO
 */
@Data
public class SmartRecommendVO {

    /**
     * 推荐场景类型
     */
    private String sceneType;

    /**
     * 场景描述
     */
    private String sceneDescription;

    /**
     * 天气信息
     */
    private WeatherVO weather;

    /**
     * 当前时间
     */
    private String currentTime;

    /**
     * 各维度推荐列表
     */
    private Map<String, List<AttractionVO>> recommendations;

    /**
     * 预算对比方案
     */
    private BudgetComparisonVO budgetComparison;

    /**
     * 推荐统计
     */
    private RecommendStatsVO stats;

    /**
     * 用户偏好匹配度
     */
    private Double preferenceMatchScore;
}
