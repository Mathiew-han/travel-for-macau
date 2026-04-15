package com.jcen.tem.service;

import cn.hutool.core.util.StrUtil;
import com.jcen.tem.document.AttractionDocument;
import com.jcen.tem.repository.AttractionRepository;
import com.jcen.tem.vo.AttractionVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
public class AttractionService {

    @Resource
    private AttractionRepository attractionRepository;

    @Resource
    private MongoTemplate mongoTemplate;

    @Resource
    private FavoriteService favoriteService;

    public List<AttractionVO> getAllAttractions() {
        List<AttractionDocument> attractions = attractionRepository.findByIsDeleted(false);
        return convertToVOList(attractions, null);
    }

    public List<AttractionVO> getPopularAttractions(Integer limit) {
        List<AttractionDocument> attractions = attractionRepository.findByIsDeletedOrderByPopularityDesc(false)
                .stream()
                .limit(limit)
                .collect(Collectors.toList());
        return convertToVOList(attractions, null);
    }

    public List<AttractionVO> getAttractionsByCategory(String category) {
        List<AttractionDocument> attractions = attractionRepository.findByIsDeletedAndCategory(false, category);
        return convertToVOList(attractions, null);
    }

    public List<AttractionVO> getIndoorAttractions(Boolean isIndoor) {
        List<AttractionDocument> attractions = attractionRepository.findByIsDeletedAndIndoor(false, isIndoor);
        return convertToVOList(attractions, null);
    }

    public List<AttractionVO> getAttractionsByWeather(String weatherCondition, Integer limit) {
        boolean isRainy = weatherCondition.contains("雨");
        List<AttractionDocument> attractions = attractionRepository.findByIsDeletedAndIndoor(false, isRainy);
        return convertToVOList(attractions.stream().limit(limit).collect(Collectors.toList()), null);
    }

    public List<AttractionVO> searchAttractions(String keyword, String district, String category) {
        Query query = new Query(Criteria.where("isDeleted").is(false));

        if (StrUtil.isNotBlank(keyword)) {
            query.addCriteria(Criteria.where("name").regex(keyword, "i"));
        }
        if (StrUtil.isNotBlank(district)) {
            query.addCriteria(Criteria.where("district").is(district));
        }
        if (StrUtil.isNotBlank(category)) {
            query.addCriteria(Criteria.where("category").is(category));
        }

        List<AttractionDocument> attractions = mongoTemplate.find(query, AttractionDocument.class);
        return convertToVOList(attractions, null);
    }

    public AttractionVO getAttractionById(String id) {
        AttractionDocument attraction = attractionRepository.findById(id).orElse(null);
        if (attraction != null && !attraction.getIsDeleted()) {
            return convertToVO(attraction, null);
        }
        return null;
    }

    public List<AttractionVO> getAttractionsByDistrict(String district) {
        List<AttractionDocument> attractions = attractionRepository.findByIsDeletedAndDistrict(false, district);
        return convertToVOList(attractions, null);
    }

    public java.util.Map<String, Object> getAttractionsPage(String keyword, String category, String district, Boolean indoor, String sort, Integer page, Integer pageSize, String userId) {
        Query query = new Query(Criteria.where("isDeleted").is(false));

        if (StrUtil.isNotBlank(keyword)) {
            query.addCriteria(Criteria.where("name").regex(keyword, "i"));
        }

        if (StrUtil.isNotBlank(category)) {
            query.addCriteria(Criteria.where("category").is(category));
        }

        if (StrUtil.isNotBlank(district)) {
            query.addCriteria(Criteria.where("district").is(district));
        }

        if (indoor != null) {
            query.addCriteria(Criteria.where("indoor").is(indoor));
        }

        long total = mongoTemplate.count(query, AttractionDocument.class);

        Sort.Direction sortDirection = Sort.Direction.DESC;
        String sortField = "popularity";

        if (StrUtil.isNotBlank(sort)) {
            if (sort.equals("popularity_asc")) {
                sortDirection = Sort.Direction.ASC;
                sortField = "popularity";
            } else if (sort.equals("name_asc")) {
                sortDirection = Sort.Direction.ASC;
                sortField = "name";
            } else if (sort.equals("name_desc")) {
                sortDirection = Sort.Direction.DESC;
                sortField = "name";
            }
        }

        query.with(PageRequest.of(page - 1, pageSize, Sort.by(sortDirection, sortField)));

        List<AttractionDocument> attractions = mongoTemplate.find(query, AttractionDocument.class);
        List<AttractionVO> voList = attractions.stream()
                .map(doc -> convertToVO(doc, userId))
                .collect(Collectors.toList());

        java.util.Map<String, Object> result = new java.util.HashMap<>();
        result.put("list", voList);
        result.put("total", total);
        result.put("page", page);
        result.put("page_size", pageSize);
        result.put("total_pages", (int) Math.ceil((double) total / pageSize));

        return result;
    }

    public Boolean updateAttraction(String id, java.util.Map<String, Object> updateData) {
        try {
            AttractionDocument attraction = attractionRepository.findById(id).orElse(null);
            if (attraction == null || attraction.getIsDeleted()) {
                return false;
            }

            // 更新图片字段
            if (updateData.containsKey("images")) {
                Object imagesObj = updateData.get("images");
                if (imagesObj instanceof java.util.List) {
                    java.util.List<String> images = (java.util.List<String>) imagesObj;
                    attraction.setImages(String.join(",", images));
                }
            }

            if (updateData.containsKey("image")) {
                attraction.setImage((String) updateData.get("image"));
            }

            attraction.setUpdateTime(new java.util.Date());
            attractionRepository.save(attraction);
            
            log.info("更新景点成功: id={}, images={}", id, attraction.getImages());
            return true;
        } catch (Exception e) {
            log.error("更新景点失败: id={}, error={}", id, e.getMessage());
            throw new RuntimeException("更新景点失败: " + e.getMessage());
        }
    }

    private List<AttractionVO> convertToVOList(List<AttractionDocument> documents, String userId) {
        return documents.stream()
                .map(doc -> convertToVO(doc, userId))
                .collect(Collectors.toList());
    }

    private AttractionVO convertToVO(AttractionDocument document, String userId) {
        AttractionVO vo = new AttractionVO();
        BeanUtils.copyProperties(document, vo);

        if (StrUtil.isNotBlank(document.getTags())) {
            vo.setTags(java.util.Arrays.asList(document.getTags().split(",")));
        }

        if (StrUtil.isNotBlank(document.getImages())) {
            vo.setImages(java.util.Arrays.asList(document.getImages().split(",")));
        }

        if (StrUtil.isNotBlank(userId)) {
            vo.setIsFavorite(favoriteService.isFavorite(userId, document.getId()));
        } else {
            vo.setIsFavorite(false);
        }

        return vo;
    }
}
