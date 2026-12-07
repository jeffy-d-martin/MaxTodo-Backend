package com.jeffy.MaxTodo.controller;

import com.jeffy.MaxTodo.dto.request.LoginRequest;
import com.jeffy.MaxTodo.dto.request.RegisterRequest;
import com.jeffy.MaxTodo.dto.response.AuthResponse;
import com.jeffy.MaxTodo.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/signup")
    public ResponseEntity<AuthResponse> signup(@RequestBody RegisterRequest request) {
        AuthResponse response = authService.signup(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/signin")
    public ResponseEntity<AuthResponse> signin(@RequestBody LoginRequest request) {
        AuthResponse response = authService.signin(request);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}