package com.example.hms.repository;


import com.example.hms.model.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;


public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
boolean existsByDoctor_IdAndDateAndTimeAndStatus(Long doctorId, LocalDate date, LocalTime time, String status);
List<Appointment> findAllByOrderByDateAscTimeAsc();
List<Appointment> findByDoctor_IdOrderByDateAscTimeAsc(Long doctorId);
List<Appointment> findByDateOrderByTimeAsc(LocalDate date);
}