package com.ali.logservice.controller;

import com.ali.logservice.dto.request.LogRequest;
import com.ali.logservice.dto.response.ApiResponse;
import com.ali.logservice.model.LogEntry;
import com.ali.logservice.service.LogService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;

@RestController
@RequestMapping("/logs")
@RequiredArgsConstructor
public class LogController {

    private final LogService logService;

    @PostMapping
    public ResponseEntity<ApiResponse<LogEntry>> createLog(
            @Valid @RequestBody LogRequest request) {

        LogEntry savedLog = logService.saveLog(request);

        ApiResponse<LogEntry> response = ApiResponse.<LogEntry>builder()
                .status("SUCCESS")
                .message("Log stored successfully")
                .data(savedLog)
                .timestamp(Instant.now())
                .build();

        return ResponseEntity.ok(response);
    }
}
