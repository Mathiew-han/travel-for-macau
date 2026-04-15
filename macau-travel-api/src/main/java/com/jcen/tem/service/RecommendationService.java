package com.jcen.tem.service;

import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.jcen.tem.document.AttractionDocument;
import com.jcen.tem.document.FavoriteDocument;
import com.jcen.tem.document.UserDocument;
import com.jcen.tem.repository.AttractionRepository;
import com.jcen.tem.repository.FavoriteRepository;
import com.jcen.tem.repository.UserRepository;
import com.jcen.tem.vo.AttractionVO;
import com.jcen.tem.vo.WeatherVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.stream.Collectors;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * 推荐服务
 */
@Slf4j
@Service
public class RecommendationService {

    @Resource
    private AttractionService attractionService;

    @Resource
    private FavoriteService favoriteService;

    @Resource
    private WeatherService weatherService;

    @Resource
    private AttractionRepository attractionRepository;

    @Resource
    private UserRepository userRepository;

    @Resource
    private FavoriteRepository favoriteRepository;

    /**
     * 基于用户行为的个性化推荐
     */
    public List<AttractionVO> getPersonalizedRecommendations(String userId, Integer limit) {
        log.info("为用户 {} 生成个性化推荐", userId);

        List<AttractionVO> userFavorites = favoriteService.getUserFavorites(userId);
        if (userFavorites.isEmpty()) {
            // 如果用户没有收藏记录，返回热门景点
            return getHotRecommendations(limit);
        }

        // 2. 分析用户偏好（加入收藏时间权重）
        Map<String, Integer> preferenceMap = analyzeUserPreferences(userId);

        // 3. 基于偏好推荐相似景点
        List<AttractionVO> allAttractions = attractionService.getAllAttractions();
        List<AttractionVO> recommendations = new ArrayList<>();

        // 过滤掉已收藏的景点
        Set<String> favoriteIds = userFavorites.stream()
                .map(AttractionVO::getId)
                .collect(Collectors.toSet());

        for (AttractionVO attraction : allAttractions) {
            if (favoriteIds.contains(attraction.getId())) {
                continue;
            }

            // 计算匹配分数
            double score = calculateMatchScore(attraction, preferenceMap);
            attraction.setMatchScore(score);

            if (score > 0) {
                recommendations.add(attraction);
            }
        }

        // 按分数排序
        recommendations.sort((a, b) -> Double.compare(b.getMatchScore(), a.getMatchScore()));

        // 限制返回数量
        return recommendations.stream()
                .limit(limit)
                .collect(Collectors.toList());
    }

    /**
     * 热门景点推荐
     */
    public List<AttractionVO> getHotRecommendations(Integer limit) {
        log.info("获取热门景点推荐");
        return attractionService.getPopularAttractions(limit);
    }

    /**
     * 基于天气的推荐
     */
    public List<AttractionVO> getWeatherBasedRecommendations(String city, Integer limit) {
        log.info("获取基于天气的推荐");

        // 获取当前天气
        WeatherVO weather = weatherService.getTravelAdvice(city);
        String weatherCondition = weather.getWeatherCondition();

        // 获取适合当前天气的景点
        List<AttractionVO> recommendations = attractionService.getAttractionsByWeather(weatherCondition, limit);

        // 如果推荐数量不足，补充热门景点
        if (recommendations.size() < limit) {
            List<AttractionVO> popularAttractions = attractionService.getPopularAttractions(limit - recommendations.size());
            recommendations.addAll(popularAttractions);
        }

        return recommendations.stream()
                .limit(limit)
                .collect(Collectors.toList());
    }

    /**
     * 综合天气/兴趣/开放时间/预算的推荐
     */
    public List<AttractionVO> getContextualRecommendations(String userId, String city, Integer limit, String budgetOverride) {
        log.info("获取情景化推荐 userId={}, city={}, limit={}, budget={}", userId, city, limit, budgetOverride);

        WeatherVO weather = weatherService.getTravelAdvice(city);
        boolean preferIndoor = isRainy(weather.getWeatherCondition());

        PreferenceProfile profile = buildPreferenceProfile(userId);
        String budgetPreference = normalizeBudget(budgetOverride);
        if (budgetPreference == null || "auto".equals(budgetPreference)) {
            budgetPreference = normalizeBudget(profile.budgetPreference);
        }

        List<AttractionVO> allAttractions = attractionService.getAllAttractions();
        Set<String> favoriteIds = new HashSet<>();
        if (userId != null && !userId.isEmpty()) {
            favoriteIds = favoriteService.getUserFavorites(userId).stream()
                    .map(AttractionVO::getId)
                    .collect(Collectors.toSet());
        }

        LocalDateTime now = LocalDateTime.now();
        List<AttractionVO> scored = new ArrayList<>();

        for (AttractionVO attraction : allAttractions) {
            if (favoriteIds.contains(attraction.getId())) {
                continue;
            }

            double score = 0.0;
            List<String> reasons = new ArrayList<>();

            Boolean indoor = attraction.getIndoor();
            if (indoor != null) {
                if (preferIndoor == indoor) {
                    score += 2.0;
                    reasons.add(preferIndoor ? "雨天室内" : "晴天户外");
                } else {
                    score -= 0.5;
                }
            }

            String category = attraction.getCategory();
            if (category != null) {
                int weight = profile.categoryWeights.getOrDefault(category, 0);
                score += weight * 2.5;
                if (weight > 0) {
                    reasons.add("偏好分类:" + category);
                }
            }

            if (attraction.getTags() != null) {
                for (String tag : attraction.getTags()) {
                    int tagWeight = profile.tagWeights.getOrDefault(tag, 0);
                    score += tagWeight * 1.2;
                    if (tagWeight > 0 && reasons.size() < 3) {
                        reasons.add("偏好标签:" + tag);
                    }
                }
            }

            Boolean openNow = isOpenNow(attraction.getOpeningHours(), now);
            attraction.setIsOpenNow(openNow);
            if (openNow != null) {
                score += openNow ? 2.0 : -2.0;
                reasons.add(openNow ? "营业中" : "已闭馆");
            }

            String priceLevel = resolvePriceLevel(attraction.getAdmissionFee());
            attraction.setPriceLevel(priceLevel);
            if (budgetPreference != null && !"auto".equals(budgetPreference)) {
                if (budgetPreference.equals(priceLevel)) {
                    score += 2.0;
                    reasons.add("符合预算:" + priceLevelLabel(priceLevel));
                } else if (!"unknown".equals(priceLevel)) {
                    score -= 1.0;
                }
            }

            if (attraction.getPopularity() != null) {
                score += attraction.getPopularity() * 0.05;
            }

            if (attraction.getPopularity() != null && attraction.getPopularity() >= 90 && reasons.size() < 3) {
                reasons.add("热门景点");
            }

            attraction.setMatchScore(score);
            attraction.setRecommendationType("contextual");
            attraction.setRecommendationReasons(trimReasons(reasons));
            scored.add(attraction);
        }

        scored.sort((a, b) -> Double.compare(b.getMatchScore(), a.getMatchScore()));

        List<AttractionVO> result = scored.stream()
                .limit(limit)
                .collect(Collectors.toList());

        if (result.size() < limit) {
            List<AttractionVO> hot = getHotRecommendations(limit - result.size());
            for (AttractionVO attraction : hot) {
                attraction.setRecommendationType("hot");
                if (attraction.getIsOpenNow() == null) {
                    attraction.setIsOpenNow(isOpenNow(attraction.getOpeningHours(), now));
                }
                if (attraction.getPriceLevel() == null) {
                    attraction.setPriceLevel(resolvePriceLevel(attraction.getAdmissionFee()));
                }
                attraction.setRecommendationReasons(Arrays.asList("热门景点"));
                result.add(attraction);
            }
        }

        return result.stream().limit(limit).collect(Collectors.toList());
    }

