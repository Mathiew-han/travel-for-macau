package com.jcen.tem.vo;

import lombok.Data;

import java.util.List;

/**
 * 预算对比方案VO
 */
@Data
public class BudgetComparisonVO {

    /**
     * 经济版方案（免费-30澳门元）
     */
    private BudgetPlanVO economyPlan;

    /**
     * 适中版方案（30-80澳门元）
     */
    private BudgetPlanVO standardPlan;

    /**
     * 豪华版方案（80+澳门元）
     */
    private BudgetPlanVO luxuryPlan;

    @Data
    public static class BudgetPlanVO {
        /**
         * 方案类型: economy/standard/luxury
         */
        private String type;

        /**
         * 方案名称
         */
        private String name;

        /**
         * 价格区间描述
         */
        private String priceRange;

        /**
         * 推荐景点列表
         */
        private List<AttractionVO> attractions;

        /**
         * 预计总花费
         */
        private String estimatedTotal;

        /**
         * 方案特点
         */
        private List<String> features;

        /**
         * 适合人群
         */
        private String suitableFor;
    }
}
