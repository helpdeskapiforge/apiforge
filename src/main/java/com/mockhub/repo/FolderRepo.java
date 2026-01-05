package com.mockhub.repo;

import com.mockhub.entity.FolderEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FolderRepo extends JpaRepository<FolderEntity, String> {
}
