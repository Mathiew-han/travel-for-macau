package com.jcen.tem.repository;

import com.jcen.tem.document.UserDocument;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends MongoRepository<UserDocument, String> {
    UserDocument findByUsername(String username);

    boolean existsByUsername(String username);
}
