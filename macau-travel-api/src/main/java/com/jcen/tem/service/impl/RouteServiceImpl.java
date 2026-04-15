package com.jcen.tem.service.impl;

import com.jcen.tem.document.AttractionDocument;
import com.jcen.tem.document.RouteDocument;
import com.jcen.tem.dto.RoutePlanRequest;
import com.jcen.tem.repository.AttractionRepository;
import com.jcen.tem.repository.RouteRepository;
import com.jcen.tem.service.RouteService;
import com.jcen.tem.vo.AttractionVO;
import com.jcen.tem.vo.RouteVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;

@Slf4j
@Service
public class RouteServiceImpl implements RouteService {

    @Resource
    private RouteRepository routeRepository;

    @Resource
    private AttractionRepository attractionRepository;

    @Override
    public Map<String, Object> planRoute(RoutePlanRequest request) {
        try {
            // 获取起点和终点
            Map<String, Object> startPoint = request.getStartPoint();
            Map<String, Object> endPoint = request.getEndPoint();

            if (startPoint == null || endPoint == null) {
                throw new RuntimeException("起点和终点不能为空");
            }

            // 提取坐标
            Double startLng = ((Number) startPoint.get("longitude")).doubleValue();
            Double startLat = ((Number) startPoint.get("latitude")).doubleValue();
            Double endLng = ((Number) endPoint.get("longitude")).doubleValue();
            Double endLat = ((Number) endPoint.get("latitude")).doubleValue();

            // 计算距离（使用Haversine公式）
            double distance = calculateDistance(startLat, startLng, endLat, endLng);

            // 估算时间（步行速度5km/h）
            long duration = (long) (distance / 5 * 3600);

            // 构建polyline（字符串格式）
            String polylineString = startLng + "," + startLat + ";" + endLng + "," + endLat;

            // 构建步骤信息
            List<Map<String, Object>> steps = new ArrayList<>();
            Map<String, Object> step = new HashMap<>();
            step.put("order", 1);
            step.put("instruction", "前往目的地");
            step.put("distance", distance * 1000); // 转换为米
            step.put("duration", duration);
            step.put("startLocation", startPoint.get("name"));
            step.put("endLocation", endPoint.get("name"));
            steps.add(step);

            // 构建paths
            List<Map<String, Object>> paths = new ArrayList<>();
            Map<String, Object> path = new HashMap<>();
            path.put("distance", distance * 1000);
            path.put("duration", duration);
            path.put("steps", steps);
            path.put("polyline", polylineString);
            paths.add(path);

            Map<String, Object> result = new HashMap<>();
            result.put("distance", distance * 1000); // 转换为米
            result.put("duration", duration);
            result.put("paths", paths);
            result.put("steps", steps);

            return result;
        } catch (Exception e) {
            log.error("路线规划失败", e);
            throw new RuntimeException("路线规划失败: " + e.getMessage());
        }
    }

    @Override
    public Boolean saveRoute(RoutePlanRequest.SaveRouteRequest request) {
        try {
            RouteDocument route = new RouteDocument();
            route.setUserId(request.getUserId());
            route.setName(request.getName());
            route.setDescription(request.getDescription());
            route.setAttractionIds(request.getAttractionIds());
            route.setTransportMode(request.getTransportMode());
            route.setStrategy(request.getStrategy());
            route.setDistance(request.getDistance());
            route.setDuration(request.getDuration());
            route.setIsPublic(request.getIsPublic() != null ? request.getIsPublic() : false);
            route.setViewCount(0);
            route.setShareCount(0);
            route.setIsDeleted(false);
            route.setCreateTime(new Date());
            route.setUpdateTime(new Date());

            routeRepository.save(route);
            return true;
        } catch (Exception e) {
            log.error("保存路线失败", e);
            throw new RuntimeException("保存路线失败: " + e.getMessage());
        }
    }

    @Override
    public List<RouteVO> getUserRoutes(String userId) {
        try {
            List<RouteDocument> routes = routeRepository.findByUserIdAndIsDeletedFalse(userId);
            return routes.stream()
                    .map(this::convertToVO)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            log.error("获取用户路线失败", e);
            return new ArrayList<>();
        }
    }