    /**
     * 综合天气/兴趣/开放时间/预算的推荐
     */
    public List<AttractionVO> getContextualRecommendationsWithDistance(String userId, String city,
                                                                       Integer limit, String budgetOverride,
                                                                       Double longitude, Double latitude) {
        log.info("获取情景化推荐 userId={}, city={}, limit={}, budget={}, location=({},{})",
                userId, city, limit, budgetOverride, longitude, latitude);

        WeatherVO weather = weatherService.getTravelAdvice(city);
        boolean preferIndoor = isRainy(weather.getWeatherCondition());

        PreferenceProfile profile = buildPreferenceProfile(userId);
        String budgetPreference = normalizeBudget(budgetOverride);
        if (budgetPreference == null || "auto".equals(budgetPreference)) {
            budgetPreference = normalizeBudget(profile.budgetPreference);
        }

        List<AttractionVO> allAttractions = attractionService.getAllAttractions();
        Set<String> favoriteIds = new HashSet<>();
        if (userId != null && !userId.isEmpty()) {
            favoriteIds = favoriteService.getUserFavorites(userId).stream()
                    .map(AttractionVO::getId)
                    .collect(Collectors.toSet());
        }

        LocalDateTime now = LocalDateTime.now();
        List<AttractionVO> scored = new ArrayList<>();

        // 距离评分参数：最大额外加分（当距离=0时），距离衰减系数
        final double MAX_DISTANCE_BONUS = 100.0;     // 距离最近时最多加6分
        final double DISTANCE_DECAY_FACTOR = 1.5;  // 衰减因子，越大距离影响越小（分母系数）

        for (AttractionVO attraction : allAttractions) {
            if (favoriteIds.contains(attraction.getId())) {
                continue;
            }

            double score = 0.0;
            List<String> reasons = new ArrayList<>();

            // ========== 原有评分逻辑 ==========
            Boolean indoor = attraction.getIndoor();
            if (indoor != null) {
                if (preferIndoor == indoor) {
                    score += 2.0;
                    reasons.add(preferIndoor ? "雨天室内" : "晴天户外");
                } else {
                    score -= 0.5;
                }
            }

            String category = attraction.getCategory();
            if (category != null) {
                int weight = profile.categoryWeights.getOrDefault(category, 0);
                score += weight * 2.5;
                if (weight > 0) {
                    reasons.add("偏好分类:" + category);
                }
            }

            if (attraction.getTags() != null) {
                for (String tag : attraction.getTags()) {
                    int tagWeight = profile.tagWeights.getOrDefault(tag, 0);
                    score += tagWeight * 1.2;
                    if (tagWeight > 0 && reasons.size() < 3) {
                        reasons.add("偏好标签:" + tag);
                    }
                }
            }

            Boolean openNow = isOpenNow(attraction.getOpeningHours(), now);
            attraction.setIsOpenNow(openNow);
            if (openNow != null) {
                score += openNow ? 2.0 : -2.0;
                reasons.add(openNow ? "营业中" : "已闭馆");
            }

            String priceLevel = resolvePriceLevel(attraction.getAdmissionFee());
            attraction.setPriceLevel(priceLevel);
            if (budgetPreference != null && !"auto".equals(budgetPreference)) {
                if (budgetPreference.equals(priceLevel)) {
                    score += 2.0;
                    reasons.add("符合预算:" + priceLevelLabel(priceLevel));
                } else if (!"unknown".equals(priceLevel)) {
                    score -= 1.0;
                }
            }

            if (attraction.getPopularity() != null) {
                score += attraction.getPopularity() * 0.05;
            }

            if (attraction.getPopularity() != null && attraction.getPopularity() >= 90 && reasons.size() < 3) {
                reasons.add("热门景点");
            }

            double distanceScore = 0.0;
            Double distance = null;
            if (longitude != null && latitude != null
                    && attraction.getLongitude() != null && attraction.getLatitude() != null) {
                distance = calculateDistance(longitude, latitude,
                        attraction.getLongitude(), attraction.getLatitude());
                // 距离越近得分越高：得分 = maxBonus / (1 + distance / decayFactor)
                distanceScore = MAX_DISTANCE_BONUS / (1 + distance / DISTANCE_DECAY_FACTOR);
                if (distance < 1.0) {
                    reasons.add("距您非常近(<1km)");
                } else if (distance < 3.0) {
                    reasons.add("距您较近(<3km)");
                } else if (distance < 5.0) {
                    reasons.add("距您5km内");
                } else {
                    reasons.add("距您稍远");
                }
//                attraction.setDistance(distance); // 存储距离供前端展示
            } else {
                // 无位置信息时不加分也不减分，也可以给一个默认中性分（如0）
                distanceScore = 0.0;
            }

            // 将距离得分加入总分
            score += distanceScore;

            // 如果距离得分较高且理由尚未满3条，可以增加一条推荐理由
            if (distanceScore > 3.0 && reasons.size() < 3) {
                reasons.add(0, "位置便利");
            }

            attraction.setMatchScore(score);
            attraction.setRecommendationType("contextual");
            attraction.setRecommendationReasons(trimReasons(reasons));
            scored.add(attraction);
        }

        // 按总分排序
        scored.sort((a, b) -> Double.compare(b.getMatchScore(), a.getMatchScore()));

        List<AttractionVO> result = scored.stream()
                .limit(limit)
                .collect(Collectors.toList());

        // 如果不足 limit，补充分热推荐（保持原有逻辑）
        if (result.size() < limit) {
            List<AttractionVO> hot = getHotRecommendations(limit - result.size());
            for (AttractionVO attraction : hot) {
                attraction.setRecommendationType("hot");
                if (attraction.getIsOpenNow() == null) {
                    attraction.setIsOpenNow(isOpenNow(attraction.getOpeningHours(), now));
                }
                if (attraction.getPriceLevel() == null) {
                    attraction.setPriceLevel(resolvePriceLevel(attraction.getAdmissionFee()));
                }
                attraction.setRecommendationReasons(Arrays.asList("热门景点"));
                result.add(attraction);
            }
        }

        return result.stream().limit(limit).collect(Collectors.toList());
    }

