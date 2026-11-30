package com.hospital.service.impl;

import com.hospital.dto.RegisterDTO;
import com.hospital.entity.Patient;
import com.hospital.entity.Role;
import com.hospital.entity.User;
import com.hospital.exception.EmailAlreadyExistsException;
import com.hospital.repository.PatientRepository;
import com.hospital.repository.UserRepository;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import java.util.Optional;

@ExtendWith(MockitoExtension.class)
@ExtendWith(com.hospital.ExtentReportExtension.class)
class UserServiceImplTest {
    @Mock UserRepository userRepository;
    @Mock PatientRepository patientRepository;
    @Mock PasswordEncoder passwordEncoder;
    @InjectMocks UserServiceImpl service;

    @Test
    @Tag("smoke")
    void registersPatientWithEncodedPasswordAndProfile() {
        RegisterDTO dto = new RegisterDTO();
        dto.setFullName("Bệnh nhân thử nghiệm");
        dto.setEmail("patient@example.test");
        dto.setPassword("Demo123!");
        dto.setConfirmPassword("Demo123!");
        dto.setPhone("0900000000");
        when(userRepository.existsByEmail(dto.getEmail())).thenReturn(false);
        when(passwordEncoder.encode(dto.getPassword())).thenReturn("encoded-demo-password");
        when(userRepository.save(any(User.class))).thenAnswer(call -> {
            User user = call.getArgument(0); user.setId(15L); return user;
        });

        User result = service.register(dto);

        assertEquals(Role.ROLE_PATIENT, result.getRole());
        assertEquals("encoded-demo-password", result.getPassword());
        verify(patientRepository).save(argThat((Patient patient) -> patient.getUser().getId().equals(15L)));
    }

    @Test
    void rejectsDuplicateEmailWithoutSaving() {
        RegisterDTO dto = new RegisterDTO();
        dto.setEmail("patient@example.test");
        when(userRepository.existsByEmail(dto.getEmail())).thenReturn(true);
        assertThrows(EmailAlreadyExistsException.class, () -> service.register(dto));
        verify(userRepository, never()).save(any());
        verify(patientRepository, never()).save(any());
    }

    @Test
    void deletesPatientProfileBeforeUser() {
        User user = User.builder().id(15L).email("patient@example.test").build();
        Patient patient = Patient.builder().id(20L).user(user).build();
        when(userRepository.findById(15L)).thenReturn(Optional.of(user));
        when(patientRepository.findByUser(user)).thenReturn(Optional.of(patient));

        service.delete(15L);

        verify(patientRepository).delete(patient);
        verify(userRepository).deleteById(15L);
    }
}
