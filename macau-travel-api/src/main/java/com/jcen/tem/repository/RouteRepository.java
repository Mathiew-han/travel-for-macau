package com.jcen.tem.repository;

import com.jcen.tem.document.RouteDocument;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RouteRepository extends MongoRepository<RouteDocument, String> {

    /**
     * 获取用户的所有路线
     */
    List<RouteDocument> findByUserIdAndIsDeletedFalse(String userId);

    /**
     * 获取用户的公开路线
     */
    List<RouteDocument> findByUserIdAndIsPublicTrueAndIsDeletedFalse(String userId);

    /**
     * 获取热门路线
     */
    @Query(value = "{ 'isPublic': true, 'isDeleted': false }", sort = "{ 'viewCount': -1 }")
    List<RouteDocument> findPopularRoutes();

    /**
     * 按名称搜索路线
     */
    List<RouteDocument> findByNameContainingAndIsPublicTrueAndIsDeletedFalse(String name);

    /**
     * 获取包含特定景点的路线
     */
    @Query("{ 'attractionIds': ?0, 'isDeleted': false }")
    List<RouteDocument> findByAttractionId(String attractionId);
}
