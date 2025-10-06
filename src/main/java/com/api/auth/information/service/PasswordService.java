package com.api.auth.information.service;

import com.api.auth.information.dto.request.HashPasswordRequest;
import com.api.auth.information.dto.request.VerifyPasswordRequest;
import com.api.auth.information.dto.response.HashPasswordResponse;
import com.api.auth.information.dto.response.VerifyPasswordResponse;

public interface PasswordService {
    HashPasswordResponse hashPassword(HashPasswordRequest request);

    VerifyPasswordResponse verifyPassword(VerifyPasswordRequest request);
}