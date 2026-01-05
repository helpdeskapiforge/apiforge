package com.mockhub.controller;

import com.mockhub.entity.RequestHistory;
import com.mockhub.service.HistoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/history")
@RequiredArgsConstructor
@CrossOrigin
public class HistoryController {

    private final HistoryService service;

    @PostMapping
    public RequestHistory log(@RequestBody RequestHistory history) {
        return service.save(history);
    }

    @GetMapping("/{workspaceId}")
    public List<RequestHistory> get(@PathVariable String workspaceId) {
        return service.getByWorkspace(workspaceId);
    }
}
