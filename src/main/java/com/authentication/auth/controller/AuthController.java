package com.authentication.auth.controller;

import com.authentication.auth.dto.LoginRequest;
import com.authentication.auth.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        var authResult = authService.loginUser(request);

        Map<String, String> tokens = new HashMap<>();
        tokens.put("idToken", authResult.idToken());
        tokens.put("accessToken", authResult.accessToken());
        tokens.put("refreshToken", authResult.refreshToken());

        return ResponseEntity.ok(tokens);
    }
}


