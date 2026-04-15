package com.jcen.tem.task;

import com.jcen.tem.service.WeatherService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Slf4j
@Component
public class WeatherUpdateTask {

    @Resource
    private WeatherService weatherService;

    @Scheduled(cron = "0 0 */6 * * ?")
    public void updateWeatherData() {
        log.info("开始定时更新天气数据");

        try {
            String[] cities = {"澳门", "香港", "广州", "深圳"};

            for (String city : cities) {
                boolean success = weatherService.updateWeatherData(city);
                if (success) {
                    log.info("成功更新{}天气数据", city);
                } else {
                    log.error("更新{}天气数据失败", city);
                }
            }

            log.info("定时更新天气数据完成");
        } catch (Exception e) {
            log.error("定时更新天气数据异常: {}", e.getMessage(), e);
        }
    }

    @Scheduled(cron = "0 0 8 * * ?")
    public void updateMacauWeatherAt8AM() {
        log.info("早上8点定时更新澳门天气数据");

        try {
            boolean success = weatherService.updateWeatherData("澳门");
            if (success) {
                log.info("成功更新澳门天气数据");
            } else {
                log.error("更新澳门天气数据失败");
            }
        } catch (Exception e) {
            log.error("更新澳门天气数据异常: {}", e.getMessage(), e);
        }
    }
}
