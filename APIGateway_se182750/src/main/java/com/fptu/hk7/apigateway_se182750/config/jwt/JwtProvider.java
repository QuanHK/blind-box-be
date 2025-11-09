package com.fptu.hk7.apigateway_se182750.config.jwt;

import io.jsonwebtoken.Claims;

public interface JwtProvider {
    boolean isExpired(String token);
    Claims parseToken(String token);
}
