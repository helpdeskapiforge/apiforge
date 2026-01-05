package com.mockhub.dto;

import lombok.Data;

@Data
public class RequestDto {
    private String id;
    private String name;
    private String method;
    private String url;
    private Object params;
    private Object headers;
    private String body;
}
