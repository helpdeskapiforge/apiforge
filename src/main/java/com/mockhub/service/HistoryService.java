package com.mockhub.service;

import com.mockhub.entity.RequestHistory;
import com.mockhub.repo.RequestHistoryRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class HistoryService {

    private final RequestHistoryRepo repo;

    public RequestHistory save(RequestHistory history) {
        return repo.save(history);
    }

    public List<RequestHistory> getByWorkspace(String workspaceId) {
        return repo.findByWorkspaceIdOrderByCreatedAtDesc(workspaceId);
    }
}
