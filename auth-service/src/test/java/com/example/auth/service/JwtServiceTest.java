package com.example.auth.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import javax.crypto.SecretKey;

import org.junit.jupiter.api.Test;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

class JwtServiceTest {

    private final JwtService jwtService = new JwtService();
    private final SecretKey key = Keys.hmacShaKeyFor(
            "esta_es_mi_compleja_clave_secreta".getBytes()
    );

    @Test
    void tokenIncluyeCorreoYRol() {
        String token = jwtService.generateToken("admin@corpaliv.cl", "ADMIN");

        Claims claims = Jwts.parser()
                .verifyWith(key)
                .build()
                .parseSignedClaims(token)
                .getPayload();

        assertEquals("admin@corpaliv.cl", claims.getSubject());
        assertEquals("ADMIN", claims.get("role", String.class));
        assertEquals("admin@corpaliv.cl", jwtService.getEmailFromToken(token));
    }

    @Test
    void tokenSinRolUsaUserPorDefecto() {
        String token = jwtService.generateToken("usuario@corpaliv.cl");

        Claims claims = Jwts.parser()
                .verifyWith(key)
                .build()
                .parseSignedClaims(token)
                .getPayload();

        assertEquals("USER", claims.get("role", String.class));
    }

    @Test
    void tokenInvalidoDevuelveNull() {
        assertNull(jwtService.getEmailFromToken("token.no.valido"));
    }
}
