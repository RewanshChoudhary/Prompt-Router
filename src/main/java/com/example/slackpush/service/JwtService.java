package com.example.slackpush.service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor

public class JwtService {
    @Value("jwt.signing.secretkey")
    private String secretKey;
    @Value("jwt.access-expiration-ms")
    private String accessExpirationMs;

    @Value("jwt.refresh-expiration-ms")
    private String refreshExpirationMs;


    public String generateToken(UserDetails user){
        return buildToken(user);

    }

    public String buildToken(UserDetails user){
        String roles=user.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .collect(Collectors.joining(","));
        return Jwts.builder()
                .claim("roles",roles)
                .signWith(getSigningKey(),Jwts.SIG.HS256);

    }
    public SecretKey getSigningKey(){
        return Keys.hmacShaKeyFor(Decoders.BASE64.decode(secretKey));

    }
    public boolean isExpired(String token){
        return parseClaims(token)
    }
    public Claims parseClaims(String token){
        return Jwts.parser().verifyWith(getSigningKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();

    }
    public String verifyToken(String token){

    }
}
