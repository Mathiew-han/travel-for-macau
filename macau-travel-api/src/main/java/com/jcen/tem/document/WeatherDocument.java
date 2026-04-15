package com.jcen.tem.document;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;

@Data
@Document(collection = "weather")
public class WeatherDocument {

    @Id
    private String id;

    @Indexed(unique = true)
    private String city;

    private String date;

    private String weatherCondition;

    private Double temperature;

    private String temperatureUnit;

    private Double humidity;

    private String windDirection;

    private Double windSpeed;

    private Date updateTime;

    private Date createTime;
}
