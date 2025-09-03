package com.rana.portfolio.backend;

import com.rana.portfolio.backend.Entity.User;
import com.rana.portfolio.backend.Repo.UserRepo;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;

@Configuration
public class AdminSeeder {

    @Bean
    CommandLineRunner seedAdmin(UserRepo users, PasswordEncoder encoder) {
        return args -> {
            String adminEmail = System.getenv().getOrDefault("ADMIN_EMAIL", "admin@yourdomain.com");
            String adminPass  = System.getenv().getOrDefault("ADMIN_PASSWORD", "ChangeThisStrong!");
            users.findByEmail(adminEmail).orElseGet(() -> {
                User u = new User();
                u.setEmail(adminEmail);
                u.setPasswordHash(encoder.encode(adminPass));
                u.setRoles(List.of("ROLE_ADMIN"));
                return users.save(u);
            });
        };
    }
}
