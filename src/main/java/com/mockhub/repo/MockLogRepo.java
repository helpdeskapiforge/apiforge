package com.mockhub.repo;

import com.mockhub.entity.MockLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MockLogRepo extends JpaRepository<MockLog, Long> {
    List<MockLog> findByWorkspaceIdOrderByCreatedAtDesc(String workspaceId);
}
