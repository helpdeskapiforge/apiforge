package com.mockhub.repo;

import com.mockhub.entity.WorkspaceEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface WorkspaceRepo extends JpaRepository<WorkspaceEntity, String> {
    List<WorkspaceEntity> findByUserId(String userId);
    Optional<WorkspaceEntity> findByIdAndUserId(String id, String userId);
}
