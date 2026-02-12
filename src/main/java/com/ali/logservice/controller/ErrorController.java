package com.ali.logservice.controller;

import com.ali.logservice.dto.response.ApiResponse;
import com.ali.logservice.dto.response.ErrorDetailResponse;
import com.ali.logservice.dto.response.ErrorGroupResponse;
import com.ali.logservice.service.LogService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/errors")
@RequiredArgsConstructor
public class ErrorController {

    private final LogService logService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<ErrorGroupResponse>>> getAllErrors() {

        List<ErrorGroupResponse> errors = logService.getAllErrorGroups();

        ApiResponse<List<ErrorGroupResponse>> response =
                ApiResponse.<List<ErrorGroupResponse>>builder()
                        .status("SUCCESS")
                        .message("Error groups fetched successfully")
                        .data(errors)
                        .timestamp(Instant.now())
                        .build();

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{signature}")
    public ResponseEntity<ApiResponse<ErrorDetailResponse>> getErrorDetails(
            @PathVariable String signature) {

        ErrorDetailResponse details = logService.getErrorDetails(signature);

        ApiResponse<ErrorDetailResponse> response =
                ApiResponse.<ErrorDetailResponse>builder()
                        .status("SUCCESS")
                        .message("Error details fetched successfully")
                        .data(details)
                        .timestamp(Instant.now())
                        .build();

        return ResponseEntity.ok(response);
    }

}
