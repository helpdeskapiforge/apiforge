package com.mockhub.controller;

import com.mockhub.dto.MockStubCreateDto;
import com.mockhub.entity.MockStub;
import com.mockhub.repo.MockStubRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/mock-stubs")
@RequiredArgsConstructor
@CrossOrigin
public class MockAdminController {

    private final MockStubRepo repo;

    @PostMapping
    public MockStub create(@RequestBody MockStubCreateDto dto) {

        MockStub stub = MockStub.builder()
                .workspaceId(dto.getWorkspaceId())
                .name(dto.getName())

                // request matching
                .method(dto.getMethod())
                .path(dto.getPath())
                .queryParams(dto.getQueryParams())
                .headers(dto.getHeaders())
                .bodyContains(dto.getBodyContains())

                // auth simulation
                .authEnabled(dto.isAuthEnabled())
                .authType(dto.getAuthType())
                .authKey(dto.getAuthKey())
                .authValue(dto.getAuthValue())
                .authLocation(dto.getAuthLocation())

                // response
                .responseStatus(dto.getResponseStatus())
                .responseHeaders(dto.getResponseHeaders())
                .responseBody(dto.getResponseBody())
                .delayMs(dto.getDelayMs())

                // priority
                .priority(dto.getPriority())
                .build();

        return repo.save(stub);
    }

    @GetMapping("/{workspaceId}")
    public List<MockStub> list(@PathVariable String workspaceId) {
        return repo.findByWorkspaceIdOrderByPriorityDesc(workspaceId);
    }
}
