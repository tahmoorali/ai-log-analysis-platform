package com.ali.logservice.service;

import com.ali.logservice.dto.request.LogRequest;
import com.ali.logservice.dto.response.ErrorDetailResponse;
import com.ali.logservice.dto.response.ErrorGroupResponse;
import com.ali.logservice.exception.ResourceNotFoundException;
import com.ali.logservice.model.ErrorGroup;
import com.ali.logservice.model.LogEntry;
import com.ali.logservice.repository.ErrorGroupRepository;
import com.ali.logservice.repository.LogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


import java.util.stream.Collectors;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class LogService {

    private final LogRepository logRepository;
    private final ErrorGroupRepository errorGroupRepository;
    private final SignatureService signatureService;

    public LogEntry saveLog(LogRequest request) {

        String signature = signatureService.generateSignature(
                request.getServiceName(),
                request.getLevel(),
                request.getMessage()
        );

        LogEntry logEntry = LogEntry.builder()
                .serviceName(request.getServiceName())
                .level(request.getLevel())
                .message(request.getMessage())
                .timestamp(request.getTimestamp())   // keep original log time
                .correlationId(request.getCorrelationId())
                .signature(signature)
                .build();

        logRepository.save(logEntry);

        // Maintain error group only for ERROR logs
        if (signature != null) {
            updateErrorGroup(signature, request.getServiceName());
        }

        return logEntry;
    }

    private void updateErrorGroup(String signature, String serviceName) {

        Instant now = Instant.now();

        Optional<ErrorGroup> existingGroup = errorGroupRepository.findById(signature);

        if (existingGroup.isPresent()) {

            ErrorGroup group = existingGroup.get();
            group.setCount(group.getCount() + 1);
            group.setLastSeen(now);

            errorGroupRepository.save(group);

        } else {

            ErrorGroup newGroup = ErrorGroup.builder()
                    .signature(signature)
                    .serviceName(serviceName)
                    .count(1)
                    .firstSeen(now)
                    .lastSeen(now)
                    .build();

            errorGroupRepository.save(newGroup);
        }
    }

    public List<ErrorGroupResponse> getAllErrorGroups() {

        return errorGroupRepository.findAll()
                .stream()
                .map(group -> ErrorGroupResponse.builder()
                        .signature(group.getSignature())
                        .serviceName(group.getServiceName())
                        .count(group.getCount())
                        .firstSeen(group.getFirstSeen())
                        .lastSeen(group.getLastSeen())
                        .build())
                .collect(Collectors.toList());
    }

    public ErrorDetailResponse getErrorDetails(String signature) {

        ErrorGroup group = errorGroupRepository.findById(signature)
                .orElseThrow(() -> new ResourceNotFoundException("Error group not found"));

        List<LogEntry> logs = logRepository.findBySignature(signature);

        List<String> correlationIds = logs.stream()
                .map(LogEntry::getCorrelationId)
                .filter(id -> id != null && !id.isBlank())
                .distinct()
                .collect(Collectors.toList());

        List<String> sampleMessages = logs.stream()
                .map(LogEntry::getMessage)
                .distinct()
                .limit(5)
                .collect(Collectors.toList());

        return ErrorDetailResponse.builder()
                .signature(group.getSignature())
                .serviceName(group.getServiceName())
                .count(group.getCount())
                .firstSeen(group.getFirstSeen())
                .lastSeen(group.getLastSeen())
                .correlationIds(correlationIds)
                .sampleMessages(sampleMessages)
                .build();
    }

}
