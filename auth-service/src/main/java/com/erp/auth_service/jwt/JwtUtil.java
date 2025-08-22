package com.erp.auth_service.jwt;

import com.erp.auth_service.model.Role;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;

import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.*;
import java.util.stream.Collectors;

@Component
public class JwtUtil {

    private final String SECRET = "my-very-secure-erp-secret-key-for-jwt-signing";
    private Key key = Keys.hmacShaKeyFor(SECRET.getBytes(StandardCharsets.UTF_8));
    private long expiration = 1000 * 60 * 60;

    public String generateToken(String username , Set<Role> roles){
        Map<String , Object> claim = new HashMap<>();
        claim.put("roles" , roles.stream().map(Enum :: name).collect(Collectors.toList()));

        return Jwts.builder()
                .setSubject(username)
                .setClaims(claim)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + expiration))
                .signWith(key)
                .compact();
    }

    public boolean validateToken(String token){
        try{
            Jwts.parserBuilder()
                    .setSigningKey(key)
                    .build()
                    .parseClaimsJws(token);
            return true;
        }
        catch (JwtException e){
            return false;
        }
    }

    public  String extractUsernames(String token){
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }

    public  List<String> extractRoles(String token){
        Claims claims = Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();
        return  claims.get("roles" , List.class);
    }
}
