package com.mockhub.repo;

import com.mockhub.entity.RequestHistory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RequestHistoryRepo extends JpaRepository<RequestHistory, String> {
    List<RequestHistory> findByWorkspaceIdOrderByCreatedAtDesc(String workspaceId);
}
