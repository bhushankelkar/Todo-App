package com.todoapp.todo.utility;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.util.Date;

@Component
public class JwtUtil {

    // keep it long & random in real apps, ideally inject via @Value("${jwt.secret}")
    private static final String SECRET_KEY = "mysupersecretkeywhichshouldbelongenoughwithoutanyspecialcharacters";

    private byte[] key() {
        return SECRET_KEY.getBytes(StandardCharsets.UTF_8);
    }

    /** Generate a 1‑hour token */
    public String generateToken(String username) {
        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 1000L * 60 * 60)) // 1 h
                .signWith(SignatureAlgorithm.HS256, key())
                .compact();
    }

    /** Extract username (= subject) from token */
    public String extractUsername(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(key())
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }

    /** True if token is valid and matches the user */
    public boolean validateToken(String token, String username) {
        return username.equals(extractUsername(token)) && !isExpired(token);
    }

    /** Check expiry */
    private boolean isExpired(String token) {
        Date expiry = Jwts.parserBuilder()
                .setSigningKey(key())
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getExpiration();
        return expiry.before(new Date());
    }
}
