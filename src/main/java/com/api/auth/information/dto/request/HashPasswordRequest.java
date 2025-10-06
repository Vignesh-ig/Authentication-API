package com.api.auth.information.dto.request;

import com.api.auth.utils.RegexPattern;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

@Schema(description = "Request to hash a password")
public record HashPasswordRequest(
        @Schema(description = "Plain password to be hashed", example = "StrongPass123!", required = true)
        @NotBlank(message = "Password must not be empty")
        @Pattern(regexp = RegexPattern.PASSWORD,
                message = "Password must be at least 8 characters long, contain at least one uppercase letter, one lowercase letter, one number and one special character")
        String password
) {}
