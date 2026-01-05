package com.mockhub.dto;



import lombok.Data;

import java.util.List;

@Data
public class CollectionResponseDto {
    private String id;
    private String name;
    private String workspaceId;
    private List<FolderDto> folders;
}
