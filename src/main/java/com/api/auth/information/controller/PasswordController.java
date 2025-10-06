package com.api.auth.information.controller;

import com.api.auth.information.dto.request.HashPasswordRequest;
import com.api.auth.information.dto.request.VerifyPasswordRequest;
import com.api.auth.information.dto.response.HashPasswordResponse;
import com.api.auth.information.dto.response.VerifyPasswordResponse;
import com.api.auth.information.service.PasswordService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/passwords")
@Tag(name = "Password", description = "Password hashing and verification APIs")
public class PasswordController {

    private final PasswordService passwordService;

    @PostMapping("/hash")
    @Operation(summary = "Hash password", description = "Hash a plain text password using BCrypt")
    public ResponseEntity<HashPasswordResponse> hashPassword(
            @RequestBody @Valid HashPasswordRequest request
    ) {
        log.info("Received hash password request");
        log.info("Received hash password request for password: {}", request.password());
        String hashedPassword = passwordService.hashPassword(request);
        return ResponseEntity.ok(new HashPasswordResponse(hashedPassword));
    }

    @PostMapping("/verify")
    @Operation(summary = "Verify password", description = "Verify if a plain password matches a hashed password")
    public ResponseEntity<VerifyPasswordResponse> verifyPassword(
            @RequestBody @Valid VerifyPasswordRequest request
    ) {
        log.info("Received verify password request");
        boolean isValid = passwordService.verifyPassword(request);
        String message = isValid ? "Password is valid" : "Password is invalid";
        return ResponseEntity.ok(new VerifyPasswordResponse(isValid, message));
    }
}