    /**
     * 计算两点之间的距离（单位：公里），使用 Haversine 公式
     */
    private double calculateDistance(double lng1, double lat1, double lng2, double lat2) {
        final double EARTH_RADIUS = 6371.0;
        double radLat1 = Math.toRadians(lat1);
        double radLat2 = Math.toRadians(lat2);
        double a = radLat1 - radLat2;
        double b = Math.toRadians(lng1) - Math.toRadians(lng2);
        double s = 2 * Math.asin(Math.sqrt(Math.pow(Math.sin(a / 2), 2)
                + Math.cos(radLat1) * Math.cos(radLat2) * Math.pow(Math.sin(b / 2), 2)));
        return s * EARTH_RADIUS;
    }

    /**
     * 基于分类的推荐
     */
    public List<AttractionVO> getCategoryBasedRecommendations(String userId, Integer limit) {
        log.info("获取基于分类的推荐，用户ID: {}", userId);

        // 获取用户收藏的景点，分析偏好分类
        List<AttractionVO> userFavorites = favoriteService.getUserFavorites(userId);
        
        if (userFavorites.isEmpty()) {
            // 如果没有收藏记录，返回热门景点
            return getHotRecommendations(limit);
        }

        // 统计用户最喜欢的分类
        Map<String, Integer> categoryCount = new HashMap<>();
        for (AttractionVO attraction : userFavorites) {
            String category = attraction.getCategory();
            if (category != null) {
                categoryCount.put(category, categoryCount.getOrDefault(category, 0) + 1);
            }
        }

        // 找出最喜欢的分类
        String favoriteCategory = categoryCount.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse(null);

        if (favoriteCategory == null) {
            return getHotRecommendations(limit);
        }

        log.info("用户最喜欢的分类: {}", favoriteCategory);

        // 获取该分类的景点
        List<AttractionVO> categoryAttractions = attractionService.getAttractionsByCategory(favoriteCategory);

        // 获取用户已收藏的景点ID
        Set<String> favoriteIds = userFavorites.stream()
                .map(AttractionVO::getId)
                .collect(Collectors.toSet());

        // 过滤掉已收藏的景点
        return categoryAttractions.stream()
                .filter(attraction -> !favoriteIds.contains(attraction.getId()))
                .limit(limit)
                .collect(Collectors.toList());
    }

    /**
     * 基于区域的推荐
     */
    public List<AttractionVO> getDistrictBasedRecommendations(String userId, Integer limit) {
        log.info("获取基于区域的推荐，用户ID: {}", userId);

        // 获取用户收藏的景点，分析偏好区域
        List<AttractionVO> userFavorites = favoriteService.getUserFavorites(userId);
        
        if (userFavorites.isEmpty()) {
            // 如果没有收藏记录，返回热门景点
            return getHotRecommendations(limit);
        }

        // 统计用户最喜欢的区域
        Map<String, Integer> districtCount = new HashMap<>();
        for (AttractionVO attraction : userFavorites) {
            String district = attraction.getDistrict();
            if (district != null) {
                districtCount.put(district, districtCount.getOrDefault(district, 0) + 1);
            }
        }

        // 找出最喜欢的区域
        String favoriteDistrict = districtCount.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse(null);

        if (favoriteDistrict == null) {
            return getHotRecommendations(limit);
        }

        log.info("用户最喜欢的区域: {}", favoriteDistrict);

        // 获取该区域的景点
        List<AttractionVO> districtAttractions = attractionService.getAttractionsByDistrict(favoriteDistrict);

        // 获取用户已收藏的景点ID
        Set<String> favoriteIds = userFavorites.stream()
                .map(AttractionVO::getId)
                .collect(Collectors.toSet());

        // 过滤掉已收藏的景点
        return districtAttractions.stream()
                .filter(attraction -> !favoriteIds.contains(attraction.getId()))
                .limit(limit)
                .collect(Collectors.toList());
    }

    /**
     * 混合推荐（综合多种因素）
     */
    public List<AttractionVO> getMixedRecommendations(String userId, String city, Integer limit) {
        log.info("获取混合推荐");

        List<AttractionVO> recommendations = new ArrayList<>();

        // 1. 获取个性化推荐（权重 40%）
        List<AttractionVO> personalized = getPersonalizedRecommendations(userId, limit / 2);
        personalized.forEach(attraction -> {
            attraction.setRecommendationType("personalized");
            attraction.setRecommendationWeight(0.4);
            recommendations.add(attraction);
        });

        // 2. 获取天气推荐（权重 30%）
        List<AttractionVO> weatherBased = getWeatherBasedRecommendations(city, limit / 3);
        weatherBased.forEach(attraction -> {
            attraction.setRecommendationType("weather");
            attraction.setRecommendationWeight(0.3);
            recommendations.add(attraction);
        });

        // 3. 获取热门推荐（权重 30%）
        List<AttractionVO> hot = getHotRecommendations(limit / 3);
        hot.forEach(attraction -> {
            attraction.setRecommendationType("hot");
            attraction.setRecommendationWeight(0.3);
            recommendations.add(attraction);
        });

        // 去重
        Map<String, AttractionVO> uniqueMap = new LinkedHashMap<>();
        for (AttractionVO attraction : recommendations) {
            uniqueMap.putIfAbsent(attraction.getId(), attraction);
        }

        return new ArrayList<>(uniqueMap.values()).stream()
                .limit(limit)
                .collect(Collectors.toList());
    }

    /**
     * 相似景点推荐
     */
    public List<AttractionVO> getSimilarAttractions(String attractionId, Integer limit) {
        log.info("获取相似景点推荐: {}", attractionId);

        // 获取目标景点
        AttractionVO targetAttraction = attractionService.getAttractionById(attractionId);

        if (targetAttraction == null) {
            return Collections.emptyList();
        }

        // 获取所有景点
        List<AttractionVO> allAttractions = attractionService.getAllAttractions();

        // 计算相似度
        List<AttractionVO> similarAttractions = new ArrayList<>();
        for (AttractionVO attraction : allAttractions) {
            if (attraction.getId().equals(attractionId)) {
                continue;
            }

            double similarity = calculateSimilarity(targetAttraction, attraction);
            attraction.setSimilarityScore(similarity);

            if (similarity > 0.3) {
                similarAttractions.add(attraction);
            }
        }

        // 按相似度排序
        similarAttractions.sort((a, b) -> Double.compare(b.getSimilarityScore(), a.getSimilarityScore()));

        return similarAttractions.stream()
                .limit(limit)
                .collect(Collectors.toList());
    }

