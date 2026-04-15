package com.jcen.tem.vo;

import lombok.Data;

import java.util.List;
import java.util.Map;

/**
 * 用户兴趣调查问卷VO
 */
@Data
public class InterestSurveyVO {

    /**
     * 问卷ID
     */
    private String surveyId;

    /**
     * 问卷标题
     */
    private String title;

    /**
     * 问题列表
     */
    private List<SurveyQuestionVO> questions;

    /**
     * 分类选项
     */
    private List<String> categoryOptions;

    /**
     * 标签选项
     */
    private List<String> tagOptions;

    @Data
    public static class SurveyQuestionVO {
        /**
         * 问题ID
         */
        private String id;

        /**
         * 问题类型: single/multi/text
         */
        private String type;

        /**
         * 问题内容
         */
        private String question;

        /**
         * 选项列表
         */
        private List<String> options;

        /**
         * 权重（影响推荐算法）
         */
        private Integer weight;
    }
}
