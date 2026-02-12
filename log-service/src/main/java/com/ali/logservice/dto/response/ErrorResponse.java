package com.ali.logservice.dto.response;

import lombok.Builder;
import lombok.Data;

import java.time.Instant;

@Data
@Builder
public class ErrorResponse {

    private String errorCode;
    private String message;
    private String path;
    private Instant timestamp;
}
