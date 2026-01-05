package com.mockhub.controller;

import com.mockhub.dto.*;
import com.mockhub.entity.*;
import com.mockhub.service.CollectionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@CrossOrigin
public class CollectionController {

    private final CollectionService service;

    @GetMapping("/collections/{workspaceId}")
    public List<CollectionResponseDto> getCollections(@PathVariable String workspaceId) {
        return service.getByWorkspace(workspaceId);
    }



    @PostMapping("/collections")
    public CollectionEntity create(@RequestBody CollectionCreateDto dto) {
        return service.createCollection(dto);
    }

    @PostMapping("/folders")
    public FolderResponseDto createFolder(@RequestBody FolderCreateDto dto) {
        return service.createFolder(dto);
    }


    @PostMapping("/requests")
    public RequestEntity createRequest(@RequestBody RequestCreateDto dto) {
        return service.createRequest(dto);
    }

    @DeleteMapping("/requests/{id}")
    public void delete(@PathVariable String id) {
        service.deleteRequest(id);
    }
}
