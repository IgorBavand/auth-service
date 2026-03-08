package com.ingstech.auth.api.repository;

import com.ingstech.auth.api.entity.Permission;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Set;
import java.util.UUID;

public interface PermissionRepository extends JpaRepository<Permission, UUID> {

    @Query(value = """
        WITH RECURSIVE permission_tree AS (
            SELECT p.id, p.name
            FROM permissions p
            JOIN role_permissions rp ON rp.permission_id = p.id
            WHERE rp.role_id = :roleId

            UNION

            SELECT p2.id, p2.name
            FROM permissions p2
            JOIN permission_hierarchy ph ON ph.child_id = p2.id
            JOIN permission_tree pt ON pt.id = ph.parent_id
        )
        SELECT name FROM permission_tree
    """, nativeQuery = true)
    Set<String> findPermissionsByRole(UUID roleId);

}