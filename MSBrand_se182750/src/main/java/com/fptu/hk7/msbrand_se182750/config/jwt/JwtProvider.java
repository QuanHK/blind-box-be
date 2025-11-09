package com.fptu.hk7.msbrand_se182750.config.jwt;

import io.jsonwebtoken.Claims;

public interface JwtProvider {
    Claims parse(String token);
}
