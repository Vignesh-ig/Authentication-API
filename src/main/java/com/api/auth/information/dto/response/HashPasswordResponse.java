package com.api.auth.information.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Response containing hashed password")
public record HashPasswordResponse(
        @Schema(
                description = "BCrypt hashed password",
                example = "$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy"
        )
        String hashedPassword
) {
}
