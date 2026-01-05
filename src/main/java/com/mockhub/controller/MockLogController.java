package com.mockhub.controller;

import com.mockhub.entity.MockLog;
import com.mockhub.repo.MockLogRepo;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/logs")
public class MockLogController {

    private final MockLogRepo repo;

    public MockLogController(MockLogRepo repo) {
        this.repo = repo;
    }

    @GetMapping("/{workspaceId}")
    public List<MockLog> getLogs(@PathVariable String workspaceId) {
        return repo.findByWorkspaceIdOrderByCreatedAtDesc(workspaceId);
    }
}
