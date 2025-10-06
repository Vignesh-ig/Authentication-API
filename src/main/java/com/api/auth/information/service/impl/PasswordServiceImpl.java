package com.api.auth.information.service.impl;

import com.api.auth.information.dto.request.HashPasswordRequest;
import com.api.auth.information.dto.request.VerifyPasswordRequest;
import com.api.auth.information.dto.response.HashPasswordResponse;
import com.api.auth.information.dto.response.VerifyPasswordResponse;
import com.api.auth.information.service.PasswordService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class PasswordServiceImpl implements PasswordService {

    private final PasswordEncoder passwordEncoder;

    @Override
    public HashPasswordResponse hashPassword(HashPasswordRequest request) {
        log.info("Hashing password");
        String hashedPassword = passwordEncoder.encode(request.password());
        return HashPasswordResponse.builder()
                .hashedPassword(hashedPassword)
                .build();

    }

    @Override
    public VerifyPasswordResponse verifyPassword(VerifyPasswordRequest request) {
        log.info("Verifying password");
        boolean isValid = passwordEncoder.matches(request.plainPassword(), request.hashedPassword());
        String message = isValid ? "Password is valid" : "Password is invalid";
        return VerifyPasswordResponse.builder()
                .valid(isValid)
                .message(message)
                .build();
    }
}