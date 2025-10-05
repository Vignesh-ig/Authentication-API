package com.api.auth.information.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Response containing password verification result")
public record VerifyPasswordResponse(
        @Schema(
                description = "Whether the password is valid",
                example = "true"
        )
        boolean valid,

        @Schema(
                description = "Verification message",
                example = "Password is valid"
        )
        String message
) {}