package com.api.auth.information.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Response containing password verification result")
public class VerifyPasswordResponse {
    @Schema(description = "Whether the password is valid", example = "true")
    private boolean valid;

    @Schema(description = "Verification message", example = "Password is valid")
    private String message;
}