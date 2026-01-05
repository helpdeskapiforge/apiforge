package com.mockhub.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
public class MockLog {

    @Id
    @GeneratedValue
    private Long id;

    private String workspaceId;
    private String stubId;
    private String stubName;

    private String method;
    private String path;

    private int responseStatus;
    private long executionTimeMs;

    @Column(columnDefinition = "TEXT")
    private String requestBody;

    @Column(columnDefinition = "TEXT")
    private String responseBody;

    private LocalDateTime createdAt = LocalDateTime.now();
}
