package com.mockhub.dto;

import lombok.Data;
import java.util.Map;
@Data
public class MockStubCreateDto {
    private String workspaceId;
    private String name;

    private String method;
    private String path;

    private Map<String, Object> queryParams;
    private Map<String, Object> headers;
    private String bodyContains;

    private boolean authEnabled;
    private String authType;     // API_KEY | BEARER | BASIC
    private String authKey;
    private String authValue;
    private String authLocation; // HEADER | QUERY

    private int responseStatus;
    private Map<String, Object> responseHeaders;
    private String responseBody;

    private int delayMs;
    private int priority;
}
