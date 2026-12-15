package com.careerassistant.backend.service;

import com.careerassistant.backend.dto.dtoRequest.RegisterRequest;
import com.careerassistant.backend.dto.dtoResponse.UserResponse;

public interface UserService {

    UserResponse registerUser(RegisterRequest request);
}
