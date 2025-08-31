package com.room911.room911_api.bootstrap;

import com.room911.room911_api.auth.AdminUser;
import com.room911.room911_api.auth.AdminUserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SeedData {

    @Bean
    CommandLineRunner seedAdmin(AdminUserRepository repo) {
        return args -> {
            if (repo.findByUsername("admin").isEmpty()) {
                repo.save(AdminUser.builder()
                        .username("admin")
                        .password("admin123") // DEV: simple, sin hashing
                        .role("ADMIN")
                        .build());
            }
        };
    }
}
