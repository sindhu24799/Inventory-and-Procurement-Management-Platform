package com.enterprise.ipms.service;

import com.enterprise.ipms.dto.request.LoginRequest;
import com.enterprise.ipms.dto.request.RegisterRequest;
import com.enterprise.ipms.dto.response.AuthResponse;

public interface AuthService {

    AuthResponse register(RegisterRequest request);

    AuthResponse login(LoginRequest request);
}
