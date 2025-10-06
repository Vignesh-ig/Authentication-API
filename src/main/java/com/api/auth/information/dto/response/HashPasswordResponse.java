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
@Schema(description = "Response containing hashed password")
public class HashPasswordResponse {
    @Schema(description = "BCrypt hashed password", example = "$2a$10$...")
    private String hashedPassword;
}