    /**
     * 发现新景点（推荐未浏览的景点）
     */
    public List<AttractionVO> discoverNewAttractions(String userId, Integer limit) {
        log.info("发现新景点");

        // 获取用户已收藏的景点
        List<AttractionVO> userFavorites = favoriteService.getUserFavorites(userId);
        Set<String> favoriteIds = userFavorites.stream()
                .map(AttractionVO::getId)
                .collect(Collectors.toSet());

        // 获取所有景点
        List<AttractionVO> allAttractions = attractionService.getAllAttractions();

        // 过滤掉已收藏的景点
        List<AttractionVO> newAttractions = allAttractions.stream()
                .filter(attraction -> !favoriteIds.contains(attraction.getId()))
                .sorted((a, b) -> Double.compare(b.getPopularity(), a.getPopularity()))
                .limit(limit)
                .collect(Collectors.toList());

        return newAttractions;
    }

    /**
     * 分析用户偏好
     */
    private Map<String, Integer> analyzeUserPreferences(List<AttractionVO> favorites) {
        Map<String, Integer> preferenceMap = new HashMap<>();

        for (AttractionVO attraction : favorites) {
            // 分析分类偏好
            String category = attraction.getCategory();
            if (category != null) {
                preferenceMap.put("category:" + category, preferenceMap.getOrDefault("category:" + category, 0) + 1);
            }

            // 分析区域偏好
            String district = attraction.getDistrict();
            if (district != null) {
                preferenceMap.put("district:" + district, preferenceMap.getOrDefault("district:" + district, 0) + 1);
            }

            // 分析室内/室外偏好
            Boolean indoor = attraction.getIndoor();
            if (indoor != null) {
                String type = indoor ? "indoor" : "outdoor";
                preferenceMap.put(type, preferenceMap.getOrDefault(type, 0) + 1);
            }

            if (attraction.getTags() != null) {
                for (String tag : attraction.getTags()) {
                    preferenceMap.put("tag:" + tag, preferenceMap.getOrDefault("tag:" + tag, 0) + 1);
                }
            }
        }

        return preferenceMap;
    }

    private Map<String, Integer> analyzeUserPreferences(String userId) {
        Map<String, Integer> preferenceMap = new HashMap<>();
        if (userId == null || userId.isEmpty()) {
            return preferenceMap;
        }

        List<FavoriteDocument> favorites = favoriteRepository.findByUserId(userId);
        if (favorites == null || favorites.isEmpty()) {
            return preferenceMap;
        }

        LocalDate today = LocalDate.now();

        for (FavoriteDocument favorite : favorites) {
            AttractionDocument attraction = attractionRepository.findById(favorite.getAttractionId()).orElse(null);
            if (attraction == null || Boolean.TRUE.equals(attraction.getIsDeleted())) {
                continue;
            }

            int weight = 1;
            if (favorite.getCreateTime() != null) {
                LocalDate favDate = favorite.getCreateTime().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
                long days = ChronoUnit.DAYS.between(favDate, today);
                if (days <= 7) {
                    weight = 5;
                } else if (days <= 14) {
                    weight = 4;
                } else if (days <= 30) {
                    weight = 3;
                } else if (days <= 90) {
                    weight = 2;
                }
            }

            if (attraction.getCategory() != null) {
                preferenceMap.put("category:" + attraction.getCategory(),
                        preferenceMap.getOrDefault("category:" + attraction.getCategory(), 0) + weight);
            }

            if (attraction.getDistrict() != null) {
                preferenceMap.put("district:" + attraction.getDistrict(),
                        preferenceMap.getOrDefault("district:" + attraction.getDistrict(), 0) + weight);
            }

            if (attraction.getIndoor() != null) {
                String type = attraction.getIndoor() ? "indoor" : "outdoor";
                preferenceMap.put(type, preferenceMap.getOrDefault(type, 0) + weight);
            }

            if (attraction.getTags() != null && !attraction.getTags().isEmpty()) {
                for (String tag : attraction.getTags().split(",")) {
                    if (!tag.trim().isEmpty()) {
                        preferenceMap.put("tag:" + tag.trim(),
                                preferenceMap.getOrDefault("tag:" + tag.trim(), 0) + weight);
                    }
                }
            }
        }

        return preferenceMap;
    }

    private PreferenceProfile buildPreferenceProfile(String userId) {
        PreferenceProfile profile = new PreferenceProfile();
        if (userId == null || userId.isEmpty()) {
            return profile;
        }

        UserDocument user = userRepository.findById(userId).orElse(null);
        if (user != null) {
            if (user.getInterestCategories() != null) {
                for (String category : user.getInterestCategories()) {
                    profile.categoryWeights.put(category, profile.categoryWeights.getOrDefault(category, 0) + 2);
                }
            }
            if (user.getInterestTags() != null) {
                for (String tag : user.getInterestTags()) {
                    profile.tagWeights.put(tag, profile.tagWeights.getOrDefault(tag, 0) + 2);
                }
            }
            profile.budgetPreference = user.getBudgetPreference();
        }

        List<FavoriteDocument> favorites = favoriteRepository.findByUserId(userId);
        LocalDate today = LocalDate.now();
        for (FavoriteDocument favorite : favorites) {
            AttractionDocument attraction = attractionRepository.findById(favorite.getAttractionId()).orElse(null);
            if (attraction == null || Boolean.TRUE.equals(attraction.getIsDeleted())) {
                continue;
            }

            int weight = 1;
            if (favorite.getCreateTime() != null) {
                LocalDate favDate = favorite.getCreateTime().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
                long days = ChronoUnit.DAYS.between(favDate, today);
                if (days <= 7) {
                    weight = 4;
                } else if (days <= 30) {
                    weight = 3;
                } else if (days <= 90) {
                    weight = 2;
                }
            }

            if (attraction.getCategory() != null) {
                profile.categoryWeights.put(attraction.getCategory(),
                        profile.categoryWeights.getOrDefault(attraction.getCategory(), 0) + weight);
            }
            if (attraction.getTags() != null) {
                for (String tag : attraction.getTags().split(",")) {
                    if (!tag.trim().isEmpty()) {
                        profile.tagWeights.put(tag.trim(), profile.tagWeights.getOrDefault(tag.trim(), 0) + weight);
                    }
                }
            }
        }

        return profile;
    }

    private boolean isRainy(String condition) {
        if (condition == null) {
            return false;
        }
        return condition.contains("雨") || condition.contains("雷") || condition.contains("暴");
    }

