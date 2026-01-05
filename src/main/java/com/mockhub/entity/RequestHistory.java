package com.mockhub.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

@Entity
@Table(name = "request_history")
@Data
public class RequestHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    private String workspaceId;
    private String method;
    private String url;
    private int status;
    private String time;
    private Instant createdAt = Instant.now();
}
