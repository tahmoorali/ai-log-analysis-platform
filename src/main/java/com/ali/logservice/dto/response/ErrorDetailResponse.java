package com.ali.logservice.dto.response;

import lombok.Builder;
import lombok.Getter;

import java.time.Instant;
import java.util.List;

@Getter
@Builder
public class ErrorDetailResponse {

    private String signature;
    private String serviceName;
    private long count;
    private Instant firstSeen;
    private Instant lastSeen;
    private List<String> correlationIds;
    private List<String> sampleMessages;
}
