package com.posthub.iamservice.service;

import com.posthub.iamservice.model.request.user.LoginRequest;
import com.posthub.iamservice.model.dto.user.UserProfileDTO;
import com.posthub.iamservice.model.request.user.RegistrationUserRequest;

public interface AuthService {

    UserProfileDTO login(LoginRequest request);

    UserProfileDTO refreshAccessToken(String refreshToken);

    UserProfileDTO registerUser(RegistrationUserRequest request);

}
