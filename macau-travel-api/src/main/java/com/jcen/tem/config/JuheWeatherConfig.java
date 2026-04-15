package com.jcen.tem.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "juhe.weather")
public class JuheWeatherConfig {

    private String apiKey;

    private String apiUrl;
}
