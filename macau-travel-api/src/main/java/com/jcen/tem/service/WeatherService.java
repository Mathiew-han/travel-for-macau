package com.jcen.tem.service;

import cn.hutool.http.HttpUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.jcen.tem.config.JuheWeatherConfig;
import com.jcen.tem.document.WeatherDocument;
import com.jcen.tem.repository.WeatherRepository;
import com.jcen.tem.vo.WeatherVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
public class WeatherService {

    @Resource
    private WeatherRepository weatherRepository;

    @Resource
    private MongoTemplate mongoTemplate;

    @Resource
    private JuheWeatherConfig juheWeatherConfig;

    public WeatherVO getMacauWeather() {
        return getCurrentWeather("澳门");
    }

    public WeatherVO getCurrentWeather(String city) {
        WeatherDocument weather = weatherRepository.findTopByCityOrderByUpdateTimeDesc(city);
        if (weather == null) {
            weather = fetchWeatherFromAPI(city);
            if (weather != null) {
                weatherRepository.save(weather);
            } else {
                weather = createDefaultWeather(city);
                weatherRepository.save(weather);
            }
        }
        return convertToVO(weather);
    }

    public List<WeatherVO> getForecast(String city, Integer days) {
        JSONObject response = callJuheAPI(city);
        if (response == null || response.getInt("error_code") != 0) {
            log.error("获取天气预报失败，返回测试数据");
            return createMacauTestForecast(days);
        }

        JSONObject result = response.getJSONObject("result");
        if (result == null) {
            log.error("天气预报数据结果为空，返回测试数据");
            return createMacauTestForecast(days);
        }

        List<JSONObject> futureList = result.getBeanList("future", JSONObject.class);
        if (futureList == null || futureList.isEmpty()) {
            log.error("天气预报列表为空，返回测试数据");
            return createMacauTestForecast(days);
        }

        return futureList.stream()
                .limit(days)
                .map(future -> {
                    WeatherDocument doc = new WeatherDocument();
                    doc.setCity(city);
                    doc.setDate(future.getStr("date"));
                    doc.setWeatherCondition(future.getStr("weather"));
                    doc.setHumidity(0.0);
                    doc.setWindDirection(future.getStr("direct"));
                    doc.setWindSpeed(0.0);

                    String temperature = future.getStr("temperature");
                    if (temperature != null && temperature.contains("/")) {
                        String[] temps = temperature.split("/");
                        if (temps.length > 1) {
                            try {
                                double maxTemp = Double.parseDouble(temps[1].replace("℃", ""));
                                doc.setTemperature(maxTemp);
                            } catch (NumberFormatException e) {
                                doc.setTemperature(25.0);
                            }
                        }
                    }

                    doc.setCreateTime(new Date());
                    doc.setUpdateTime(new Date());
                    return convertToVO(doc);
                })
                .collect(java.util.stream.Collectors.toList());
    }

    /**
     * 创建澳门测试天气预报数据
     */
    private List<WeatherVO> createMacauTestForecast(Integer days) {
        List<WeatherVO> forecast = new java.util.ArrayList<>();
        String[] conditions = {"晴", "多云", "阴", "小雨"};
        double[] temps = {26.0, 25.0, 24.0, 23.0, 22.0};
        
        for (int i = 0; i < Math.min(days, 5); i++) {
            WeatherDocument doc = new WeatherDocument();
            doc.setCity("澳门");
            doc.setDate(cn.hutool.core.date.DateUtil.format(
                new Date(System.currentTimeMillis() + i * 24 * 60 * 60 * 1000), 
                "yyyy-MM-dd"
            ));
            doc.setWeatherCondition(conditions[i % conditions.length]);
            doc.setTemperature(temps[i % temps.length]);
            doc.setHumidity(60.0 + i * 5);
            doc.setWindDirection("东风");
            doc.setWindSpeed(3.0);
            doc.setCreateTime(new Date());
            doc.setUpdateTime(new Date());
            
            forecast.add(convertToVO(doc));
        }
        
        log.info("使用澳门测试天气预报数据，原因：API 调用失败或异常");
        return forecast;
    }

    public WeatherVO getTravelAdvice(String city) {
        WeatherVO vo = getCurrentWeather(city);
        vo.setTravelAdvice(generateTravelAdvice(vo));
        vo.setGoodForOutdoor(isGoodForOutdoor(vo));
        return vo;
    }

    public boolean updateWeatherData(String city) {
        try {
            WeatherDocument weather = fetchWeatherFromAPI(city);
            if (weather != null) {
                weatherRepository.save(weather);
                return true;
            }
            return false;
        } catch (Exception e) {
            log.error("更新天气数据失败: {}", e.getMessage());
            return false;
        }
    }

