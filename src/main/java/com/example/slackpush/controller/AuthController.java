package com.example.slackpush.controller;

import com.example.slackpush.dto.ApiResponseDto;
import com.example.slackpush.dto.AuthResponseDto;
import com.example.slackpush.dto.LoginRequestDto;
import com.example.slackpush.enums.Role;
import com.example.slackpush.model.User;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth")
public class AuthController {
    private final PasswordEncoder passwordEncoder;



    @PostMapping("/api/auth/register")
    public ResponseEntity<ApiResponseDto<String>> register(@Valid @RequestBody  LoginRequestDto request){
        User user= User.builder()
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(Role.USER)
                .build();
        return ResponseEntity.status(HttpStatus.CREATED).body(new ApiResponseDto<>("User registered",""));




    }
    @PostMapping()

}
