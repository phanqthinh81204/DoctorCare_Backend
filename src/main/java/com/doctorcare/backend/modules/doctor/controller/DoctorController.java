package com.doctorcare.backend.modules.doctor.controller;

import com.doctorcare.backend.modules.auth.dto.RegisterRequest;
import com.doctorcare.backend.modules.user.entity.User;
import com.doctorcare.backend.modules.user.enums.UserRole;
import com.doctorcare.backend.modules.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/doctors")
@RequiredArgsConstructor
public class DoctorController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    // API FOR ADMIN
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> createDoctorAccount(@RequestBody RegisterRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            return ResponseEntity.badRequest().body("Error: Email already exists!");
        }

        // DOCTOR ROLE CREATE
        User doctor = User.builder()
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .fullName(request.getFullName())
                .role(UserRole.DOCTOR)
                .active(true)
                .build();

        userRepository.save(doctor);

        // (Sau này sẽ thêm logic tạo DoctorProfile ở đây)

        return ResponseEntity.ok("Doctor account created successfully by Admin!");
    }
}