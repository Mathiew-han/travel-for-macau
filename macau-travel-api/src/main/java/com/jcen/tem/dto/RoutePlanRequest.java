package com.jcen.tem.dto;

import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
public class RoutePlanRequest {

    private String userId;

    private List<String> attractionIds;

    private String transportMode; // driving, walking

    private String strategy; // fastest, shortest, economical

    private String routeMode; // simple, multi

    // 简单路线规划（点对点）
    private Map<String, Object> startPoint;

    private Map<String, Object> endPoint;

    @Data
    public static class SaveRouteRequest {
        private String userId;
        private String name;
        private String description;
        private List<String> attractionIds;
        private String transportMode;
        private String strategy;
        private Double distance;
        private Long duration;
        private Object routeData;
        private Boolean isPublic;
    }

    @Data
    public static class UpdateRouteRequest {
        private String name;
        private String description;
        private Boolean isPublic;
    }
}
