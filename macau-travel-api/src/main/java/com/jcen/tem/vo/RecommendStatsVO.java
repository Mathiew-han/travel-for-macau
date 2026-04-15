package com.jcen.tem.vo;

import lombok.Data;

import java.util.Map;

/**
 * 推荐统计VO
 */
@Data
public class RecommendStatsVO {

    /**
     * 总推荐数
     */
    private Integer totalCount;

    /**
     * 室内景点数
     */
    private Integer indoorCount;

    /**
     * 室外景点数
     */
    private Integer outdoorCount;

    /**
     * 当前开放数
     */
    private Integer openNowCount;

    /**
     * 分类分布
     */
    private Map<String, Integer> categoryDistribution;

    /**
     * 预算分布
     */
    private Map<String, Integer> budgetDistribution;
}
