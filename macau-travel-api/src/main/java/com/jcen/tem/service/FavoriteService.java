package com.jcen.tem.service;

import cn.hutool.core.util.StrUtil;
import com.jcen.tem.document.AttractionDocument;
import com.jcen.tem.document.FavoriteDocument;
import com.jcen.tem.dto.FavoriteRequest;
import com.jcen.tem.repository.AttractionRepository;
import com.jcen.tem.repository.FavoriteRepository;
import com.jcen.tem.vo.AttractionVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Slf4j
@Service
public class FavoriteService {

    @Resource
    private FavoriteRepository favoriteRepository;

    @Resource
    private AttractionRepository attractionRepository;

    @Resource
    private MongoTemplate mongoTemplate;

    public boolean addFavorite(String userId, String attractionId) {
        if (StrUtil.isBlank(userId) || StrUtil.isBlank(attractionId)) {
            return false;
        }

        if (favoriteRepository.existsByUserIdAndAttractionId(userId, attractionId)) {
            log.warn("已存在收藏记录: userId={}, attractionId={}", userId, attractionId);
            return false;
        }

        AttractionDocument attraction = attractionRepository.findById(attractionId).orElse(null);
        if (attraction == null) {
            log.warn("景点不存在: attractionId={}", attractionId);
            return false;
        }

        FavoriteDocument favorite = new FavoriteDocument();
        favorite.setUserId(userId);
        favorite.setAttractionId(attractionId);
        favorite.setAttractionName(attraction.getName());
        favorite.setCreateTime(new Date());
        favorite.setVisitStatus("未游览");

        favoriteRepository.save(favorite);
        // 收藏增加景点热度
        if (attraction.getPopularity() != null) {
            attraction.setPopularity(attraction.getPopularity() + 2);
        } else {
            attraction.setPopularity(2);
        }
        attractionRepository.save(attraction);
        return true;
    }

    public boolean removeFavorite(String userId, String attractionId) {
        if (StrUtil.isBlank(userId) || StrUtil.isBlank(attractionId)) {
            return false;
        }

        favoriteRepository.deleteByUserIdAndAttractionId(userId, attractionId);
        return true;
    }

    public List<AttractionVO> getUserFavorites(String userId) {
        List<FavoriteDocument> favorites = favoriteRepository.findByUserId(userId);

        return favorites.stream()
                .map(fav -> {
                    AttractionDocument attraction = attractionRepository.findById(fav.getAttractionId()).orElse(null);
                    if (attraction != null && !attraction.getIsDeleted()) {
                        AttractionVO vo = new AttractionVO();
                        BeanUtils.copyProperties(attraction, vo);

                        if (StrUtil.isNotBlank(attraction.getTags())) {
                            vo.setTags(java.util.Arrays.asList(attraction.getTags().split(",")));
                        }

                        if (StrUtil.isNotBlank(attraction.getImages())) {
                            vo.setImages(java.util.Arrays.asList(attraction.getImages().split(",")));
                        }

                        vo.setIsFavorite(true);
                        return vo;
                    }
                    return null;
                })
                .filter(vo -> vo != null)
                .collect(Collectors.toList());
    }

    public boolean isFavorite(String userId, String attractionId) {
        return favoriteRepository.existsByUserIdAndAttractionId(userId, attractionId);
    }

    public boolean updateVisitStatus(String userId, String attractionId, String visitStatus) {
        Query query = new Query(Criteria.where("userId").is(userId).and("attractionId").is(attractionId));
        FavoriteDocument favorite = mongoTemplate.findOne(query, FavoriteDocument.class);

        if (favorite != null) {
            favorite.setVisitStatus(visitStatus);
            if ("已游览".equals(visitStatus)) {
                favorite.setVisitTime(new Date());
            }
            mongoTemplate.save(favorite);
            return true;
        }
        return false;
    }

    public Map<String, Object> getFavoritesPage(String userId, Integer page, Integer pageSize, String visitStatus, String sort) {
        Query query = new Query(Criteria.where("userId").is(userId));

        if (StrUtil.isNotBlank(visitStatus)) {
            query.addCriteria(Criteria.where("visitStatus").is(visitStatus));
        }

        long total = mongoTemplate.count(query, FavoriteDocument.class);

        org.springframework.data.domain.Sort.Direction sortDirection = org.springframework.data.domain.Sort.Direction.DESC;
        String sortField = "createTime";
        if ("created_at_asc".equals(sort)) {
            sortDirection = org.springframework.data.domain.Sort.Direction.ASC;
        }

        query.with(org.springframework.data.domain.PageRequest.of(page - 1, pageSize, org.springframework.data.domain.Sort.by(sortDirection, sortField)));

        List<FavoriteDocument> favorites = mongoTemplate.find(query, FavoriteDocument.class);

        List<AttractionVO> attractionList = favorites.stream()
                .map(fav -> {
                    AttractionDocument attraction = attractionRepository.findById(fav.getAttractionId()).orElse(null);
                    if (attraction != null && !attraction.getIsDeleted()) {
                        AttractionVO vo = new AttractionVO();
                        BeanUtils.copyProperties(attraction, vo);

                        if (StrUtil.isNotBlank(attraction.getTags())) {
                            vo.setTags(java.util.Arrays.asList(attraction.getTags().split(",")));
                        }

                        if (StrUtil.isNotBlank(attraction.getImages())) {
                            vo.setImages(java.util.Arrays.asList(attraction.getImages().split(",")));
                        }

                        vo.setIsFavorite(true);
                        vo.setVisitStatus(fav.getVisitStatus());
                        vo.setCreated_at(fav.getCreateTime());
                        // 不要覆盖景点的 ID，保留景点的 ID 用于导航
                        // vo.setId(fav.getId()); // 移除这一行，保留景点的 ID
                        return vo;
                    }
                    return null;
                })
                .filter(vo -> vo != null)
                .collect(Collectors.toList());

        Map<String, Object> result = new java.util.HashMap<>();
        result.put("list", attractionList);
        result.put("total", total);
        result.put("page", page);
        result.put("page_size", pageSize);
        result.put("total_pages", (int) Math.ceil((double) total / pageSize));

        return result;
    }

    public boolean updateFavorite(FavoriteRequest request) {
        if (StrUtil.isBlank(request.getFavoriteId())) {
            return false;
        }

        FavoriteDocument favorite = favoriteRepository.findById(request.getFavoriteId()).orElse(null);
        if (favorite == null) {
            log.warn("收藏记录不存在: favoriteId={}", request.getFavoriteId());
            return false;
        }

        if (StrUtil.isNotBlank(request.getVisitStatus())) {
            favorite.setVisitStatus(request.getVisitStatus());
            if ("已游览".equals(request.getVisitStatus())) {
                favorite.setVisitTime(new Date());
            }
        }

        if (StrUtil.isNotBlank(request.getNotes())) {
            favorite.setNotes(request.getNotes());
        }

        favorite.setUpdateTime(new Date());
        favoriteRepository.save(favorite);
        return true;
    }
}
