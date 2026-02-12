package com.ali.logservice.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "error_groups")
public class ErrorGroup {

    @Id
    private String signature;

    @Indexed
    private String serviceName;

    private long count;

    private Instant firstSeen;

    private Instant lastSeen;

    private String aiSummary; // populated later by AI service
}
