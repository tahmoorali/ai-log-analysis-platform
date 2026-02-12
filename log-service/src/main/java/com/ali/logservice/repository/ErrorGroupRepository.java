package com.ali.logservice.repository;

import com.ali.logservice.model.ErrorGroup;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ErrorGroupRepository extends MongoRepository<ErrorGroup, String> {
}
