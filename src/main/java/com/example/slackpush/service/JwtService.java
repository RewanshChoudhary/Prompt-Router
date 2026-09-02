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
import java.util.Date;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor

public class JwtService {
    @Value("jwt.signing.secretkey")
    private String secretKey;
    @Value("jwt.access-expiration-ms")
    private long accessExpirationMs;

    @Value("jwt.refresh-expiration-ms")
    private long refreshExpirationMs;


    public String generateAccessToken(UserDetails user){
        return buildToken(user,accessExpirationMs);

    }
    public String generateRefreshToken(UserDetails user){
        return buildToken(user,refreshExpirationMs);

    }

    public String buildToken(UserDetails user,long expirationTimeMs){
        String roles=user.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .collect(Collectors.joining(","));
        return Jwts.builder()
                .claim("roles",roles)
                .expiration(new Date(System.currentTimeMillis()+expirationTimeMs))
                .signWith(getSigningKey(),Jwts.SIG.HS256).compact();


    }
    public SecretKey getSigningKey(){
        return Keys.hmacShaKeyFor(Decoders.BASE64.decode(secretKey));

    }
    public boolean isExpired(String token){
        return parseClaims(token).getExpiration().before(new Date());


    }
    public Claims parseClaims(String token){
        return Jwts.parser().verifyWith(getSigningKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();

    }
    public String extractUsername(String token){
        return parseClaims(token).getSubject();

    }
    public boolean isTokenValid(String token,UserDetails user){
        String username=extractUsername(token);

        return username.equals(user.getUsername()) && !isExpired(token);

    }
}
