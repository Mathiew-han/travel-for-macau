package com.jcen.tem.controller;

import com.jcen.tem.response.ApiResponse;
import com.jcen.tem.service.WeatherService;
import com.jcen.tem.vo.AttractionVO;
import com.jcen.tem.vo.WeatherVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/weather")
@Api(tags = "天气模块")
public class WeatherController {
    
    private static final Logger log = LoggerFactory.getLogger(WeatherController.class);

    @Resource
    private WeatherService weatherService;

    @GetMapping("/current")
    @ApiOperation("获取当前天气")
    public ApiResponse<WeatherVO> getCurrentWeather(
            @ApiParam("城市名称") @RequestParam(defaultValue = "澳门") String city) {
        return ApiResponse.success(weatherService.getCurrentWeather(city));
    }

    @GetMapping("/macau")
    @ApiOperation("获取澳门天气")
    public ApiResponse<WeatherVO> getMacauWeather() {
        return ApiResponse.success(weatherService.getMacauWeather());
    }

    @GetMapping("/forecast")
    @ApiOperation("获取天气预报")
    public ApiResponse<List<WeatherVO>> getForecast(
            @ApiParam("城市名称") @RequestParam(defaultValue = "澳门") String city,
            @ApiParam("预报天数") @RequestParam(defaultValue = "3") Integer days) {
        return ApiResponse.success(weatherService.getForecast(city, days));
    }

    @GetMapping("/advice")
    @ApiOperation("获取旅游建议")
    public ApiResponse<WeatherVO> getTravelAdvice(
            @ApiParam("城市名称") @RequestParam(defaultValue = "澳门") String city) {
        return ApiResponse.success(weatherService.getTravelAdvice(city));
    }

    @PostMapping("/refresh")
    @ApiOperation("刷新天气数据")
    public ApiResponse<Boolean> refreshWeather(
            @ApiParam("城市名称") @RequestParam(defaultValue = "澳门") String city) {
        return ApiResponse.success(weatherService.updateWeatherData(city));
    }

    @GetMapping("/recommend")
    @ApiOperation("获取天气推荐（天气+景点推荐）")
    public ApiResponse<Map<String, Object>> getWeatherRecommendations(
            @ApiParam("城市名称") @RequestParam(defaultValue = "澳门") String city,
            @ApiParam("推荐数量") @RequestParam(defaultValue = "6") Integer limit) {
        Map<String, Object> result = new HashMap<>();
        
        // 获取天气信息
        WeatherVO weather = weatherService.getTravelAdvice(city);
        result.put("weather", weather);
        result.put("advice", weather.getTravelAdvice());
//        result.put("isGoodForOutdoor", weather.isGoodForOutdoor());
        
        // 获取适合当前天气的景点推荐
        List<AttractionVO> recommendedAttractions = weatherService.getWeatherRecommendedAttractions(city, limit);
        result.put("recommendations", recommendedAttractions);
        
        return ApiResponse.success(result);
    }
}
