package com.example.demo.controllers;

import com.example.demo.dtos.LoginRequest;
import com.example.demo.dtos.SignUpRequest;
import com.example.demo.services.AuthService;
import com.example.demo.shared.GlobalResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthControllers {
    @Autowired
    private AuthService authService;

    @PostMapping("/signup")
    public ResponseEntity<GlobalResponse<String>> signUp(
            @RequestBody @Valid SignUpRequest signUpRequest
    ) {
        authService.signup(signUpRequest);
        return new ResponseEntity<>(
                new GlobalResponse<>("Signed Up"),
                HttpStatus.CREATED
        );
    }

    @PostMapping("/login")
    public ResponseEntity<GlobalResponse<String>> login(
            @RequestBody @Valid LoginRequest loginRequest
    ) {
        String token = authService.login(loginRequest);
        return new ResponseEntity<>(
                new GlobalResponse<>(token),
                HttpStatus.OK
        );
    }

}
