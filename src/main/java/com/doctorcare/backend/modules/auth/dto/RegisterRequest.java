package com.doctorcare.backend.modules.auth.dto;

import com.doctorcare.backend.modules.user.enums.UserRole;
import lombok.Data;

@Data
public class RegisterRequest {
    private String email;
    private String password;
    private String fullName;
}
