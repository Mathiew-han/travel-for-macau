package com.jcen.tem.repository;

import com.jcen.tem.document.SurveyDocument;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * 调查记录Repository
 */
@Repository
public interface SurveyRepository extends MongoRepository<SurveyDocument, String> {

    /**
     * 根据用户ID查询最新的调查记录
     */
    Optional<SurveyDocument> findFirstByUserIdOrderBySubmitTimeDesc(String userId);

    /**
     * 检查用户是否已有调查记录
     */
    boolean existsByUserId(String userId);
}
