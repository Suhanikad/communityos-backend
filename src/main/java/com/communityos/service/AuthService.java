package com.communityos.service;

import com.communityos.dto.LoginRequestDTO;
import com.communityos.dto.LoginResponseDTO;
import com.communityos.dto.RegisterResponseDTO;
import com.communityos.dto.UserRequestDTO;
import com.communityos.entity.Society;
import com.communityos.entity.User;
import com.communityos.repository.SocietyRepository;
import com.communityos.repository.UserRepository;
import com.communityos.security.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private SocietyRepository societyRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtService jwtService;

    // ==========================
    // REGISTER USER
    // ==========================
    public RegisterResponseDTO register(UserRequestDTO request) {

        System.out.println("========== REGISTER REQUEST ==========");
        System.out.println("Full Name  : " + request.getFullName());
        System.out.println("Email      : " + request.getEmail());
        System.out.println("Phone      : " + request.getPhone());
        System.out.println("Role       : " + request.getRole());
        System.out.println("Society ID : " + request.getSocietyId());
        System.out.println("======================================");

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        Society society = societyRepository.findById(request.getSocietyId())
                .orElseThrow(() ->
                        new RuntimeException("Society not found with ID : " + request.getSocietyId()));

        User user = new User();

        user.setFullName(request.getFullName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setPhone(request.getPhone());
        user.setRole(request.getRole());

        user.setSociety(society);
        user.setApproved(true);

        userRepository.save(user);

        System.out.println("========== USER SAVED ==========");
        System.out.println("User ID    : " + user.getId());
        System.out.println("Society ID : " + user.getSociety().getId());
        System.out.println("================================");

        return RegisterResponseDTO.builder()
                .message("User Registered Successfully")
                .build();
    }

    // ==========================
    // LOGIN USER
    // ==========================
    public LoginResponseDTO login(LoginRequestDTO request) {

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        String token = jwtService.generateToken(user);

        return LoginResponseDTO.builder()
                .token(token)
                .fullName(user.getFullName())
                .email(user.getEmail())
                .role(user.getRole())
                .build();
    }
}