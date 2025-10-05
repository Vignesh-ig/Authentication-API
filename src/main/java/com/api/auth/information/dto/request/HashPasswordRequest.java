package com.api.auth.information.dto.request;

import com.api.auth.utils.RegexPatter;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

@Schema(description = "Request to hash a password")
public record HashPasswordRequest(
        @Schema(
                description = "Plain password to be hashed",
                example = "StrongPass@123",
                required = true
        )
        @Pattern(
                regexp = RegexPatter.PASSWORD,
                message = "Password must be at least 8 characters long, include at least one special character and one number"
        )
        @NotBlank(message = "Password must not be empty")
        String password
) {
}
