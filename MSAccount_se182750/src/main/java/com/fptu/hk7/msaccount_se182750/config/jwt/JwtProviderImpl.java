package com.fptu.hk7.msaccount_se182750.config.jwt;

import com.fptu.hk7.msaccount_se182750.entity.SystemAccounts;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.time.Instant;
import java.util.Date;

@Service
@RequiredArgsConstructor
public class JwtProviderImpl implements JwtProvider {

    @Value("${app.jwt.secret}")
    private String secretBase64;
    @Value("${app.jwt.access-ttl-seconds}")
    private long ttlSeconds;

    private SecretKey key;

    @PostConstruct
    void init() {
        key = Keys.hmacShaKeyFor(Decoders.BASE64.decode(secretBase64));
    }

    private String mapToRoleName(int roleId){
        return switch (roleId) {
            case 1 -> "Administrator".toUpperCase();
            case 2 -> "Moderator".toUpperCase();
            case 3 -> "Developer".toUpperCase();
            case 4 -> "Member".toUpperCase();
            default -> "UNKNOWN";
        };
    }

    @Override
    public String issueAccessToken(SystemAccounts acc) {
        var now = Instant.now();

        return Jwts.builder()
                .setSubject(String.valueOf(acc.getAccountId()))
                .setIssuedAt(Date.from(now))
                .setExpiration(Date.from(now.plusSeconds(ttlSeconds)))
                .claim("email", acc.getEmail())
                .claim("username", acc.getUsername())
                .claim("role", mapToRoleName(acc.getRole()))
                .claim("accountId", acc.getAccountId())
                .signWith(key)
                .compact();
    }

    @Override
    public Claims parse(String token) {
        return Jwts.parser().verifyWith(key).build()
                .parseSignedClaims(token).getPayload();

    }
}
