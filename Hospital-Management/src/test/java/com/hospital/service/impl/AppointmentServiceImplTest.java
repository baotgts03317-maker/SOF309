package com.hospital.service.impl;

import com.hospital.dto.AppointmentCreateDTO;
import com.hospital.entity.Appointment;
import com.hospital.entity.AppointmentStatus;
import com.hospital.entity.Doctor;
import com.hospital.entity.Patient;
import com.hospital.exception.AppointmentConflictException;
import com.hospital.exception.BadRequestException;
import com.hospital.repository.AppointmentRepository;
import com.hospital.repository.DoctorRepository;
import com.hospital.repository.PatientRepository;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@ExtendWith(com.hospital.ExtentReportExtension.class)
class AppointmentServiceImplTest {
    @Mock AppointmentRepository appointmentRepository;
    @Mock DoctorRepository doctorRepository;
    @Mock PatientRepository patientRepository;
    @InjectMocks AppointmentServiceImpl service;

    @Test
    @Tag("smoke")
    void booksFutureAppointmentAsPending() {
        Doctor doctor = Doctor.builder().id(2L).build();
        Patient patient = Patient.builder().id(3L).build();
        AppointmentCreateDTO dto = request(LocalDate.now().plusDays(1));
        when(doctorRepository.findById(2L)).thenReturn(Optional.of(doctor));
        when(patientRepository.findById(3L)).thenReturn(Optional.of(patient));
        when(appointmentRepository.existsByDoctorAndAppointmentDate(doctor, dto.getAppointmentDate())).thenReturn(false);
        when(appointmentRepository.save(any(Appointment.class))).thenAnswer(call -> call.getArgument(0));

        Appointment result = service.bookAppointment(dto);

        assertEquals(AppointmentStatus.PENDING, result.getStatus());
        assertEquals(doctor, result.getDoctor());
        assertEquals(patient, result.getPatient());
        verify(appointmentRepository).save(any(Appointment.class));
    }

    @Test
    void rejectsPastAppointment() {
        when(doctorRepository.findById(2L)).thenReturn(Optional.of(Doctor.builder().id(2L).build()));
        when(patientRepository.findById(3L)).thenReturn(Optional.of(Patient.builder().id(3L).build()));
        assertThrows(BadRequestException.class, () -> service.bookAppointment(request(LocalDate.now().minusDays(1))));
        verify(appointmentRepository, never()).save(any());
    }

    @Test
    void rejectsConflictingAppointment() {
        Doctor doctor = Doctor.builder().id(2L).build();
        when(doctorRepository.findById(2L)).thenReturn(Optional.of(doctor));
        when(patientRepository.findById(3L)).thenReturn(Optional.of(Patient.builder().id(3L).build()));
        when(appointmentRepository.existsByDoctorAndAppointmentDate(doctor, LocalDate.now().plusDays(1))).thenReturn(true);
        assertThrows(AppointmentConflictException.class, () -> service.bookAppointment(request(LocalDate.now().plusDays(1))));
        verify(appointmentRepository, never()).save(any());
    }

    private AppointmentCreateDTO request(LocalDate date) {
        AppointmentCreateDTO dto = new AppointmentCreateDTO();
        dto.setDoctorId(2L);
        dto.setPatientId(3L);
        dto.setAppointmentDate(date);
        dto.setAppointmentTime(LocalTime.of(10, 0));
        dto.setReason("Khám tổng quát giả lập");
        return dto;
    }
}
