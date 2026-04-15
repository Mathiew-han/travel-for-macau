package com.jcen.tem.document;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;
import java.util.Map;

/**
 * 用户调查记录文档
 */
@Data
@Document(collection = "surveys")
public class SurveyDocument {

    @Id
    private String id;

    @Indexed
    private String userId;

    /**
     * 问卷ID
     */
    private String surveyId;

    /**
     * 答案内容
     */
    private Map<String, Object> answers;

    /**
     * 解析后的兴趣分类
     */
    private java.util.List<String> interestCategories;

    /**
     * 解析后的兴趣标签
     */
    private java.util.List<String> interestTags;

    /**
     * 预算偏好
     */
    private String budgetPreference;

    /**
     * 提交时间
     */
    private Date submitTime;

    /**
     * 更新时间
     */
    private Date updateTime;
}
