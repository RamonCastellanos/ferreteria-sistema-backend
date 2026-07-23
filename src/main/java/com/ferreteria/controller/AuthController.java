package com.ferreteria.controller;

import com.ferreteria.dto.request.LoginRequest;
import com.ferreteria.dto.request.RefreshTokenRequest;
import com.ferreteria.dto.response.ApiResponse;
import com.ferreteria.dto.response.AuthResponse;
import com.ferreteria.service.IAuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final IAuthService authService;

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<AuthResponse>> login(@Valid @RequestBody LoginRequest request) {
        return ResponseEntity.ok(ApiResponse.ok("Login exitoso", authService.login(request)));
    }

    @PostMapping("/refresh")
    public ResponseEntity<ApiResponse<AuthResponse>> refresh(@Valid @RequestBody RefreshTokenRequest request) {
        return ResponseEntity.ok(ApiResponse.ok("Token renovado", authService.refreshToken(request)));
    }

    @GetMapping("/hash")
    public String hash(@RequestParam String password) {
        return new BCryptPasswordEncoder().encode(password);
    }
}
