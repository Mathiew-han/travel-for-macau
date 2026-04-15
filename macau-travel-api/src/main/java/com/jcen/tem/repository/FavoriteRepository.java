package com.jcen.tem.repository;

import com.jcen.tem.document.FavoriteDocument;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FavoriteRepository extends MongoRepository<FavoriteDocument, String> {

    List<FavoriteDocument> findByUserId(String userId);

    boolean existsByUserIdAndAttractionId(String userId, String attractionId);

    void deleteByUserIdAndAttractionId(String userId, String attractionId);
}
