package com.ingstech.auth.api.config;

import com.ingstech.auth.api.entity.Permission;
import com.ingstech.auth.api.entity.Role;
import com.ingstech.auth.api.entity.User;
import com.ingstech.auth.api.repository.PermissionRepository;
import com.ingstech.auth.api.repository.RoleRepository;
import com.ingstech.auth.api.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;
import java.util.Set;

@Configuration
@RequiredArgsConstructor
public class DatabaseSeeder {

    private final RoleRepository roleRepository;
    private final PermissionRepository permissionRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Bean
    CommandLineRunner seedDatabase() {

        return args -> {

            if (roleRepository.count() > 0) {
                return;
            }

            // PERMISSIONS
            Permission productRead = new Permission();
            productRead.setName("PRODUCT_READ");

            Permission productWrite = new Permission();
            productWrite.setName("PRODUCT_WRITE");

            Permission orderRead = new Permission();
            orderRead.setName("ORDER_READ");

            Permission orderWrite = new Permission();
            orderWrite.setName("ORDER_WRITE");

            // Salvar permissions primeiro (sem children para evitar circular dependency)
            productRead = permissionRepository.save(productRead);
            productWrite = permissionRepository.save(productWrite);
            orderRead = permissionRepository.save(orderRead);
            orderWrite = permissionRepository.save(orderWrite);

            // ROLES - Criar roles COM permissions já definidas
            Role admin = new Role();
            admin.setName("ADMIN");
            admin.setPermissions(Set.of(productRead, productWrite, orderRead, orderWrite));

            Role user = new Role();
            user.setName("USER");
            user.setPermissions(Set.of(productRead, orderRead));

            // Salvar roles (isso vai criar entries em role_permissions automaticamente)
            admin = roleRepository.save(admin);
            user = roleRepository.save(user);

            // USERS - Criar usuários com roles já definidas
            User adminUser = new User();
            adminUser.setEmail("admin@email.com");
            adminUser.setPassword(passwordEncoder.encode("123456"));
            adminUser.setEnabled(true);
            adminUser.setRoles(Set.of(admin));

            User normalUser = new User();
            normalUser.setEmail("user@email.com");
            normalUser.setPassword(passwordEncoder.encode("123456"));
            normalUser.setEnabled(true);
            normalUser.setRoles(Set.of(user));

            // Salvar usuários
            userRepository.saveAll(List.of(adminUser, normalUser));

        };
    }
}
