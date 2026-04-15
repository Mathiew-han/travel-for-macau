package com.jcen.tem.vo;

import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
public class RouteVO {

    private String id;

    private String name;

    private String description;

    private List<AttractionVO> attractions;

    private String transportMode;

    private String strategy;

    private Double distance;

    private Long duration;

    private Integer attractionCount;

    private Integer viewCount;

    private Integer shareCount;

    private Boolean isPublic;

    private Date createTime;

    private Date updateTime;

    @Data
    public static class RouteStep {
        private Integer order;
        private String instruction;
        private Double distance;
        private Long duration;
    }
}