    private String normalizeBudget(String budget) {
        if (budget == null || budget.trim().isEmpty()) {
            return null;
        }
        String value = budget.trim().toLowerCase(Locale.ROOT);
        if (value.contains("auto") || value.contains("默认")) {
            return "auto";
        }
        if (value.contains("low") || value.contains("cheap") || value.contains("economy") || value.contains("低") || value.contains("便宜") || value.contains("经济")) {
            return "low";
        }
        if (value.contains("high") || value.contains("lux") || value.contains("贵") || value.contains("高")) {
            return "high";
        }
        if (value.contains("mid") || value.contains("medium") || value.contains("中")) {
            return "medium";
        }
        return value;
    }

    private String resolvePriceLevel(String admissionFee) {
        if (admissionFee == null || admissionFee.trim().isEmpty()) {
            return "unknown";
        }
        String fee = admissionFee.trim();
        if (fee.contains("免费") || fee.contains("free")) {
            return "low";
        }
        List<Double> numbers = new ArrayList<>();
        Matcher matcher = Pattern.compile("(\\d+(?:\\.\\d+)?)").matcher(fee);
        while (matcher.find()) {
            try {
                numbers.add(Double.parseDouble(matcher.group(1)));
            } catch (NumberFormatException ignored) {
            }
        }
        if (numbers.isEmpty()) {
            return "unknown";
        }
        double max = numbers.stream().max(Double::compareTo).orElse(0.0);
        if (max <= 30) {
            return "low";
        }
        if (max <= 80) {
            return "medium";
        }
        return "high";
    }

    private Boolean isOpenNow(String openingHours, LocalDateTime now) {
        if (openingHours == null || openingHours.trim().isEmpty()) {
            return null;
        }
        String text = openingHours.replace(" ", "");
        if (text.startsWith("{")) {
            Boolean structured = checkStructuredOpeningHours(text, now);
            if (structured != null) {
                return structured;
            }
        }
        if (text.contains("24小时") || text.contains("全天")) {
            return true;
        }

        DayOfWeek dayOfWeek = now.getDayOfWeek();
        String dayCn = dayOfWeekToCn(dayOfWeek);
        if (dayCn != null && (text.contains(dayCn + "闭馆") || text.contains(dayCn + "休馆"))) {
            return false;
        }

        if (!matchesDayConstraint(text, dayOfWeek)) {
            return false;
        }

        List<LocalTime[]> ranges = parseTimeRanges(text);
        if (ranges.isEmpty()) {
            return null;
        }

        LocalTime current = now.toLocalTime();
        for (LocalTime[] range : ranges) {
            LocalTime start = range[0];
            LocalTime end = range[1];
            if (start == null || end == null) {
                continue;
            }
            if (end.isAfter(start) || end.equals(start)) {
                if (!current.isBefore(start) && !current.isAfter(end)) {
                    return true;
                }
            } else {
                if (!current.isBefore(start) || !current.isAfter(end)) {
                    return true;
                }
            }
        }
        return false;
    }

    private LocalTime parseLocalTime(String timeText) {
        try {
            String[] parts = timeText.split(":");
            int hour = Integer.parseInt(parts[0]);
            int minute = Integer.parseInt(parts[1]);
            return LocalTime.of(hour, minute);
        } catch (Exception e) {
            return null;
        }
    }

    private String dayOfWeekToCn(DayOfWeek dayOfWeek) {
        switch (dayOfWeek) {
            case MONDAY:
                return "周一";
            case TUESDAY:
                return "周二";
            case WEDNESDAY:
                return "周三";
            case THURSDAY:
                return "周四";
            case FRIDAY:
                return "周五";
            case SATURDAY:
                return "周六";
            case SUNDAY:
                return "周日";
            default:
                return null;
        }
    }

    private Boolean checkStructuredOpeningHours(String json, LocalDateTime now) {
        try {
            JSONObject obj = JSONUtil.parseObj(json);
            JSONArray closedDays = obj.getJSONArray("closed");
            if (closedDays != null) {
                String dayCn = dayOfWeekToCn(now.getDayOfWeek());
                if (dayCn != null && closedDays.contains(dayCn)) {
                    return false;
                }
            }

            JSONArray ranges = obj.getJSONArray("ranges");
            List<LocalTime[]> timeRanges = new ArrayList<>();
            if (ranges != null) {
                for (int i = 0; i < ranges.size(); i++) {
                    timeRanges.addAll(parseTimeRanges(ranges.getStr(i)));
                }
            }

            if (timeRanges.isEmpty()) {
                String open = obj.getStr("open");
                String close = obj.getStr("close");
                if (open != null && close != null) {
                    timeRanges.add(new LocalTime[]{parseLocalTime(open), parseLocalTime(close)});
                }
            }

            if (timeRanges.isEmpty()) {
                return null;
            }

            LocalTime current = now.toLocalTime();
            for (LocalTime[] range : timeRanges) {
                if (range[0] == null || range[1] == null) {
                    continue;
                }
                if (range[1].isAfter(range[0]) || range[1].equals(range[0])) {
                    if (!current.isBefore(range[0]) && !current.isAfter(range[1])) {
                        return true;
                    }
                } else {
                    if (!current.isBefore(range[0]) || !current.isAfter(range[1])) {
                        return true;
                    }
                }
            }
            return false;
        } catch (Exception e) {
            return null;
        }
    }

    private boolean matchesDayConstraint(String text, DayOfWeek dayOfWeek) {
        String dayCn = dayOfWeekToCn(dayOfWeek);
        if (dayCn == null) {
            return true;
        }

        Matcher rangeMatcher = Pattern.compile("周([一二三四五六日天])(?:至|到|-)周([一二三四五六日天])").matcher(text);
        if (rangeMatcher.find()) {
            int start = dayCnToInt("周" + rangeMatcher.group(1));
            int end = dayCnToInt("周" + rangeMatcher.group(2));
            int current = dayCnToInt(dayCn);
            if (start > 0 && end > 0 && current > 0) {
                return current >= start && current <= end;
            }
        }

        if (text.contains("周末")) {
            return dayOfWeek == DayOfWeek.SATURDAY || dayOfWeek == DayOfWeek.SUNDAY;
        }

        return true;
    }

    private int dayCnToInt(String dayCn) {
        if (dayCn == null) {
            return 0;
        }
        switch (dayCn) {
            case "周一":
                return 1;
            case "周二":
                return 2;
            case "周三":
                return 3;
            case "周四":
                return 4;
            case "周五":
                return 5;
            case "周六":
                return 6;
            case "周日":
            case "周天":
                return 7;
            default:
                return 0;
        }
    }

    private List<LocalTime[]> parseTimeRanges(String text) {
        List<LocalTime[]> ranges = new ArrayList<>();
        Matcher matcher = Pattern.compile("(\\d{1,2}:\\d{2})[-~—–至](\\d{1,2}:\\d{2})").matcher(text);
        while (matcher.find()) {
            LocalTime start = parseLocalTime(matcher.group(1));
            LocalTime end = parseLocalTime(matcher.group(2));
            if (start != null && end != null) {
                ranges.add(new LocalTime[]{start, end});
            }
        }
        return ranges;
    }

