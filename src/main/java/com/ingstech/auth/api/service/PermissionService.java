package com.ingstech.auth.api.service;

import com.ingstech.auth.api.entity.Role;
import com.ingstech.auth.api.entity.User;
import com.ingstech.auth.api.repository.PermissionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class PermissionService {

    private final PermissionRepository permissionRepository;

    public Set<String> resolvePermissions(User user) {

        Set<String> permissions = new HashSet<>();

        for (Role role : user.getRoles()) {

            Set<String> rolePermissions =
                    permissionRepository.findPermissionsByRole(role.getId());

            permissions.addAll(rolePermissions);
        }

        return permissions;
    }
}