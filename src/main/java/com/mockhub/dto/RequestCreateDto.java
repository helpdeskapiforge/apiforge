package com.mockhub.dto;

import lombok.Data;

import java.util.Map;

@Data
public class RequestCreateDto {
    private String folderId;
    private String name;
    private String method;
    private String url;
    private Map<String, Object> params;
    private Map<String, Object> headers;
    private String body;
}
