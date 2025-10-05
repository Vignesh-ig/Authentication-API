package com.api.auth.information.service;

import com.api.auth.information.dto.request.HashPasswordRequest;
import com.api.auth.information.dto.request.VerifyPasswordRequest;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.springframework.validation.annotation.Validated;

@Validated
public interface PasswordService {

    String hashPassword(@Valid @NotNull HashPasswordRequest request);

    boolean verifyPassword(@Valid @NotNull VerifyPasswordRequest request);
}