package com.fptu.hk7.msaccount_se182750.service;

import com.fptu.hk7.msaccount_se182750.dto.request.LoginRequest;
import com.fptu.hk7.msaccount_se182750.dto.response.LoginResponse;
import jakarta.security.auth.message.AuthException;

public interface SystemAccountService {
    LoginResponse login(LoginRequest loginRequest) throws AuthException;
}
