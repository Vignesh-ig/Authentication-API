package com.api.auth.information.service.impl;

import com.api.auth.information.dto.request.HashPasswordRequest;
import com.api.auth.information.dto.request.VerifyPasswordRequest;
import com.api.auth.information.service.PasswordService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class PasswordServiceImpl implements PasswordService {

    private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @Override
    public String hashPassword(HashPasswordRequest request) {
        log.info("Hashing password");
        return passwordEncoder.encode(request.password());
    }

    @Override
    public boolean verifyPassword(VerifyPasswordRequest request) {
        log.info("Verifying password");
        return passwordEncoder.matches(request.plainPassword(), request.hashedPassword());
    }
}