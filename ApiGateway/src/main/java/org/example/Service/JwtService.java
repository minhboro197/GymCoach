package org.example.Service;


import org.example.Utils.KeyUtils;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;

import java.security.PrivateKey;
import java.security.PublicKey;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

@Component
public class JwtService {

    private final PrivateKey privateKey;
    private final PublicKey publicKey;

    public JwtService() {
        try {
            this.privateKey = KeyUtils.loadPrivateKey();
            this.publicKey = KeyUtils.loadPublicKey();
        } catch (Exception e) {
            throw new RuntimeException("Could not load keys", e);
        }
    }

    public String generateToken(String email,String role) {
        Map<String, Object> claims = new HashMap<>();
        return createToken(claims, email,role);
    }

    private String createToken(Map<String, Object> claims, String email, String role) {
        return Jwts.builder()
                .setClaims(claims)
                .setSubject(email)
                .claim("role",role)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 300))
                .signWith(privateKey, SignatureAlgorithm.RS256) // 🔑 sign with private key
                .compact();
    }

    public String extractUsername(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    public Date extractExpiration(String token) {
        return extractClaim(token, Claims::getExpiration);
    }

    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    private Claims extractAllClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(publicKey) // 🔑 verify with public key
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    private Boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }

    public Boolean validateToken(String token) {
        try {
            String username = extractUsername(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}

