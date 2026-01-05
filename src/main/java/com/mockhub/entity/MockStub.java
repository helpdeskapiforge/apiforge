package com.mockhub.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.util.Map;
@Entity
@Table(name = "mock_stubs")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MockStub {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    private String workspaceId;
    private String name;

    private String method;
    private String path;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb")
    private Map<String, Object> queryParams;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb")
    private Map<String, Object> headers;

    private String bodyContains;

    private boolean authEnabled = false;
    private String authType;     // API_KEY | BEARER | BASIC

    private String authKey;
    private String authValue;
    private String authLocation;



    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb")
    private Map<String, Object> responseHeaders;

    @Column(columnDefinition = "text")
    private String responseBody;

    private int responseStatus = 200;
    private int delayMs = 0;
    private int priority = 0;

}
