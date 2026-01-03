package com.doctorcare.backend.common.seeder;

import com.doctorcare.backend.modules.user.entity.User;
import com.doctorcare.backend.modules.user.enums.UserRole;
import com.doctorcare.backend.modules.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
@Component
@RequiredArgsConstructor
public class UserSeeder implements CommandLineRunner {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    @Override
    public void run(String... args) throws Exception {
        if (!userRepository.existsByEmail("admin@doctorcare.com")){
            User admin = User.builder().email("admin@doctorcare.com")
                    .password(passwordEncoder.encode("123456"))
                    .fullName("Super Admin")
                    .role(UserRole.ADMIN).build();

            userRepository.save(admin);
            System.out.println("Admin has been saved");
        }
    }
}
