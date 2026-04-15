package com.jcen.tem.service;

import com.jcen.tem.document.RouteDocument;
import com.jcen.tem.dto.RoutePlanRequest;
import com.jcen.tem.vo.RouteVO;

import java.util.List;
import java.util.Map;

public interface RouteService {

    /**
     * 规划路线
     */
    Map<String, Object> planRoute(RoutePlanRequest request);

    /**
     * 保存路线
     */
    Boolean saveRoute(RoutePlanRequest.SaveRouteRequest request);

    /**
     * 获取用户的路线列表
     */
    List<RouteVO> getUserRoutes(String userId);

    /**
     * 获取路线详情
     */
    RouteVO getRouteDetail(String routeId);

    /**
     * 更新路线
     */
    Boolean updateRoute(String routeId, RoutePlanRequest.UpdateRouteRequest request);

    /**
     * 删除路线
     */
    Boolean deleteRoute(String routeId);

    /**
     * 分享路线
     */
    Boolean shareRoute(String routeId);

    /**
     * 获取热门路线
     */
    List<RouteVO> getPopularRoutes(Integer limit);

    /**
     * 搜索路线
     */
    List<RouteVO> searchRoutes(String keyword);

    /**
     * 增加浏览次数
     */
    void increaseViewCount(String routeId);
}
