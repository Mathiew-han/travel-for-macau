package com.jcen.tem.repository;

import com.jcen.tem.document.WeatherDocument;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WeatherRepository extends MongoRepository<WeatherDocument, String> {
    WeatherDocument findByCity(String city);

    WeatherDocument findTopByCityOrderByUpdateTimeDesc(String city);

    boolean existsByCity(String city);
}
