package com.mockhub.service;

import com.mockhub.dto.*;
import com.mockhub.entity.*;
import com.mockhub.repo.*;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CollectionService {

    private final CollectionRepo collectionRepo;
    private final FolderRepo folderRepo;
    private final RequestRepo requestRepo;
    private final ObjectMapper objectMapper;



    public CollectionEntity createCollection(CollectionCreateDto dto) {
        CollectionEntity c = new CollectionEntity();
        c.setName(dto.getName());
        c.setWorkspaceId(dto.getWorkspaceId());
        return collectionRepo.save(c);
    }

    public FolderResponseDto createFolder(FolderCreateDto dto) {
        CollectionEntity collection = collectionRepo.findById(dto.getCollectionId())
                .orElseThrow();

        FolderEntity folder = new FolderEntity();
        folder.setName(dto.getName());
        folder.setCollection(collection);

        FolderEntity saved = folderRepo.save(folder);

        return new FolderResponseDto(
                saved.getId(),
                saved.getName()
        );
    }


    @Transactional
    public RequestEntity createRequest(RequestCreateDto dto) {

        FolderEntity folder = folderRepo.findById(dto.getFolderId())
                .orElseThrow(() -> new RuntimeException("Folder not found"));

        RequestEntity req = new RequestEntity();
        req.setName(dto.getName());
        req.setMethod(dto.getMethod());
        req.setUrl(dto.getUrl());
        req.setBody(dto.getBody());
        req.setParams(dto.getParams());
        req.setHeaders(dto.getHeaders());
        req.setFolder(folder);

        requestRepo.save(req);
        return req;
    }


    public void deleteRequest(String id) {
        requestRepo.deleteById(id);
    }

    public List<CollectionResponseDto> getByWorkspace(String workspaceId) {
        return collectionRepo.findByWorkspaceId(workspaceId)
                .stream()
                .map(this::mapCollection)
                .toList();
    }

    private CollectionResponseDto mapCollection(CollectionEntity c) {
        CollectionResponseDto dto = new CollectionResponseDto();
        dto.setId(c.getId());
        dto.setName(c.getName());
        dto.setWorkspaceId(c.getWorkspaceId());

        dto.setFolders(
                c.getFolders().stream().map(this::mapFolder).toList()
        );

        return dto;
    }

    private FolderDto mapFolder(FolderEntity f) {
        FolderDto dto = new FolderDto();
        dto.setId(f.getId());
        dto.setName(f.getName());

        dto.setRequests(
                f.getRequests().stream().map(this::mapRequest).toList()
        );

        return dto;
    }

    private RequestDto mapRequest(RequestEntity r) {
        RequestDto dto = new RequestDto();
        dto.setId(r.getId());
        dto.setName(r.getName());
        dto.setMethod(r.getMethod());
        dto.setUrl(r.getUrl());
        dto.setBody(r.getBody());

        // ✅ DIRECT mapping — already deserialized by Hibernate
        dto.setParams(r.getParams());
        dto.setHeaders(r.getHeaders());

        return dto;
    }



}
