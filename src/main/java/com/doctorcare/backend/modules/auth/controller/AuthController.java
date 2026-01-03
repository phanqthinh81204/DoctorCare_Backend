package com.doctorcare.backend.modules.auth.controller;

import com.doctorcare.backend.modules.auth.dto.AuthResponse;
import com.doctorcare.backend.modules.auth.dto.LoginRequest;
import com.doctorcare.backend.modules.auth.dto.RegisterRequest;
import com.doctorcare.backend.common.utils.JwtUtils;
import com.doctorcare.backend.modules.user.entity.User;
import com.doctorcare.backend.modules.user.enums.UserRole;
import com.doctorcare.backend.modules.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;
    private final JwtUtils jwtUtils;

    // Register API
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            return ResponseEntity.badRequest().body("Email already exists");
        }

        User newUser = User.builder().email(request.getEmail()).password(passwordEncoder.encode(request.getPassword()))
                .fullName(request.getFullName())
                .role(UserRole.PATIENT)
                .active(true)
                .build();

        userRepository.save(newUser);

        return ResponseEntity.ok("User registered successfully");

    }

    // Login API
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        // check email and pass
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword()));

        // correct -> gen token
        User user = userRepository.findByEmail(request.getEmail()).orElseThrow();
        String token = jwtUtils.generateToken(user.getEmail());

        return ResponseEntity.ok(AuthResponse.builder().token(token).email(user.getEmail()).role(user.getRole().name()).build());

    }
}
