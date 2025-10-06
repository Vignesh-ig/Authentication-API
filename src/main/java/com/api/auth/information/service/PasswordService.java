package com.api.auth.information.service;

import com.api.auth.information.dto.request.HashPasswordRequest;
import com.api.auth.information.dto.request.VerifyPasswordRequest;

public interface PasswordService {
    String hashPassword(HashPasswordRequest request);

    boolean verifyPassword(VerifyPasswordRequest request);
}