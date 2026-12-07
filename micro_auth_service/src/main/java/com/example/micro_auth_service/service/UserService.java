package com.example.micro_auth_service.service;

import com.example.micro_auth_service.dto.request.UserRegistrationDto;

public interface UserService {

    void createUser(UserRegistrationDto dto);
}