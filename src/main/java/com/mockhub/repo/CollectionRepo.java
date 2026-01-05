package com.mockhub.repo;

import com.mockhub.entity.CollectionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CollectionRepo extends JpaRepository<CollectionEntity, String> {
    List<CollectionEntity> findByWorkspaceId(String workspaceId);
}
