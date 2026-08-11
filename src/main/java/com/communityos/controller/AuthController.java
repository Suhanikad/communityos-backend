package com.communityos.controller;

import com.communityos.dto.LoginRequestDTO;
import com.communityos.dto.LoginResponseDTO;
import com.communityos.dto.RegisterResponseDTO;
import com.communityos.dto.UserRequestDTO;
import com.communityos.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private AuthService authService;

    // REGISTER
    @PostMapping("/register")
    public RegisterResponseDTO register(
            @Valid @RequestBody UserRequestDTO request) {

        return authService.register(request);
    }

    // LOGIN
    @PostMapping("/login")
    public LoginResponseDTO login(
            @RequestBody LoginRequestDTO request) {

        return authService.login(request);
    }
}