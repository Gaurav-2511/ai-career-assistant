package com.careerassistant.backend.controller;

import com.careerassistant.backend.dto.dtoRequest.LoginRequest;
import com.careerassistant.backend.dto.dtoRequest.RegisterRequest;
import com.careerassistant.backend.dto.dtoRequest.UpdateProfileRequest;
import com.careerassistant.backend.dto.dtoResponse.ApiResponse;
import com.careerassistant.backend.dto.dtoResponse.LoginResponse;
import com.careerassistant.backend.dto.dtoResponse.UserResponse;
import com.careerassistant.backend.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<UserResponse>> registerUser(
            @Valid @RequestBody RegisterRequest request) {

        UserResponse userResponse = userService.registerUser(request);

        ApiResponse<UserResponse> response = new ApiResponse<>(
                true,
                "User registered successfully!",
                userResponse
        );

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }


    @PostMapping("/login")
    public ResponseEntity<ApiResponse<LoginResponse>> loginUser(
            @Valid @RequestBody LoginRequest request) {

        LoginResponse loginResponse = userService.loginUser(request);

        ApiResponse<LoginResponse> response = new ApiResponse<>(
                true,
                "User logged in successfully!",
                loginResponse
        );

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/me")
    public ResponseEntity<ApiResponse<UserResponse>> getCurrentUser(
            Authentication authentication) {

        String email = authentication.getName();

        UserResponse userResponse = userService.getUserByEmail(email);

        ApiResponse<UserResponse> response = new ApiResponse<>(
                true,
                "Current user fetched successfully!",
                userResponse
        );

        return ResponseEntity.ok(response);
    }

    @PutMapping("/profile")
    public ResponseEntity<ApiResponse<LoginResponse>> updateProfile(
            @Valid @RequestBody UpdateProfileRequest request,
            Authentication authentication) {

        String email = authentication.getName();

        LoginResponse updatedUser = userService.updateProfile(email, request);

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Profile updated successfully.", updatedUser)
        );
    }

}
