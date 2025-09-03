package com.rana.portfolio.backend;

import com.rana.portfolio.backend.service.MongoUserDetailsService;

@org.springframework.context.annotation.Configuration
@lombok.RequiredArgsConstructor
class SecurityConfig {
    private final JwtAuthFilter jwt;
    private final MongoUserDetailsService uds;
    private final org.springframework.security.crypto.password.PasswordEncoder enc;

    @org.springframework.context.annotation.Bean
    org.springframework.security.authentication.AuthenticationManager authManager(org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration cfg) throws Exception {
        return cfg.getAuthenticationManager();
    }

    @org.springframework.context.annotation.Bean
    org.springframework.security.authentication.dao.DaoAuthenticationProvider daoProvider() {
        var p = new org.springframework.security.authentication.dao.DaoAuthenticationProvider();
        p.setUserDetailsService(uds);
        p.setPasswordEncoder(enc);
        return p;
    }

    @org.springframework.context.annotation.Bean
    org.springframework.security.web.SecurityFilterChain filter(org.springframework.security.config.annotation.web.builders.HttpSecurity http) throws Exception {
        return http
                .csrf(csrf -> csrf.disable())
                .cors(c -> c.configurationSource(corsSource()))
                .sessionManagement(sm -> sm.sessionCreationPolicy(org.springframework.security.config.http.SessionCreationPolicy.STATELESS))
                .authenticationProvider(daoProvider())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(org.springframework.http.HttpMethod.POST, "/auth/login").permitAll()
                        .requestMatchers(org.springframework.http.HttpMethod.GET, "/api/projects/**").permitAll()
                        .requestMatchers("/api/**").hasRole("ADMIN")
                        .anyRequest().permitAll()
                )
                .addFilterBefore(jwt, org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter.class)
                .build();
    }

    private org.springframework.web.cors.CorsConfigurationSource corsSource() {
        var c = new org.springframework.web.cors.CorsConfiguration();
        c.setAllowedOrigins(java.util.List.of("https://rana-saurabh.github.io"));
        c.setAllowedMethods(java.util.List.of("GET","POST","PUT","DELETE","PATCH"));
        c.setAllowedHeaders(java.util.List.of("Authorization","Content-Type"));
        c.setAllowCredentials(false);
        var src = new org.springframework.web.cors.UrlBasedCorsConfigurationSource();
        src.registerCorsConfiguration("/**", c);
        return src;
    }
}
