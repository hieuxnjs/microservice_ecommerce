
package com.example.micro_auth_service.controller;

import com.example.micro_auth_service.dto.request.UserRegistrationDto;
import com.example.micro_auth_service.service.UserService;

import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody @Valid UserRegistrationDto dto) {
        userService.createUser(dto);
        return ResponseEntity.ok("Nguoi dung da duoc dang ky thanh cong");
    }
}