    private String priceLevelLabel(String priceLevel) {
        if ("low".equals(priceLevel)) {
            return "经济";
        }
        if ("medium".equals(priceLevel)) {
            return "适中";
        }
        if ("high".equals(priceLevel)) {
            return "高端";
        }
        return "未知";
    }

    private List<String> trimReasons(List<String> reasons) {
        if (reasons == null || reasons.isEmpty()) {
            return Collections.emptyList();
        }
        LinkedHashSet<String> unique = new LinkedHashSet<>(reasons);
        List<String> list = new ArrayList<>(unique);
        if (list.size() > 3) {
            return list.subList(0, 3);
        }
        return list;
    }

    private static class PreferenceProfile {
        private final Map<String, Integer> categoryWeights = new HashMap<>();
        private final Map<String, Integer> tagWeights = new HashMap<>();
        private String budgetPreference;
    }

    /**
     * 计算景点与用户偏好的匹配分数
     */
    private double calculateMatchScore(AttractionVO attraction, Map<String, Integer> preferenceMap) {
        double score = 0;

        // 匹配分类
        String category = attraction.getCategory();
        if (category != null) {
            score += preferenceMap.getOrDefault("category:" + category, 0) * 2.0;
        }

        // 匹配区域
        String district = attraction.getDistrict();
        if (district != null) {
            score += preferenceMap.getOrDefault("district:" + district, 0) * 1.5;
        }

        // 匹配室内/室外
        Boolean indoor = attraction.getIndoor();
        if (indoor != null) {
            String type = indoor ? "indoor" : "outdoor";
            score += preferenceMap.getOrDefault(type, 0) * 1.0;
        }

        // 匹配标签
        if (attraction.getTags() != null) {
            for (String tag : attraction.getTags()) {
                score += preferenceMap.getOrDefault("tag:" + tag, 0) * 0.6;
            }
        }

        // 考虑人气度
        if (attraction.getPopularity() != null) {
            score += attraction.getPopularity() * 0.1;
        }

        return score;
    }

    /**
     * 计算两个景点的相似度
     */
    private double calculateSimilarity(AttractionVO a1, AttractionVO a2) {
        double similarity = 0;

        // 分类相似度
        if (a1.getCategory() != null && a1.getCategory().equals(a2.getCategory())) {
            similarity += 0.4;
        }

        // 区域相似度
        if (a1.getDistrict() != null && a1.getDistrict().equals(a2.getDistrict())) {
            similarity += 0.3;
        }

        // 室内/室外相似度
        if (a1.getIndoor() != null && a1.getIndoor().equals(a2.getIndoor())) {
            similarity += 0.2;
        }

        // 标签相似度
        if (a1.getTags() != null && a2.getTags() != null) {
            Set<String> tags1 = new HashSet<>(a1.getTags());
            Set<String> tags2 = new HashSet<>(a2.getTags());
            Set<String> intersection = new HashSet<>(tags1);
            intersection.retainAll(tags2);
            Set<String> union = new HashSet<>(tags1);
            union.addAll(tags2);

            if (!union.isEmpty()) {
                similarity += (double) intersection.size() / union.size() * 0.1;
            }
        }

        return similarity;
    }

    /**
     * 获取热门推荐（带时间范围）
     */
    public List<AttractionVO> getPopularRecommendations(Integer limit, String timeRange) {
        log.info("获取热门推荐，时间范围: {}", timeRange);
        // 目前简化实现，直接返回按人气度排序的景点
        // 未来可以根据 timeRange 参数过滤不同时间段的数据
        return attractionService.getPopularAttractions(limit);
    }

    /**
     * 获取最新推荐
     */
    public List<AttractionVO> getNewRecommendations(Integer limit) {
        log.info("获取最新推荐");
        // 获取最近创建的景点
        List<AttractionVO> allAttractions = attractionService.getAllAttractions();
        return allAttractions.stream()
                .sorted((a, b) -> {
                    if (a.getCreated_at() == null) return 1;
                    if (b.getCreated_at() == null) return -1;
                    return b.getCreated_at().compareTo(a.getCreated_at());
                })
                .limit(limit)
                .collect(Collectors.toList());
    }

    /**
     * 获取混合推荐（返回 Map 格式）
     */
    public Map<String, Object> getMixedRecommendations(String userId, Integer limit) {
        log.info("获取混合推荐，用户ID: {}", userId);

        Map<String, Object> result = new HashMap<>();
        
        try {
            // 获取混合推荐列表
            List<AttractionVO> recommendations = getMixedRecommendations(userId, "澳门", limit);
            
            // 统计推荐类型分布
            Map<String, Integer> typeDistribution = new HashMap<>();
            for (AttractionVO attraction : recommendations) {
                String type = attraction.getRecommendationType();
                if (type != null) {
                    typeDistribution.put(type, typeDistribution.getOrDefault(type, 0) + 1);
                }
            }
            
            result.put("recommendations", recommendations);
            result.put("total", recommendations.size());
            result.put("typeDistribution", typeDistribution);
            result.put("timestamp", System.currentTimeMillis());
            
        } catch (Exception e) {
            log.error("获取混合推荐失败: {}", e.getMessage());
            result.put("recommendations", Collections.emptyList());
            result.put("total", 0);
            result.put("error", e.getMessage());
        }
        
        return result;
    }

    /**
     * 提交推荐反馈
     */
    public boolean submitFeedback(String userId, String attractionId, String feedbackType) {
        log.info("提交推荐反馈 - 用户: {}, 景点: {}, 类型: {}", userId, attractionId, feedbackType);
        
        // 验证反馈类型
        if (!Arrays.asList("like", "dislike", "view").contains(feedbackType)) {
            throw new RuntimeException("无效的反馈类型: " + feedbackType);
        }
        
        // 根据反馈类型处理
        AttractionDocument attraction = attractionRepository.findById(attractionId).orElse(null);
        if (attraction != null) {
            int popularity = attraction.getPopularity() != null ? attraction.getPopularity() : 0;
            switch (feedbackType) {
                case "like":
                    popularity += 3;
                    log.info("用户喜欢景点: {}", attractionId);
                    break;
                case "dislike":
                    popularity = Math.max(0, popularity - 2);
                    log.info("用户不喜欢景点: {}", attractionId);
                    break;
                case "view":
                    popularity += 1;
                    log.info("用户浏览景点: {}", attractionId);
                    break;
            }
            attraction.setPopularity(popularity);
            attractionRepository.save(attraction);
        }
        
        // 目前简化实现，直接返回成功
        // 未来可以将反馈数据存储到数据库中，用于改进推荐算法
        return true;
    }