    @Override
    public RouteVO getRouteDetail(String routeId) {
        try {
            Optional<RouteDocument> route = routeRepository.findById(routeId);
            if (route.isPresent() && !route.get().getIsDeleted()) {
                increaseViewCount(routeId);
                return convertToVO(route.get());
            }
            throw new RuntimeException("路线不存在");
        } catch (Exception e) {
            log.error("获取路线详情失败", e);
            throw new RuntimeException("获取路线详情失败: " + e.getMessage());
        }
    }

    @Override
    public Boolean updateRoute(String routeId, RoutePlanRequest.UpdateRouteRequest request) {
        try {
            Optional<RouteDocument> route = routeRepository.findById(routeId);
            if (route.isPresent()) {
                RouteDocument doc = route.get();
                if (request.getName() != null) {
                    doc.setName(request.getName());
                }
                if (request.getDescription() != null) {
                    doc.setDescription(request.getDescription());
                }
                if (request.getIsPublic() != null) {
                    doc.setIsPublic(request.getIsPublic());
                }
                doc.setUpdateTime(new Date());
                routeRepository.save(doc);
                return true;
            }
            throw new RuntimeException("路线不存在");
        } catch (Exception e) {
            log.error("更新路线失败", e);
            throw new RuntimeException("更新路线失败: " + e.getMessage());
        }
    }

    @Override
    public Boolean deleteRoute(String routeId) {
        try {
            Optional<RouteDocument> route = routeRepository.findById(routeId);
            if (route.isPresent()) {
                RouteDocument doc = route.get();
                doc.setIsDeleted(true);
                doc.setUpdateTime(new Date());
                routeRepository.save(doc);
                return true;
            }
            throw new RuntimeException("路线不存在");
        } catch (Exception e) {
            log.error("删除路线失败", e);
            throw new RuntimeException("删除路线失败: " + e.getMessage());
        }
    }

    @Override
    public Boolean shareRoute(String routeId) {
        try {
            Optional<RouteDocument> route = routeRepository.findById(routeId);
            if (route.isPresent()) {
                RouteDocument doc = route.get();
                doc.setShareCount(doc.getShareCount() + 1);
                doc.setUpdateTime(new Date());
                routeRepository.save(doc);
                return true;
            }
            throw new RuntimeException("路线不存在");
        } catch (Exception e) {
            log.error("分享路线失败", e);
            throw new RuntimeException("分享路线失败: " + e.getMessage());
        }
    }

    @Override
    public List<RouteVO> getPopularRoutes(Integer limit) {
        try {
            List<RouteDocument> routes = routeRepository.findPopularRoutes();
            return routes.stream()
                    .limit(limit != null ? limit : 10)
                    .map(this::convertToVO)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            log.error("获取热门路线失败", e);
            return new ArrayList<>();
        }
    }

    @Override
    public List<RouteVO> searchRoutes(String keyword) {
        try {
            List<RouteDocument> routes = routeRepository.findByNameContainingAndIsPublicTrueAndIsDeletedFalse(keyword);
            return routes.stream()
                    .map(this::convertToVO)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            log.error("搜索路线失败", e);
            return new ArrayList<>();
        }
    }

    @Override
    public void increaseViewCount(String routeId) {
        try {
            Optional<RouteDocument> route = routeRepository.findById(routeId);
            if (route.isPresent()) {
                RouteDocument doc = route.get();
                doc.setViewCount(doc.getViewCount() + 1);
                routeRepository.save(doc);
            }
        } catch (Exception e) {
            log.error("增加浏览次数失败", e);
        }
    }

