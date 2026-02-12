package com.ali.logservice.repository;

import com.ali.logservice.model.LogEntry;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface LogRepository extends MongoRepository<LogEntry, String> {

    List<LogEntry> findBySignature(String signature);

}
