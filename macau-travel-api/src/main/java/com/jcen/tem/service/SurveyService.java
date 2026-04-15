package com.jcen.tem.service;

import com.jcen.tem.document.SurveyDocument;
import com.jcen.tem.document.UserDocument;
import com.jcen.tem.repository.SurveyRepository;
import com.jcen.tem.repository.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.*;

/**
 * 调查服务
 */
@Slf4j
@Service
public class SurveyService {

    @Resource
    private SurveyRepository surveyRepository;

    @Resource
    private UserRepository userRepository;

    /**
     * 提交调查问卷
     */
    public SurveyDocument submitSurvey(String userId, Map<String, Object> answers) {
        log.info("用户 {} 提交调查问卷", userId);

        // 解析答案
        List<String> categories = new ArrayList<>();
        List<String> tags = new ArrayList<>();
        String budgetPreference = "auto";

        // 处理旅行类型
        @SuppressWarnings("unchecked")
        List<String> travelTypes = (List<String>) answers.get("travel_type");
        if (travelTypes != null) {
            for (String type : travelTypes) {
                switch (type) {
                    case "文化历史":
                        categories.add("历史文化");
                        tags.add("历史");
                        break;
                    case "自然风光":
                        categories.add("公园");
                        tags.add("自然");
                        break;
                    case "购物美食":
                        categories.add("休闲购物");
                        tags.add("购物");
                        tags.add("美食");
                        break;
                    case "娱乐刺激":
                        categories.add("观光娱乐");
                        tags.add("刺激");
                        break;
                    case "休闲放松":
                        categories.add("休闲度假");
                        break;
                    case "亲子互动":
                        tags.add("亲子");
                        break;
                }
            }
        }

        // 处理预算偏好
        String budget = (String) answers.get("budget_preference");
        if (budget != null) {
            switch (budget) {
                case "经济实惠":
                    budgetPreference = "low";
                    break;
                case "适中消费":
                    budgetPreference = "medium";
                    break;
                case "高端体验":
                    budgetPreference = "high";
                    break;
                default:
                    budgetPreference = "auto";
            }
        }

        // 处理必去标签
        @SuppressWarnings("unchecked")
        List<String> mustHaveTags = (List<String>) answers.get("must_have_tags");
        if (mustHaveTags != null) {
            for (String tag : mustHaveTags) {
                switch (tag) {
                    case "世界遗产":
                        tags.add("世界遗产");
                        break;
                    case "地道美食":
                        tags.add("美食");
                        break;
                    case "特色表演":
                        tags.add("表演");
                        break;
                    case "夜景欣赏":
                        tags.add("夜景");
                        break;
                    case "宗教建筑":
                        categories.add("宗教文化");
                        break;
                    case "现代建筑":
                        tags.add("建筑");
                        break;
                    case "手信购物":
                        tags.add("购物");
                        break;
                }
            }
        }

        // 去重
        categories = new ArrayList<>(new LinkedHashSet<>(categories));
        tags = new ArrayList<>(new LinkedHashSet<>(tags));

        // 保存或更新调查记录
        Optional<SurveyDocument> existingSurvey = surveyRepository.findFirstByUserIdOrderBySubmitTimeDesc(userId);
        SurveyDocument survey;
        
        if (existingSurvey.isPresent()) {
            survey = existingSurvey.get();
            survey.setAnswers(answers);
            survey.setInterestCategories(categories);
            survey.setInterestTags(tags);
            survey.setBudgetPreference(budgetPreference);
            survey.setUpdateTime(new Date());
        } else {
            survey = new SurveyDocument();
            survey.setUserId(userId);
            survey.setSurveyId("interest_survey_v1");
            survey.setAnswers(answers);
            survey.setInterestCategories(categories);
            survey.setInterestTags(tags);
            survey.setBudgetPreference(budgetPreference);
            survey.setSubmitTime(new Date());
            survey.setUpdateTime(new Date());
        }

        surveyRepository.save(survey);

        // 更新用户偏好
        UserDocument user = userRepository.findById(userId).orElse(null);
        if (user != null) {
            user.setInterestCategories(categories);
            user.setInterestTags(tags);
            user.setBudgetPreference(budgetPreference);
            user.setUpdateTime(new Date());
            userRepository.save(user);
            log.info("用户 {} 偏好已更新", userId);
        }

        return survey;
    }

    /**
     * 获取用户的调查历史
     */
    public SurveyDocument getUserSurvey(String userId) {
        return surveyRepository.findFirstByUserIdOrderBySubmitTimeDesc(userId).orElse(null);
    }

    /**
     * 检查用户是否已完成调查
     */
    public boolean hasCompletedSurvey(String userId) {
        return surveyRepository.existsByUserId(userId);
    }
}
