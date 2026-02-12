package com.ali.logservice.dto.response;

import lombok.Builder;
import lombok.Data;

import java.time.Instant;

@Data
@Builder
public class ErrorGroupResponse {

    private String signature;
    private String serviceName;
    private long count;
    private Instant firstSeen;
    private Instant lastSeen;
}
