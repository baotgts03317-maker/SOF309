package com.hospital;

import com.hospital.entity.Role;
import com.hospital.entity.User;
import com.hospital.repository.UserRepository;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Profile;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDateTime;

@TestConfiguration
@Profile("test")
public class HospitalTestDataConfiguration {
    @Bean
    org.springframework.boot.CommandLineRunner seedTestAdministrator(UserRepository users, PasswordEncoder encoder) {
        return args -> {
            if (!users.existsByEmail("admin@example.test")) {
                users.save(User.builder()
                        .fullName("Quản trị viên thử nghiệm")
                        .email("admin@example.test")
                        .password(encoder.encode("DemoAdmin123!"))
                        .phone("0900000001")
                        .enabled(true)
                        .role(Role.ROLE_ADMIN)
                        .createdAt(LocalDateTime.now())
                        .build());
            }
        };
    }
}