    /**
     * 获取推荐历史
     */
    public List<AttractionVO> getRecommendationHistory(String userId, Integer limit) {
        log.info("获取推荐历史 - 用户: {}, 限制: {}", userId, limit);
        
        // 目前简化实现，返回用户收藏的景点作为历史记录
        // 未来可以从专门的推荐历史表中查询
        List<AttractionVO> favorites = favoriteService.getUserFavorites(userId);
        
        return favorites.stream()
                .limit(limit)
                .collect(Collectors.toList());
    }

    /**
     * 获取预算对比方案 - 同时返回经济/适中/豪华三档推荐
     */
    public com.jcen.tem.vo.BudgetComparisonVO getBudgetComparison(String userId, String city, Integer limit) {
        log.info("获取预算对比方案 - 用户: {}, 城市: {}", userId, city);
        
        LocalDateTime now = LocalDateTime.now();
        WeatherVO weather = weatherService.getTravelAdvice(city);
        boolean preferIndoor = isRainy(weather.getWeatherCondition());
        
        // 获取所有景点
        List<AttractionVO> allAttractions = attractionService.getAllAttractions();
        Set<String> favoriteIds = new HashSet<>();
        if (userId != null && !userId.isEmpty()) {
            favoriteIds = favoriteService.getUserFavorites(userId).stream()
                    .map(AttractionVO::getId)
                    .collect(Collectors.toSet());
        }
        
        // 按预算分级筛选和评分
        List<AttractionVO> economyList = new ArrayList<>();
        List<AttractionVO> standardList = new ArrayList<>();
        List<AttractionVO> luxuryList = new ArrayList<>();
        
        PreferenceProfile profile = buildPreferenceProfile(userId);
        
        for (AttractionVO attraction : allAttractions) {
            if (favoriteIds.contains(attraction.getId())) {
                continue;
            }
            
            String priceLevel = resolvePriceLevel(attraction.getAdmissionFee());
            attraction.setPriceLevel(priceLevel);
            attraction.setIsOpenNow(isOpenNow(attraction.getOpeningHours(), now));
            
            // 计算基础分数
            double baseScore = calculateContextualScore(attraction, profile, preferIndoor, now);
            attraction.setMatchScore(baseScore);
            
            // 按预算分级
            if ("low".equals(priceLevel)) {
                economyList.add(attraction);
            } else if ("medium".equals(priceLevel)) {
                standardList.add(attraction);
            } else if ("high".equals(priceLevel)) {
                luxuryList.add(attraction);
            }
        }
        
        // 排序并限制数量
        economyList.sort((a, b) -> Double.compare(b.getMatchScore(), a.getMatchScore()));
        standardList.sort((a, b) -> Double.compare(b.getMatchScore(), a.getMatchScore()));
        luxuryList.sort((a, b) -> Double.compare(b.getMatchScore(), a.getMatchScore()));
        
        com.jcen.tem.vo.BudgetComparisonVO result = new com.jcen.tem.vo.BudgetComparisonVO();
        
        // 经济版方案
        com.jcen.tem.vo.BudgetComparisonVO.BudgetPlanVO economyPlan = new com.jcen.tem.vo.BudgetComparisonVO.BudgetPlanVO();
        economyPlan.setType("economy");
        economyPlan.setName("经济探索");
        economyPlan.setPriceRange("免费 - MOP 30");
        economyPlan.setAttractions(economyList.stream().limit(limit).map(a -> {
            a.setRecommendationType("economy");
            a.setRecommendationReasons(Arrays.asList("性价比高", "经济实惠"));
            return a;
        }).collect(Collectors.toList()));
        economyPlan.setEstimatedTotal("MOP 0 - 150");
        economyPlan.setFeatures(Arrays.asList("免费景点为主", "步行游览友好", "适合学生/背包客"));
        economyPlan.setSuitableFor("预算有限、喜欢自由行的游客");
        result.setEconomyPlan(economyPlan);
        
        // 适中版方案
        com.jcen.tem.vo.BudgetComparisonVO.BudgetPlanVO standardPlan = new com.jcen.tem.vo.BudgetComparisonVO.BudgetPlanVO();
        standardPlan.setType("standard");
        standardPlan.setName("品质之旅");
        standardPlan.setPriceRange("MOP 30 - 80");
        standardPlan.setAttractions(standardList.stream().limit(limit).map(a -> {
            a.setRecommendationType("standard");
            a.setRecommendationReasons(Arrays.asList("品质优选", "性价比高"));
            return a;
        }).collect(Collectors.toList()));
        standardPlan.setEstimatedTotal("MOP 200 - 500");
        standardPlan.setFeatures(Arrays.asList("热门景点覆盖", "体验与价格平衡", "适合家庭出游"));
        standardPlan.setSuitableFor("追求性价比、希望全面体验的游客");
        result.setStandardPlan(standardPlan);
        
        // 豪华版方案
        com.jcen.tem.vo.BudgetComparisonVO.BudgetPlanVO luxuryPlan = new com.jcen.tem.vo.BudgetComparisonVO.BudgetPlanVO();
        luxuryPlan.setType("luxury");
        luxuryPlan.setName("尊享体验");
        luxuryPlan.setPriceRange("MOP 80+");
        luxuryPlan.setAttractions(luxuryList.stream().limit(limit).map(a -> {
            a.setRecommendationType("luxury");
            a.setRecommendationReasons(Arrays.asList("高端体验", "品质服务"));
            return a;
        }).collect(Collectors.toList()));
        luxuryPlan.setEstimatedTotal("MOP 600+");
        luxuryPlan.setFeatures(Arrays.asList("VIP体验", "特色活动", "专属服务"));
        luxuryPlan.setSuitableFor("追求高品质、深度体验的游客");
        result.setLuxuryPlan(luxuryPlan);
        
        return result;
    }
    
    /**
     * 计算景点情景化分数（辅助方法）
     */
    private double calculateContextualScore(AttractionVO attraction, PreferenceProfile profile, 
                                           boolean preferIndoor, LocalDateTime now) {
        double score = 0.0;
        
        // 天气匹配
        Boolean indoor = attraction.getIndoor();
        if (indoor != null) {
            if (preferIndoor == indoor) {
                score += 2.0;
            }
        }
        
        // 分类偏好
        String category = attraction.getCategory();
        if (category != null) {
            score += profile.categoryWeights.getOrDefault(category, 0) * 2.5;
        }
        
        // 开放时间
        Boolean openNow = isOpenNow(attraction.getOpeningHours(), now);
        if (openNow != null && openNow) {
            score += 2.0;
        }
        
        // 人气度
        if (attraction.getPopularity() != null) {
            score += attraction.getPopularity() * 0.05;
        }
        
        return score;
    }
    
