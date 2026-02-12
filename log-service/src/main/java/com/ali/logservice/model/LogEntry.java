package com.ali.logservice.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "logs")
public class LogEntry {

    @Id
    private String id;

    @Indexed
    private String serviceName;

    @Indexed
    private String level;

    private String message;

    @Indexed
    private Instant timestamp;

    @Indexed
    private String correlationId;

    @Indexed
    private String signature; // only for ERROR logs
}
