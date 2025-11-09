package com.fptu.hk7.msaccount_se182750.config.jwt;

import com.fptu.hk7.msaccount_se182750.entity.SystemAccounts;
import io.jsonwebtoken.Claims;

public interface JwtProvider {
    String issueAccessToken(SystemAccounts acc);
    Claims parse(String token);
}
