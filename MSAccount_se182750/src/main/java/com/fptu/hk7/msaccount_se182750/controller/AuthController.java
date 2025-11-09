package com.fptu.hk7.msaccount_se182750.controller;

import com.fptu.hk7.msaccount_se182750.dto.request.LoginRequest;
import com.fptu.hk7.msaccount_se182750.dto.response.LoginResponse;
import com.fptu.hk7.msaccount_se182750.service.SystemAccountService;
import com.fptu.hk7.msaccount_se182750.shared.dto.ApiResponse;
import jakarta.security.auth.message.AuthException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final SystemAccountService systemAccountService;

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<LoginResponse>> login(@RequestBody LoginRequest loginRequest) throws AuthException {
        return ResponseEntity.ok(
                ApiResponse.<LoginResponse>builder()
                        .data(systemAccountService.login(loginRequest))
                        .build()
        );
    }

}