    /**
     * 获取兴趣调查问卷
     */
    public com.jcen.tem.vo.InterestSurveyVO getInterestSurvey() {
        com.jcen.tem.vo.InterestSurveyVO survey = new com.jcen.tem.vo.InterestSurveyVO();
        survey.setSurveyId("interest_survey_v1");
        survey.setTitle("发现您的澳门旅行偏好");
        
        // 分类选项
        survey.setCategoryOptions(Arrays.asList(
            "历史文化", "观光娱乐", "休闲购物", 
            "休闲度假", "教育娱乐", "文化艺术", "宗教文化", "公园"
        ));
        
        // 标签选项
        survey.setTagOptions(Arrays.asList(
            "博物馆", "美食", "购物", "亲子", "夜景", 
            "拍照", "艺术", "自然", "历史", "刺激", "表演", "建筑"
        ));
        
        // 问卷问题
        List<com.jcen.tem.vo.InterestSurveyVO.SurveyQuestionVO> questions = new ArrayList<>();
        
        // 问题1：旅行类型
        com.jcen.tem.vo.InterestSurveyVO.SurveyQuestionVO q1 = new com.jcen.tem.vo.InterestSurveyVO.SurveyQuestionVO();
        q1.setId("travel_type");
        q1.setType("multi");
        q1.setQuestion("您更喜欢哪种类型的旅行体验？（可多选）");
        q1.setOptions(Arrays.asList("文化历史", "自然风光", "购物美食", "娱乐刺激", "休闲放松", "亲子互动"));
        q1.setWeight(3);
        questions.add(q1);
        
        // 问题2：预算偏好
        com.jcen.tem.vo.InterestSurveyVO.SurveyQuestionVO q2 = new com.jcen.tem.vo.InterestSurveyVO.SurveyQuestionVO();
        q2.setId("budget_preference");
        q2.setType("single");
        q2.setQuestion("您的旅行预算偏好是？");
        q2.setOptions(Arrays.asList("经济实惠", "适中消费", "高端体验", "视情况而定"));
        q2.setWeight(2);
        questions.add(q2);
        
        // 问题3：室内室外偏好
        com.jcen.tem.vo.InterestSurveyVO.SurveyQuestionVO q3 = new com.jcen.tem.vo.InterestSurveyVO.SurveyQuestionVO();
        q3.setId("venue_preference");
        q3.setType("single");
        q3.setQuestion("您更偏好哪种游览环境？");
        q3.setOptions(Arrays.asList("室内场馆（博物馆、购物中心等）", "户外景点（公园、观景台等）", "两者都喜欢"));
        q3.setWeight(2);
        questions.add(q3);
        
        // 问题4：行程节奏
        com.jcen.tem.vo.InterestSurveyVO.SurveyQuestionVO q4 = new com.jcen.tem.vo.InterestSurveyVO.SurveyQuestionVO();
        q4.setId("pace_preference");
        q4.setType("single");
        q4.setQuestion("您偏好的旅行节奏是？");
        q4.setOptions(Arrays.asList("轻松慢游", "适中节奏", "紧凑充实"));
        q4.setWeight(1);
        questions.add(q4);
        
        // 问题5：必去标签
        com.jcen.tem.vo.InterestSurveyVO.SurveyQuestionVO q5 = new com.jcen.tem.vo.InterestSurveyVO.SurveyQuestionVO();
        q5.setId("must_have_tags");
        q5.setType("multi");
        q5.setQuestion("以下哪些体验是您特别感兴趣的？（可多选）");
        q5.setOptions(Arrays.asList("世界遗产", "地道美食", "特色表演", "夜景欣赏", "宗教建筑", "现代建筑", "赌场体验", "手信购物"));
        q5.setWeight(3);
        questions.add(q5);
        
        survey.setQuestions(questions);
        return survey;
    }
    
    /**
     * 提交兴趣调查结果并更新用户偏好
     */
    public boolean submitInterestSurvey(String userId, Map<String, Object> answers) {
        log.info("提交兴趣调查 - 用户: {}", userId);
        
        if (userId == null || userId.isEmpty()) {
            return false;
        }
        
        UserDocument user = userRepository.findById(userId).orElse(null);
        if (user == null) {
            return false;
        }
        
        // 解析答案并更新用户偏好
        List<String> interestCategories = new ArrayList<>();
        List<String> interestTags = new ArrayList<>();
        String budgetPreference = "auto";
        
        // 处理旅行类型
        @SuppressWarnings("unchecked")
        List<String> travelTypes = (List<String>) answers.get("travel_type");
        if (travelTypes != null) {
            for (String type : travelTypes) {
                switch (type) {
                    case "文化历史":
                        interestCategories.add("历史文化");
                        interestTags.add("历史");
                        break;
                    case "自然风光":
                        interestCategories.add("公园");
                        interestTags.add("自然");
                        break;
                    case "购物美食":
                        interestCategories.add("休闲购物");
                        interestTags.add("购物");
                        interestTags.add("美食");
                        break;
                    case "娱乐刺激":
                        interestCategories.add("观光娱乐");
                        interestTags.add("刺激");
                        break;
                    case "休闲放松":
                        interestCategories.add("休闲度假");
                        break;
                    case "亲子互动":
                        interestTags.add("亲子");
                        break;
                }
            }
        }
        
        // 处理预算偏好
        String budget = (String) answers.get("budget_preference");
        if (budget != null) {
            switch (budget) {
                case "经济实惠":
                    budgetPreference = "low";
                    break;
                case "适中消费":
                    budgetPreference = "medium";
                    break;
                case "高端体验":
                    budgetPreference = "high";
                    break;
                default:
                    budgetPreference = "auto";
            }
        }
        
        // 处理必去标签
        @SuppressWarnings("unchecked")
        List<String> mustHaveTags = (List<String>) answers.get("must_have_tags");
        if (mustHaveTags != null) {
            for (String tag : mustHaveTags) {
                switch (tag) {
                    case "世界遗产":
                        interestTags.add("世界遗产");
                        break;
                    case "地道美食":
                        interestTags.add("美食");
                        break;
                    case "特色表演":
                        interestTags.add("表演");
                        break;
                    case "夜景欣赏":
                        interestTags.add("夜景");
                        break;
                    case "宗教建筑":
                        interestCategories.add("宗教文化");
                        break;
                    case "现代建筑":
                        interestTags.add("建筑");
                        break;
                    case "手信购物":
                        interestTags.add("购物");
                        break;
                }
            }
        }
        
        // 去重
        user.setInterestCategories(interestCategories.stream().distinct().collect(Collectors.toList()));
        user.setInterestTags(interestTags.stream().distinct().collect(Collectors.toList()));
        user.setBudgetPreference(budgetPreference);
        user.setUpdateTime(new Date());
        
        userRepository.save(user);
        log.info("用户 {} 偏好已更新", userId);
        
        return true;
    }
}
