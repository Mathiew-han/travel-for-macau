package com.jcen.tem.dto;

import lombok.Data;

@Data
public class FavoriteRequest {
    private String userId;

    private String attractionId;

    private String attractionName;

    private String favoriteId;

    private String visitStatus;

    private String notes;
}
