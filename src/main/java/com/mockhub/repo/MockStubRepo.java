package com.mockhub.repo;

import com.mockhub.entity.MockStub;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MockStubRepo extends JpaRepository<MockStub, String> {

    List<MockStub> findByWorkspaceIdOrderByPriorityDesc(String workspaceId);
}

