package com.api.auth.information.service.impl;

import com.api.auth.information.dto.request.HashPasswordRequest;
import com.api.auth.information.dto.request.VerifyPasswordRequest;
import com.api.auth.information.service.PasswordService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

@Service
@Slf4j
@Validated
public class PasswordServiceImpl implements PasswordService {

    private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @Override
    public String hashPassword(@Valid @NotNull HashPasswordRequest request) {
        log.info("Hashing password request...");
        log.debug("Request validation passed for password hashing");

        String hashedPassword = passwordEncoder.encode(request.password());
        log.debug("Password hashed successfully. Hash length: {}", hashedPassword.length());

        return hashedPassword;
    }

    @Override
    public boolean verifyPassword(@Valid @NotNull VerifyPasswordRequest request) {
        log.info("Verifying password...");
        log.debug("Request validation passed for password verification");

        try {
            boolean isValid = passwordEncoder.matches(
                    request.password(),
                    request.hashedPassword()
            );

            if (isValid) {
                log.info("Password verification successful");
            } else {
                log.warn("Password verification failed - passwords do not match");
            }

            return isValid;
        } catch (IllegalArgumentException e) {
            log.error("Invalid hash format: {}", e.getMessage());
            return false;
        } catch (Exception e) {
            log.error("Error during password verification: {}", e.getMessage());
            return false;
        }
    }
}