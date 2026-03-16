package com.padmanabha.blog.rest.api.service;

import com.padmanabha.blog.rest.api.payload.LoginDto;
import com.padmanabha.blog.rest.api.payload.RegisterDto;

public interface AuthService {
    String login(LoginDto loginDto);
    String register(RegisterDto registerDto);
}