    private WeatherDocument createDefaultWeather(String city) {
        WeatherDocument weather = new WeatherDocument();
        weather.setCity(city);
        weather.setDate(cn.hutool.core.date.DateUtil.today());
        weather.setWeatherCondition("晴");
        weather.setTemperature(25.0);
        weather.setTemperatureUnit("°C");
        weather.setHumidity(60.0);
        weather.setWindDirection("东风");
        weather.setWindSpeed(3.0);
        weather.setCreateTime(new Date());
        weather.setUpdateTime(new Date());
        return weather;
    }

    private WeatherDocument fetchWeatherFromAPI(String city) {
        try {
            JSONObject response = callJuheAPI(city);
            if (response == null || response.getInt("error_code") != 0) {
                log.error("调用聚合数据天气API失败: {}", response != null ? response.getStr("reason") : "无响应");
                // API 调用失败时返回测试数据
                return createMacauTestWeather(city);
            }

            JSONObject result = response.getJSONObject("result");
            if (result == null) {
                log.error("天气数据结果为空");
                return createMacauTestWeather(city);
            }

            JSONObject realtime = result.getJSONObject("realtime");
            if (realtime == null) {
                log.error("实时天气数据为空");
                return createMacauTestWeather(city);
            }

            WeatherDocument weather = new WeatherDocument();
            weather.setCity(result.getStr("city"));
            weather.setDate(cn.hutool.core.date.DateUtil.today());
            weather.setWeatherCondition(realtime.getStr("info"));
            weather.setTemperature(parseTemperature(realtime.getStr("temperature")));
            weather.setTemperatureUnit("°C");
            weather.setHumidity(parseHumidity(realtime.getStr("humidity")));
            weather.setWindDirection(realtime.getStr("direct"));
            weather.setWindSpeed(parseWindSpeed(realtime.getStr("power")));
            weather.setCreateTime(new Date());
            weather.setUpdateTime(new Date());

            return weather;
        } catch (Exception e) {
            log.error("获取天气数据异常: {}", e.getMessage(), e);
            // 异常时返回测试数据
            return createMacauTestWeather(city);
        }
    }

    /**
     * 创建澳门测试天气数据
     */
    private WeatherDocument createMacauTestWeather(String city) {
        WeatherDocument weather = new WeatherDocument();
        weather.setCity("澳门");
        weather.setDate(cn.hutool.core.date.DateUtil.today());
        weather.setWeatherCondition("晴");
        weather.setTemperature(26.0);
        weather.setTemperatureUnit("°C");
        weather.setHumidity(65.0);
        weather.setWindDirection("东风");
        weather.setWindSpeed(3.0);
        weather.setCreateTime(new Date());
        weather.setUpdateTime(new Date());
        log.info("使用澳门测试天气数据，原因：API 调用失败或异常");
        return weather;
    }

    private JSONObject callJuheAPI(String city) {
        try {
            Map<String, Object> params = new HashMap<>();
            params.put("city", city);
            params.put("key", juheWeatherConfig.getApiKey());

            String url = juheWeatherConfig.getApiUrl() + "?" + buildParams(params);
            String response = HttpUtil.get(url);

            log.info("调用聚合数据天气API: {}", url);

            if (cn.hutool.core.util.StrUtil.isNotBlank(response)) {
                return JSONUtil.parseObj(response);
            }
            return null;
        } catch (Exception e) {
            log.error("调用聚合数据API异常: {}", e.getMessage(), e);
            return null;
        }
    }

    private String buildParams(Map<String, Object> params) {
        return params.entrySet().stream()
                .map(entry -> {
                    try {
                        return entry.getKey() + "=" + URLEncoder.encode(String.valueOf(entry.getValue()), StandardCharsets.UTF_8.toString());
                    } catch (Exception e) {
                        return entry.getKey() + "=" + entry.getValue();
                    }
                })
                .collect(java.util.stream.Collectors.joining("&"));
    }

    private Double parseTemperature(String tempStr) {
        if (tempStr == null) return 25.0;
        try {
            return Double.parseDouble(tempStr);
        } catch (NumberFormatException e) {
            return 25.0;
        }
    }

    private Double parseHumidity(String humidityStr) {
        if (humidityStr == null) return 60.0;
        try {
            return Double.parseDouble(humidityStr);
        } catch (NumberFormatException e) {
            return 60.0;
        }
    }

    private Double parseWindSpeed(String powerStr) {
        if (powerStr == null) return 3.0;
        try {
            String numStr = powerStr.replaceAll("[^0-9.]", "");
            if (cn.hutool.core.util.StrUtil.isNotBlank(numStr)) {
                return Double.parseDouble(numStr);
            }
            return 3.0;
        } catch (NumberFormatException e) {
            return 3.0;
        }
    }

