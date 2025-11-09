package com.fptu.hk7.msaccount_se182750.service;

import com.fptu.hk7.msaccount_se182750.config.jwt.JwtProvider;
import com.fptu.hk7.msaccount_se182750.dto.request.LoginRequest;
import com.fptu.hk7.msaccount_se182750.dto.response.LoginResponse;
import com.fptu.hk7.msaccount_se182750.entity.SystemAccounts;
import com.fptu.hk7.msaccount_se182750.repository.SystemAccountRepository;
import com.fptu.hk7.msaccount_se182750.shared.exception.ConflictException;
import jakarta.security.auth.message.AuthException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SystemAccountServiceImpl implements SystemAccountService{
    private final SystemAccountRepository systemAccountRepository;
    private final JwtProvider jwtProvider;

    @Override
    public LoginResponse login(LoginRequest loginRequest) throws AuthException {
        SystemAccounts acc = systemAccountRepository.findSystemAccountsByUsername(loginRequest.getUsername())
                .orElseThrow(() -> new UsernameNotFoundException("Username not found"));

        if(!acc.getIsActive()) throw new AuthException("Account is not active");

        if(acc.getPassword().equals(loginRequest.getPassword())) {
            return LoginResponse.builder()
                    .token(jwtProvider.issueAccessToken(acc))
                    .build();
        }
        throw new AuthException("Username or password is incorrect");
    }
}
