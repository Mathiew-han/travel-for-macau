package com.jcen.tem.dto;

import lombok.Data;

import java.util.List;

@Data
public class UserPreferenceRequest {
    private List<String> categories;

    private List<String> tags;

    /**
     * 预算偏好: low/medium/high/auto
     */
    private String budgetPreference;
}
