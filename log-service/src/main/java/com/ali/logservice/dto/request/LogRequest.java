package com.ali.logservice.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.Instant;
@Data
public class LogRequest {

    @NotBlank
    private String serviceName;
    @NotBlank
    private String level;
    @NotBlank
    private String message;
    @NotNull
    private Instant timestamp;
    private String correlationId;

}
