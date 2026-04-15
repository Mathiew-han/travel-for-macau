package com.jcen.tem.repository;

import com.jcen.tem.document.AttractionDocument;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AttractionRepository extends MongoRepository<AttractionDocument, String> {

    List<AttractionDocument> findByIsDeleted(Boolean isDeleted);

    List<AttractionDocument> findByIsDeletedAndCategory(Boolean isDeleted, String category);

    List<AttractionDocument> findByIsDeletedAndIndoor(Boolean isDeleted, Boolean indoor);

    List<AttractionDocument> findByIsDeletedOrderByPopularityDesc(Boolean isDeleted);

    List<AttractionDocument> findByIsDeletedAndDistrict(Boolean isDeleted, String district);

    List<AttractionDocument> findByIsDeletedAndTagsContaining(Boolean isDeleted, String tag);

    AttractionDocument findByName(String name);
}
