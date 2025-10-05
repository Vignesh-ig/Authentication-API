package com.api.auth.information.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

@Schema(description = "Request to verify a password against a hash")
public record VerifyPasswordRequest(
        @Schema(
                description = "Plain password to verify",
                example = "StrongPass@123",
                required = true
        )
        @NotBlank(message = "Password must not be empty")
        String password,

        @Schema(
                description = "Hashed password to verify against",
                example = "$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy",
                required = true
        )
        @NotBlank(message = "Hashed password must not be empty")
        String hashedPassword
) {}