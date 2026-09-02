package com.example.slackpush.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.slackpush.dto.ApiResponseDto;
import com.example.slackpush.dto.AuthResponseDto;
import com.example.slackpush.dto.LoginRequestDto;
import com.example.slackpush.enums.Role;
import com.example.slackpush.model.User;
import com.example.slackpush.repository.UserRepository;
import com.example.slackpush.service.JwtService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth")
public class AuthController {
    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;
    private final JwtService jwtService;





    @PostMapping("/register")
    public ResponseEntity<ApiResponseDto<String>> register(@Valid @RequestBody  LoginRequestDto request){
        User user= User.builder()
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(Role.USER)
                .build();
        userRepository.save(user);

        return ResponseEntity.status(HttpStatus.CREATED).body(new ApiResponseDto<>("User registered",""));




    }
    @PostMapping("/login")
    public ResponseEntity<AuthResponseDto> login(@Valid @RequestBody LoginRequestDto request){
        User user=User.builder()
                .email(request.getEmail())
                .password(request.getPassword())
                .role(Role.USER)
                .build();




    String accessToken=jwtService.generateAccessToken(user);
    String refreshToken=jwtService.generateRefreshToken(user);

    AuthResponseDto resp=AuthResponseDto.builder().accessToken(accessToken)
    .refreshToken(refreshToken).build();

    return ResponseEntity.status(HttpStatus.CREATED).body(resp);





    }

}
