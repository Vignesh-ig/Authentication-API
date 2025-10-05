package com.api.auth.information.controller;

import com.api.auth.information.dto.request.HashPasswordRequest;
import com.api.auth.information.dto.request.VerifyPasswordRequest;
import com.api.auth.information.dto.response.HashPasswordResponse;
import com.api.auth.information.dto.response.VerifyPasswordResponse;
import com.api.auth.information.service.PasswordService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/docs")
@Tag(name = "rapid", description = "Hash Password")
public class PasswordController {

    private final PasswordService passwordService;

    @PostMapping("/hash-password")
    @Operation(
            summary = "Hash Password",
            description = "Hash a plain text password using BCrypt",
            operationId = "1-hashPassword"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Successful Response",
                    content = @Content(schema = @Schema(implementation = HashPasswordResponse.class))
            )
    })
    public ResponseEntity<HashPasswordResponse> hashPassword(
            @Valid @RequestBody HashPasswordRequest request
    ){
        log.info("Enter hashPassword method");
        String hashedPassword = passwordService.hashPassword(request);
        return ResponseEntity.ok(new HashPasswordResponse(hashedPassword));
    }

    @PostMapping("/verify-password")
    @Operation(
            summary = "Verify Password",
            description = "Verify if a plain password matches a hashed password",
            operationId = "2-verifyPassword"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "OK",
                    content = @Content(schema = @Schema(implementation = VerifyPasswordResponse.class))
            )
    })
    public ResponseEntity<VerifyPasswordResponse> verifyPassword(
            @Valid @RequestBody VerifyPasswordRequest request
    ){
        log.info("Enter verifyPassword method");
        boolean isValid = passwordService.verifyPassword(request);
        String message = isValid ? "Password is valid" : "Password is invalid";
        return ResponseEntity.ok(new VerifyPasswordResponse(isValid, message));
    }

}
