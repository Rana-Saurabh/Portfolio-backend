package com.rana.portfolio.backend;

import com.rana.portfolio.backend.Repo.UserRepo;
@org.springframework.context.annotation.Configuration
public class SecurityBeans {
    @org.springframework.context.annotation.Bean
    org.springframework.security.crypto.password.PasswordEncoder passwordEncoder() {
        return new org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder();
    }
}