    private WeatherVO convertToVO(WeatherDocument document) {
        WeatherVO vo = new WeatherVO();
        BeanUtils.copyProperties(document, vo);
        if (document.getUpdateTime() != null) {
            vo.setUpdateTime(cn.hutool.core.date.DateUtil.format(document.getUpdateTime(), "HH:mm"));
        }
        return vo;
    }

    private String generateTravelAdvice(WeatherVO weather) {
        String condition = weather.getWeatherCondition();
        Double temp = weather.getTemperature();

        if (condition == null) return "天气适宜，适合游览";

        if (condition.contains("雨")) {
            return "今天有雨，建议带伞出行，推荐参观室内景点";
        } else if (condition.contains("阴")) {
            return "天气阴沉，适合游览室内外景点";
        } else if (temp > 30) {
            return "天气炎热，注意防暑，建议多喝水";
        } else if (temp < 15) {
            return "天气较冷，注意保暖";
        } else {
            return "天气宜人，适合户外游览";
        }
    }

    private boolean isGoodForOutdoor(WeatherVO weather) {
        String condition = weather.getWeatherCondition();
        Double temp = weather.getTemperature();

        if (condition == null) return true;
        return !condition.contains("雨") && temp > 10 && temp < 35;
    }

    /**
     * 根据天气获取推荐景点
     */
    public List<com.jcen.tem.vo.AttractionVO> getWeatherRecommendedAttractions(String city, Integer limit) {
        try {
            // 获取当前天气
            WeatherVO weather = getTravelAdvice(city);
            
            // 根据天气条件决定推荐室内还是室外景点
            boolean isRainy = weather.getWeatherCondition() != null && weather.getWeatherCondition().contains("雨");
            boolean isHot = weather.getTemperature() != null && weather.getTemperature() > 30;
            boolean isCold = weather.getTemperature() != null && weather.getTemperature() < 15;
            
            // 构建查询条件
            Query query = new Query(Criteria.where("isDeleted").is(false));
            
            if (isRainy) {
                // 下雨天推荐室内景点
                query.addCriteria(Criteria.where("indoor").is(true));
            } else if (isHot) {
                // 炎热天气推荐有室内设施的景点
                query.addCriteria(Criteria.where("facilities").regex("空调|室内"));
            } else if (isCold) {
                // 寒冷天气推荐室内景点
                query.addCriteria(Criteria.where("indoor").is(true));
            } else {
                // 好天气推荐户外景点
                query.addCriteria(Criteria.where("indoor").is(false));
            }
            
            // 按受欢迎程度排序
            query.with(org.springframework.data.domain.Sort.by(org.springframework.data.domain.Sort.Direction.DESC, "popularity"));
            query.limit(limit);
            
            // 查询景点
            List<com.jcen.tem.document.AttractionDocument> attractions = mongoTemplate.find(query, com.jcen.tem.document.AttractionDocument.class);
            
            // 转换为VO对象
            return attractions.stream()
                    .map(this::convertToAttractionVO)
                    .collect(java.util.stream.Collectors.toList());
                    
        } catch (Exception e) {
            log.error("获取天气推荐景点失败: {}", e.getMessage());
            // 发生错误时返回默认推荐
            return getDefaultRecommendations(limit);
        }
    }
    
    /**
     * 转换景点文档为VO对象
     */
    private com.jcen.tem.vo.AttractionVO convertToAttractionVO(com.jcen.tem.document.AttractionDocument document) {
        com.jcen.tem.vo.AttractionVO vo = new com.jcen.tem.vo.AttractionVO();
        org.springframework.beans.BeanUtils.copyProperties(document, vo);
        
        // 处理标签
        if (cn.hutool.core.util.StrUtil.isNotBlank(document.getTags())) {
            vo.setTags(java.util.Arrays.asList(document.getTags().split(",")));
        }
        
        // 处理图片
        if (cn.hutool.core.util.StrUtil.isNotBlank(document.getImages())) {
            vo.setImages(java.util.Arrays.asList(document.getImages().split(",")));
        }
        
        return vo;
    }
    
    /**
     * 获取默认推荐景点
     */
    private List<com.jcen.tem.vo.AttractionVO> getDefaultRecommendations(Integer limit) {
        try {
            Query query = new Query(Criteria.where("isDeleted").is(false));
            query.with(org.springframework.data.domain.Sort.by(org.springframework.data.domain.Sort.Direction.DESC, "popularity"));
            query.limit(limit);
            
            List<com.jcen.tem.document.AttractionDocument> attractions = mongoTemplate.find(query, com.jcen.tem.document.AttractionDocument.class);
            
            return attractions.stream()
                    .map(this::convertToAttractionVO)
                    .collect(java.util.stream.Collectors.toList());
                    
        } catch (Exception e) {
            log.error("获取默认推荐景点失败: {}", e.getMessage());
            return java.util.Collections.emptyList();
        }
    }
}
