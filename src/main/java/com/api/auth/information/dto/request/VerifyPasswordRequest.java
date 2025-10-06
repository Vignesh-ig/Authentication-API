package com.api.auth.information.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

@Schema(description = "Request to verify a password against a hash")
public record VerifyPasswordRequest(
        @Schema(description = "Plain password to verify", example = "StrongPass123!", required = true)
        @NotBlank(message = "Plain password must not be empty")
        String plainPassword,

        @Schema(description = "Hashed password to verify against", example = "$2a$10$...", required = true)
        @NotBlank(message = "Hashed password must not be empty")
        String hashedPassword
) {}