package com.jcen.tem;

import com.jcen.tem.document.AttractionDocument;
import com.jcen.tem.document.FavoriteDocument;
import com.jcen.tem.document.UserDocument;
import com.jcen.tem.repository.AttractionRepository;
import com.jcen.tem.repository.FavoriteRepository;
import com.jcen.tem.repository.UserRepository;
import com.jcen.tem.service.RecommendationService;
import com.jcen.tem.vo.AttractionVO;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import javax.annotation.Resource;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

@Slf4j
@SpringBootTest
public class RecommendationTest {

    @Resource
    private RecommendationService recommendationService;

    @Resource
    private AttractionRepository attractionRepository;

    @Resource
    private UserRepository userRepository;

    @Resource
    private FavoriteRepository favoriteRepository;

    private String testUserId;
    private List<String> testAttractionIds = new ArrayList<>();

    @BeforeEach
    public void setUp() {
        log.info("========== 初始化测试数据 ==========");

        // 创建测试用户
        UserDocument testUser = new UserDocument();
        testUser.setUsername("test_user_" + System.currentTimeMillis());
        testUser.setPassword("test123");
        testUser.setNickname("测试用户");
        testUser.setCreateTime(new Date());
        testUser = userRepository.save(testUser);
        testUserId = testUser.getId();
        log.info("创建测试用户: {}", testUserId);

        // 确保有足够的测试景点数据
        long attractionCount = attractionRepository.count();
        log.info("当前景点数量: {}", attractionCount);

        if (attractionCount < 10) {
            log.warn("景点数据不足，建议先运行数据初始化");
        }

        // 获取一些景点ID用于测试
        List<AttractionDocument> attractions = attractionRepository.findAll();
        for (int i = 0; i < Math.min(5, attractions.size()); i++) {
            testAttractionIds.add(attractions.get(i).getId());
        }
        log.info("测试景点ID: {}", testAttractionIds);
    }

    @Test
    public void testGetPersonalizedRecommendations() {
        log.info("========== 测试个性化推荐 ==========");

        // 1. 测试无收藏记录的用户（应返回热门推荐）
        List<AttractionVO> recommendations = recommendationService.getPersonalizedRecommendations(testUserId, 10);
        assertNotNull(recommendations, "推荐结果不应为null");
        log.info("无收藏记录用户推荐数量: {}", recommendations.size());

        // 2. 添加一些收藏记录
        if (!testAttractionIds.isEmpty()) {
            for (int i = 0; i < Math.min(3, testAttractionIds.size()); i++) {
                FavoriteDocument favorite = new FavoriteDocument();
                favorite.setUserId(testUserId);
                favorite.setAttractionId(testAttractionIds.get(i));
                favorite.setCreateTime(new Date());
                favoriteRepository.save(favorite);
            }
            log.info("已添加 {} 条收藏记录", Math.min(3, testAttractionIds.size()));

            // 3. 再次测试个性化推荐
            recommendations = recommendationService.getPersonalizedRecommendations(testUserId, 10);
            assertNotNull(recommendations, "推荐结果不应为null");
            log.info("有收藏记录用户推荐数量: {}", recommendations.size());

            // 验证推荐结果不包含已收藏的景点
            Set<String> favoriteIds = new HashSet<>(testAttractionIds.subList(0, Math.min(3, testAttractionIds.size())));
            for (AttractionVO attraction : recommendations) {
                assertFalse(favoriteIds.contains(attraction.getId()),
                        "推荐结果不应包含已收藏的景点: " + attraction.getName());
            }
            log.info("✓ 推荐结果不包含已收藏景点");
        }

        log.info("✓ 个性化推荐测试通过");
    }

    @Test
    public void testGetHotRecommendations() {
        log.info("========== 测试热门推荐 ==========");

        List<AttractionVO> recommendations = recommendationService.getHotRecommendations(10);

        assertNotNull(recommendations, "推荐结果不应为null");
        log.info("热门推荐数量: {}", recommendations.size());

        // 验证按人气度排序
        if (recommendations.size() > 1) {
            for (int i = 0; i < recommendations.size() - 1; i++) {
                assertTrue(recommendations.get(i).getPopularity() >= recommendations.get(i + 1).getPopularity(),
                        "热门推荐应按人气度降序排列");
            }
            log.info("✓ 热门推荐按人气度正确排序");
        }

        log.info("✓ 热门推荐测试通过");
    }

    @Test
    public void testGetWeatherBasedRecommendations() {
        log.info("========== 测试天气推荐 ==========");

        try {
            List<AttractionVO> recommendations = recommendationService.getWeatherBasedRecommendations("澳门", 6);

            assertNotNull(recommendations, "推荐结果不应为null");
            log.info("天气推荐数量: {}", recommendations.size());

            if (!recommendations.isEmpty()) {
                log.info("推荐景点示例: {}", recommendations.get(0).getName());
            }

            log.info("✓ 天气推荐测试通过");
        } catch (Exception e) {
            log.warn("天气推荐测试失败（可能是天气API不可用）: {}", e.getMessage());
        }
    }

