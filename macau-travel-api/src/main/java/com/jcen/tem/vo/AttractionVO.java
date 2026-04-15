package com.jcen.tem.vo;

import lombok.Data;

import java.util.List;

@Data
public class AttractionVO {
    private String id;

    private String name;

    private String nameEn;

    private String description;

    private String district;

    private String address;

    private Double longitude;

    private Double latitude;

    private Integer popularity;

    private String image;

    private List<String> images;

    private String category;

    private List<String> tags;

    private Boolean indoor;

    private String openingHours;

    private String openingRemarks;

    private String admissionFee;

    private String facilities;

    private String contactPhone;

    private String website;

    private Boolean recommended;

    private Boolean isFavorite;

    private String visitStatus;

    private java.util.Date created_at;

    // 动态计算字段
    private String priceLevel;

    private Boolean isOpenNow;

    private java.util.List<String> recommendationReasons;

    // 推荐相关字段
    private Double matchScore;

    private String recommendationType;

    private Double recommendationWeight;

    private Double similarityScore;
}
