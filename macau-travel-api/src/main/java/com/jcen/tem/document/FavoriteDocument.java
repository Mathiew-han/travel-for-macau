package com.jcen.tem.document;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.index.CompoundIndexes;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;

@Data
@Document(collection = "favorites")
@CompoundIndexes({
    @CompoundIndex(name = "user_attraction_idx", def = "{'userId': 1, 'attractionId': 1}", unique = true)
})
public class FavoriteDocument {

    @Id
    private String id;

    @Indexed
    private String userId;

    @Indexed
    private String attractionId;

    private String attractionName;

    private Date createTime;

    private Date updateTime;

    private String visitStatus;

    private Date visitTime;

    private String notes;
}
