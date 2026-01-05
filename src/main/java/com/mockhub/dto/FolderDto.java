package com.mockhub.dto;

import lombok.Data;

import java.util.List;

@Data
public class FolderDto {
    private String id;
    private String name;
    private List<RequestDto> requests;
}
