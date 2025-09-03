package com.rana.portfolio.backend.controller;

import com.rana.portfolio.backend.Repo.UserRepo;
import com.rana.portfolio.backend.service.JwtService;

@org.springframework.web.bind.annotation.RestController
@org.springframework.web.bind.annotation.RequestMapping("/auth")
@lombok.RequiredArgsConstructor
class AuthController {
    private final org.springframework.security.authentication.AuthenticationManager authManager;
    private final JwtService jwt;
    private final UserRepo users;

    @org.springframework.web.bind.annotation.PostMapping("/login")
    public java.util.Map<String,String> login(@org.springframework.web.bind.annotation.RequestBody java.util.Map<String,String> body) {
        var email = body.get("email");
        var pw = body.get("password");
        authManager.authenticate(new org.springframework.security.authentication.UsernamePasswordAuthenticationToken(email, pw));
        var u = users.findByEmail(email).orElseThrow();
        var principal = org.springframework.security.core.userdetails.User
                .withUsername(u.getEmail()).password(u.getPasswordHash())
                .authorities(u.getRoles().toArray(String[]::new)).build();
        return java.util.Map.of("token", jwt.generate(principal));
    }
}