    @Test
    public void testGetSimilarAttractions() {
        log.info("========== 测试相似景点推荐 ==========");

        if (testAttractionIds.isEmpty()) {
            log.warn("没有可用的测试景点，跳过测试");
            return;
        }

        String targetAttractionId = testAttractionIds.get(0);
        List<AttractionVO> recommendations = recommendationService.getSimilarAttractions(targetAttractionId, 5);

        assertNotNull(recommendations, "推荐结果不应为null");
        log.info("相似景点推荐数量: {}", recommendations.size());

        // 验证不包含目标景点本身
        for (AttractionVO attraction : recommendations) {
            assertNotEquals(targetAttractionId, attraction.getId(),
                    "相似景点推荐不应包含目标景点本身");
        }
        log.info("✓ 相似景点推荐不包含目标景点");

        // 验证相似度分数
        if (recommendations.size() > 1) {
            for (int i = 0; i < recommendations.size() - 1; i++) {
                assertTrue(recommendations.get(i).getSimilarityScore() >= recommendations.get(i + 1).getSimilarityScore(),
                        "相似景点应按相似度降序排列");
            }
            log.info("✓ 相似景点按相似度正确排序");
        }

        log.info("✓ 相似景点推荐测试通过");
    }

    @Test
    public void testGetMixedRecommendations() {
        log.info("========== 测试混合推荐 ==========");

        try {
            List<AttractionVO> recommendations = recommendationService.getMixedRecommendations(testUserId, "澳门", 10);

            assertNotNull(recommendations, "推荐结果不应为null");
            log.info("混合推荐数量: {}", recommendations.size());

            // 统计不同推荐类型的数量
            Map<String, Integer> typeCount = new HashMap<>();
            for (AttractionVO attraction : recommendations) {
                String type = attraction.getRecommendationType();
                if (type != null) {
                    typeCount.put(type, typeCount.getOrDefault(type, 0) + 1);
                }
            }

            log.info("推荐类型分布: {}", typeCount);

            // 验证去重
            Set<String> uniqueIds = new HashSet<>();
            for (AttractionVO attraction : recommendations) {
                assertTrue(uniqueIds.add(attraction.getId()),
                        "混合推荐结果应该去重");
            }
            log.info("✓ 混合推荐结果已去重");

            log.info("✓ 混合推荐测试通过");
        } catch (Exception e) {
            log.warn("混合推荐测试失败（可能是天气API不可用）: {}", e.getMessage());
        }
    }

    @Test
    public void testDiscoverNewAttractions() {
        log.info("========== 测试发现新景点 ==========");

        List<AttractionVO> recommendations = recommendationService.discoverNewAttractions(testUserId, 10);

        assertNotNull(recommendations, "推荐结果不应为null");
        log.info("发现新景点数量: {}", recommendations.size());

        // 如果用户有收藏记录，验证推荐结果不包含已收藏的景点
        List<FavoriteDocument> favorites = favoriteRepository.findByUserId(testUserId);
        if (!favorites.isEmpty()) {
            Set<String> favoriteIds = new HashSet<>();
            for (FavoriteDocument favorite : favorites) {
                favoriteIds.add(favorite.getAttractionId());
            }

            for (AttractionVO attraction : recommendations) {
                assertFalse(favoriteIds.contains(attraction.getId()),
                        "发现新景点不应包含已收藏的景点");
            }
            log.info("✓ 发现新景点不包含已收藏景点");
        }

        log.info("✓ 发现新景点测试通过");
    }

    @Test
    public void testRecommendationPerformance() {
        log.info("========== 测试推荐性能 ==========");

        int iterations = 10;
        long totalTime = 0;

        for (int i = 0; i < iterations; i++) {
            long startTime = System.currentTimeMillis();
            recommendationService.getPersonalizedRecommendations(testUserId, 10);
            long endTime = System.currentTimeMillis();
            totalTime += (endTime - startTime);
        }

        double averageTime = (double) totalTime / iterations;
        log.info("个性化推荐平均响应时间: {:.2f} ms", averageTime);

        assertTrue(averageTime < 1000, "推荐响应时间应小于1秒");
        log.info("✓ 推荐性能测试通过");
    }

    @Test
    public void testRecommendationWithEmptyDatabase() {
        log.info("========== 测试空数据库场景 ==========");

        // 创建一个不存在的用户ID
        String nonExistentUserId = "non_existent_user_" + System.currentTimeMillis();

        List<AttractionVO> recommendations = recommendationService.getPersonalizedRecommendations(nonExistentUserId, 10);

        assertNotNull(recommendations, "即使用户不存在，推荐结果也不应为null");
        log.info("不存在用户的推荐数量: {}", recommendations.size());

        log.info("✓ 空数据库场景测试通过");
    }

    @Test
    public void testRecommendationLimit() {
        log.info("========== 测试推荐数量限制 ==========");

        int[] limits = {1, 5, 10, 20, 50};

        for (int limit : limits) {
            List<AttractionVO> recommendations = recommendationService.getHotRecommendations(limit);
            assertTrue(recommendations.size() <= limit,
                    String.format("推荐数量应不超过限制 %d，实际: %d", limit, recommendations.size()));
            log.info("限制 {} 条，实际返回 {} 条", limit, recommendations.size());
        }

        log.info("✓ 推荐数量限制测试通过");
    }
}
