package com.example.userregistration.component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;


@Component
public class JwtUtil {
    @Value("${app.jwt.secret}")        // keep this at least 32 chars for HS256
    private String secret;

    @Value("${app.jwt.expiry-ms:3600000}")
    private long expiryMs;

    private Key key() {
        // If you store a plain string secret, ensure it's >= 32 chars
        return Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
        // If you store BASE64 secret instead, use:
        // return Keys.hmacShaKeyFor(io.jsonwebtoken.io.Decoders.BASE64.decode(secret));
    }

    // Generate token
    public String generateToken(String subject) {
        Date now = new Date();
        Date exp = new Date(now.getTime() + expiryMs);
        return Jwts.builder()
                .setSubject(subject)
                .setIssuedAt(now)
                .setExpiration(exp)
                .signWith(key(), SignatureAlgorithm.HS256)
                .compact();
    }
    // Extract subject
    public String extractSubject(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(key())
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }


}
