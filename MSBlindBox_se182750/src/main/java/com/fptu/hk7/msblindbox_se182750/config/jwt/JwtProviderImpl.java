package com.fptu.hk7.msblindbox_se182750.config.jwt;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;

@Service
@RequiredArgsConstructor
public class JwtProviderImpl implements JwtProvider {

    @Value("${app.jwt.secret}")
    private String secretBase64;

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
    public Claims parse(String token) {
        return Jwts.parser().verifyWith(key).build()
                .parseSignedClaims(token).getPayload();

    }
}
