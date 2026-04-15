package com.jcen.tem.vo;

import lombok.Data;

@Data
public class WeatherVO {
    private String city;

    private String date;

    private String weatherCondition;

    private Double temperature;

    private String temperatureUnit;

    private Double humidity;

    private String windDirection;

    private Double windSpeed;

    private String updateTime;

    private String travelAdvice;

    private Boolean goodForOutdoor;
}
