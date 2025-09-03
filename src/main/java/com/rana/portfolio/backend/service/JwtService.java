package com.rana.portfolio.backend.service;
@org.springframework.stereotype.Service
public class JwtService {
    @org.springframework.beans.factory.annotation.Value("${jwt.secret}") String secret;
    @org.springframework.beans.factory.annotation.Value("${jwt.expiryMinutes:60}") long expiryMinutes;

    private javax.crypto.SecretKey key() {
        return io.jsonwebtoken.security.Keys.hmacShaKeyFor(secret.getBytes(java.nio.charset.StandardCharsets.UTF_8));
    }

    public String generate(org.springframework.security.core.userdetails.UserDetails user) {
        var now = java.time.Instant.now();
        return io.jsonwebtoken.Jwts.builder()
                .subject(user.getUsername())
                .claim("roles", user.getAuthorities().stream().map(org.springframework.security.core.GrantedAuthority::getAuthority).toList())
                .issuedAt(java.util.Date.from(now))
                .expiration(java.util.Date.from(now.plus(java.time.Duration.ofMinutes(expiryMinutes))))
                .signWith(key())
                .compact();
    }

    public String username(String token) {
        return io.jsonwebtoken.Jwts.parser().verifyWith(key()).build()
                .parseSignedClaims(token).getPayload().getSubject();
    }

    public boolean valid(String token, org.springframework.security.core.userdetails.UserDetails user) {
        var parsed = io.jsonwebtoken.Jwts.parser().verifyWith(key()).build().parseSignedClaims(token).getPayload();
        return user.getUsername().equals(parsed.getSubject()) &&
                java.time.Instant.now().isBefore(parsed.getExpiration().toInstant());
    }
}
