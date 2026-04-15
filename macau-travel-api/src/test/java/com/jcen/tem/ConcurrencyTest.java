package com.jcen.tem;

import com.jcen.tem.service.AttractionService;
import com.jcen.tem.service.FavoriteService;
import com.jcen.tem.service.WeatherService;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

@Slf4j
@SpringBootTest
public class ConcurrencyTest {

    @Resource
    private AttractionService attractionService;

    @Resource
    private FavoriteService favoriteService;

    @Resource
    private WeatherService weatherService;

    @Test
    public void testConcurrentAttractionsQuery() throws InterruptedException {
        int threadCount = 100;
        int requestsPerThread = 10;

        ExecutorService executorService = Executors.newFixedThreadPool(threadCount);
        CountDownLatch startLatch = new CountDownLatch(1);
        CountDownLatch endLatch = new CountDownLatch(threadCount);

        long startTime = System.currentTimeMillis();

        List<Future<Long>> futures = new ArrayList<>();

        for (int i = 0; i < threadCount; i++) {
            Future<Long> future = executorService.submit(() -> {
                try {
                    startLatch.await();

                    long requestStartTime = System.currentTimeMillis();

                    for (int j = 0; j < requestsPerThread; j++) {
                        attractionService.getAllAttractions();
                    }

                    return System.currentTimeMillis() - requestStartTime;
                } catch (Exception e) {
                    log.error("查询景点失败", e);
                    return -1L;
                } finally {
                    endLatch.countDown();
                }
            });

            futures.add(future);
        }

        startLatch.countDown();
        endLatch.await(60, TimeUnit.SECONDS);

        long totalRequests = threadCount * requestsPerThread;
        long totalTime = System.currentTimeMillis() - startTime;

        long totalTimePerThread = 0;
        int successCount = 0;

        for (Future<Long> future : futures) {
            try {
                long time = future.get();
                if (time > 0) {
                    totalTimePerThread += time;
                    successCount++;
                }
            } catch (Exception e) {
                log.error("获取执行结果失败", e);
            }
        }

        double averageTimePerRequest = (double) totalTimePerThread / (successCount * requestsPerThread);
        double requestsPerSecond = (double) totalRequests / (totalTime / 1000.0);

        log.info("========== 并发测试结果 ==========");
        log.info("线程数: {}", threadCount);
        log.info("每个线程请求数: {}", requestsPerThread);
        log.info("总请求数: {}", totalRequests);
        log.info("成功线程数: {}", successCount);
        log.info("总耗时: {} ms", totalTime);
        log.info("平均每请求耗时: {:.2f} ms", averageTimePerRequest);
        log.info("每秒处理请求数: {:.2f}", requestsPerSecond);
        log.info("===================================");

        executorService.shutdown();

        if (successCount == threadCount) {
            log.info("并发测试通过");
        } else {
            log.error("并发测试失败");
        }
    }

    @Test
    public void testConcurrentWeatherQuery() throws InterruptedException {
        int threadCount = 50;
        int requestsPerThread = 20;

        ExecutorService executorService = Executors.newFixedThreadPool(threadCount);
        CountDownLatch startLatch = new CountDownLatch(1);
        CountDownLatch endLatch = new CountDownLatch(threadCount);

        long startTime = System.currentTimeMillis();

        for (int i = 0; i < threadCount; i++) {
            executorService.submit(() -> {
                try {
                    startLatch.await();

                    for (int j = 0; j < requestsPerThread; j++) {
                        weatherService.getMacauWeather();
                    }
                } catch (Exception e) {
                    log.error("查询天气失败", e);
                } finally {
                    endLatch.countDown();
                }
            });
        }

        startLatch.countDown();
        endLatch.await(60, TimeUnit.SECONDS);

        long totalTime = System.currentTimeMillis() - startTime;
        long totalRequests = threadCount * requestsPerThread;
        double requestsPerSecond = (double) totalRequests / (totalTime / 1000.0);

        log.info("天气并发测试 - 总请求数: {}, 总耗时: {} ms, QPS: {:.2f}",
                totalRequests, totalTime, requestsPerSecond);

        executorService.shutdown();
    }

    @Test
    public void testConcurrentFavoriteOperations() throws InterruptedException {
        int threadCount = 50;

        ExecutorService executorService = Executors.newFixedThreadPool(threadCount);
        CountDownLatch startLatch = new CountDownLatch(1);
        CountDownLatch endLatch = new CountDownLatch(threadCount);

        long startTime = System.currentTimeMillis();

        for (int i = 0; i < threadCount; i++) {
            final int userId = i + 1;
            final String attractionId = "1";

            executorService.submit(() -> {
                try {
                    startLatch.await();

                    String userIdStr = "user_" + userId;

                    for (int j = 0; j < 10; j++) {
                        boolean addResult = favoriteService.addFavorite(userIdStr, attractionId);
                        boolean removeResult = favoriteService.removeFavorite(userIdStr, attractionId);

                        if (j == 9 && addResult) {
                            favoriteService.addFavorite(userIdStr, attractionId);
                        }
                    }
                } catch (Exception e) {
                    log.error("收藏操作失败", e);
                } finally {
                    endLatch.countDown();
                }
            });
        }

        startLatch.countDown();
        endLatch.await(60, TimeUnit.SECONDS);

        long totalTime = System.currentTimeMillis() - startTime;

        log.info("收藏并发测试 - 总耗时: {} ms", totalTime);

        executorService.shutdown();
    }
}
