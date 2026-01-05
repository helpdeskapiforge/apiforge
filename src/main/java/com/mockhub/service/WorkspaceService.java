package com.mockhub.service;

import com.mockhub.entity.User;
import com.mockhub.entity.WorkspaceEntity;
import com.mockhub.repo.UserRepo;
import com.mockhub.repo.WorkspaceRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class WorkspaceService {

    private final WorkspaceRepo repo;
    private final UserRepo userRepo;

    public List<WorkspaceEntity> getMyWorkspaces() {

        String email = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        User user = userRepo.findByEmail(email).orElseThrow();

        return repo.findByUserId(user.getId());
    }

    public WorkspaceEntity createWorkspace(String name) {

        String email = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        User user = userRepo.findByEmail(email).orElseThrow();

        WorkspaceEntity ws = new WorkspaceEntity();
        ws.setName(name);
        ws.setUserId(user.getId());

        return repo.save(ws);
    }
}
