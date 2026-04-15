package com.jcen.tem.document;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;

@Data
@Document(collection = "attractions")
public class AttractionDocument {

    @Id
    private String id;

    @Indexed
    private String name;

    private String nameEn;

    private String description;

    private String district;

    private String address;

    private Double longitude;

    private Double latitude;

    private Integer popularity;

    private String image;

    private String images;

    private String category;

    private String tags;

    private Boolean indoor;

    private String openingHours;

    private String openingRemarks;

    private String admissionFee;

    private String facilities;

    private String contactPhone;

    private String website;

    private Boolean recommended;

    private String userId;

    private Date createTime;

    private Date updateTime;

    private Boolean isDeleted;
}
