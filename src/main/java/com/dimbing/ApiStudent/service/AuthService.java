package com.dimbing.ApiStudent.service;

import com.dimbing.ApiStudent.dto.request.LoginRequest;
import com.dimbing.ApiStudent.dto.response.LoginResponse;

public interface AuthService {
  LoginResponse login(LoginRequest request);
}