    /**
     * 计算路线信息
     */
    private Map<String, Object> calculateRoute(List<AttractionDocument> attractions, String transportMode, String strategy) {
        Map<String, Object> result = new HashMap<>();

        // 计算总距离和时间（简化版本，实际应调用高德地图API）
        double totalDistance = 0;
        long totalDuration = 0;
        List<Map<String, Object>> steps = new ArrayList<>();

        for (int i = 0; i < attractions.size() - 1; i++) {
            AttractionDocument from = attractions.get(i);
            AttractionDocument to = attractions.get(i + 1);

            // 使用Haversine公式计算两点间距离
            double distance = calculateDistance(
                    from.getLatitude(), from.getLongitude(),
                    to.getLatitude(), to.getLongitude()
            );
            totalDistance += distance;

            // 估算时间（简化版本）
            long stepDuration;
            if ("driving".equals(transportMode)) {
                stepDuration = (long) (distance / 50 * 3600); // 假设平均速度50km/h
            } else {
                stepDuration = (long) (distance / 5 * 3600); // 假设步行速度5km/h
            }
            totalDuration += stepDuration;

            // 创建步骤信息
            Map<String, Object> step = new HashMap<>();
            step.put("order", i + 1);
            step.put("instruction", String.format("前往 %s", to.getName()));
            step.put("distance", distance * 1000); // 转换为米
            step.put("duration", stepDuration);
            step.put("startLocation", from.getName());
            step.put("endLocation", to.getName());
            steps.add(step);
        }

        // 构建polyline（字符串格式，用于高德地图显示）
        StringBuilder polylineBuilder = new StringBuilder();
        for (int i = 0; i < attractions.size(); i++) {
            AttractionDocument attraction = attractions.get(i);
            if (i > 0) {
                polylineBuilder.append(";");
            }
            polylineBuilder.append(attraction.getLongitude()).append(",").append(attraction.getLatitude());
        }
        String polylineString = polylineBuilder.toString();

        // 构建paths
        List<Map<String, Object>> paths = new ArrayList<>();
        Map<String, Object> path = new HashMap<>();
        path.put("distance", totalDistance * 1000);
        path.put("duration", totalDuration);
        path.put("steps", steps);
        path.put("polyline", polylineString);
        paths.add(path);

        result.put("distance", totalDistance * 1000); // 转换为米
        result.put("duration", totalDuration);
        result.put("paths", paths);
        result.put("steps", steps);

        return result;
    }

    /**
     * 使用Haversine公式计算两点间距离（km）
     */
    private double calculateDistance(double lat1, double lon1, double lat2, double lon2) {
        final int R = 6371; // 地球半径（km）

        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);

        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2) +
                Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2)) *
                        Math.sin(dLon / 2) * Math.sin(dLon / 2);

        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));

        return R * c;
    }

    /**
     * 转换为VO
     */
    private RouteVO convertToVO(RouteDocument doc) {
        RouteVO vo = new RouteVO();
        vo.setId(doc.getId());
        vo.setName(doc.getName());
        vo.setDescription(doc.getDescription());
        vo.setTransportMode(doc.getTransportMode());
        vo.setStrategy(doc.getStrategy());
        vo.setDistance(doc.getDistance());
        vo.setDuration(doc.getDuration());
        vo.setAttractionCount(doc.getAttractionIds() != null ? doc.getAttractionIds().size() : 0);
        vo.setViewCount(doc.getViewCount());
        vo.setShareCount(doc.getShareCount());
        vo.setIsPublic(doc.getIsPublic());
        vo.setCreateTime(doc.getCreateTime());
        vo.setUpdateTime(doc.getUpdateTime());

        // 获取景点信息
        if (doc.getAttractionIds() != null && !doc.getAttractionIds().isEmpty()) {
            List<AttractionVO> attractions = new ArrayList<>();
            for (String attractionId : doc.getAttractionIds()) {
                Optional<AttractionDocument> attraction = attractionRepository.findById(attractionId);
                if (attraction.isPresent()) {
                    attractions.add(convertAttractionToVO(attraction.get()));
                }
            }
            vo.setAttractions(attractions);
        }

        return vo;
    }

    /**
     * 转换景点为VO
     */
    private AttractionVO convertAttractionToVO(AttractionDocument doc) {
        AttractionVO vo = new AttractionVO();
        vo.setId(doc.getId());
        vo.setName(doc.getName());
        vo.setDescription(doc.getDescription());
        vo.setAddress(doc.getAddress());
        vo.setLongitude(doc.getLongitude());
        vo.setLatitude(doc.getLatitude());
        vo.setImage(doc.getImage());
        vo.setCategory(doc.getCategory());
        vo.setPopularity(doc.getPopularity());
        return vo;
    }
}
