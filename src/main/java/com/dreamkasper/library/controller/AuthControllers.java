package com.dreamkasper.library.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dreamkasper.library.dto.http.user.UserLoginRequestDto;
import com.dreamkasper.library.dto.http.user.UserLoginResponseDto;
import com.dreamkasper.library.dto.http.user.UserRegisterRequestDto;
import com.dreamkasper.library.dto.http.user.UserRegisterResponseDto;
import com.dreamkasper.library.entity.user.User;
import com.dreamkasper.library.service.user.UserService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthControllers {

    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<UserRegisterResponseDto> register(@Valid @RequestBody UserRegisterRequestDto userDto) {
        User user = userService.createUser(userDto);
        return ResponseEntity.ok(new UserRegisterResponseDto("User registered successfully", user));
    }

    @PostMapping("/login")
    public ResponseEntity<UserLoginResponseDto> login(@Valid @RequestBody UserLoginRequestDto loginDto) {
        User user = userService.login(loginDto);
        String token = userService.generateToken(user);
        return ResponseEntity.ok(new UserLoginResponseDto("Login successful", token, user));
    }
}
