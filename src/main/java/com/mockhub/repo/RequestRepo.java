package com.mockhub.repo;

import com.mockhub.entity.RequestEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RequestRepo extends JpaRepository<RequestEntity, String> {
}
