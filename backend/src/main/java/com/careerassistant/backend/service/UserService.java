package com.careerassistant.backend.service;

import com.careerassistant.backend.dto.dtoRequest.LoginRequest;
import com.careerassistant.backend.dto.dtoRequest.RegisterRequest;
import com.careerassistant.backend.dto.dtoRequest.UpdateProfileRequest;
import com.careerassistant.backend.dto.dtoResponse.LoginResponse;
import com.careerassistant.backend.dto.dtoResponse.UserResponse;

public interface UserService {

    UserResponse registerUser(RegisterRequest request);

    LoginResponse loginUser(LoginRequest request);

    UserResponse getUserByEmail(String email);

    LoginResponse updateProfile(String currentEmail, UpdateProfileRequest request);
}
