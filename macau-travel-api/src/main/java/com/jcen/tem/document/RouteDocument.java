package com.jcen.tem.document;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;
import java.util.List;

@Data
@Document(collection = "routes")
public class RouteDocument {

    @Id
    private String id;

    private String userId;

    private String name;

    private String description;

    private List<String> attractionIds;

    private String transportMode; // driving, walking

    private String strategy; // fastest, shortest, economical

    private Double distance; // 总距离（米）

    private Long duration; // 总时间（秒）

    private List<RouteStep> steps;

    private RoutePolyline polyline;

    private Integer viewCount; // 浏览次数

    private Integer shareCount; // 分享次数

    private Boolean isPublic; // 是否公开

    private Date createTime;

    private Date updateTime;

    private Boolean isDeleted;

    @Data
    public static class RouteStep {
        private Integer order;
        private String instruction;
        private Double distance;
        private Long duration;
        private String startLocation;
        private String endLocation;
    }

    @Data
    public static class RoutePolyline {
        private List<RoutePoint> points;
        private String color;
        private Integer width;

        @Data
        public static class RoutePoint {
            private Double longitude;
            private Double latitude;
        }
    }
}
