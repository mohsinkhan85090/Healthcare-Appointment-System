package com.example.hms.service;


import com.example.hms.model.Appointment;
import com.example.hms.model.Doctor;
import com.example.hms.model.Patient;
import com.example.hms.repository.AppointmentRepository;
import com.example.hms.repository.DoctorRepository;
import com.example.hms.repository.PatientRepository;
import org.springframework.stereotype.Service;


import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Optional;


@Service
public class BookingService {
private final AppointmentRepository appointmentRepository;
private final DoctorRepository doctorRepository;
private final PatientRepository patientRepository;


public BookingService(AppointmentRepository appointmentRepository,
DoctorRepository doctorRepository,
PatientRepository patientRepository) {
this.appointmentRepository = appointmentRepository;
this.doctorRepository = doctorRepository;
this.patientRepository = patientRepository;
}
}