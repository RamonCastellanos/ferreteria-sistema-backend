package com.ferreteria.service;

import com.ferreteria.dto.request.LoginRequest;
import com.ferreteria.dto.request.RefreshTokenRequest;
import com.ferreteria.dto.response.AuthResponse;

public interface IAuthService {
    AuthResponse login(LoginRequest request);
    AuthResponse refreshToken(RefreshTokenRequest request);
}
