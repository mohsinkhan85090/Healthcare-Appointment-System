package com.example.hms.model;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import java.time.LocalTime;


@Entity
@Table(name = "appointments")
public class Appointment {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;


@ManyToOne(optional = false)
@JoinColumn(name = "doctor_id")
private Doctor doctor;


@ManyToOne(optional = false)
@JoinColumn(name = "patient_id")
private Patient patient;


@NotNull
private LocalDate date; // yyyy-MM-dd


@NotNull
private LocalTime time; // HH:mm


private String status = "BOOKED"; // or CANCELLED


public Long getId() { return id; }
public void setId(Long id) { this.id = id; }


public Doctor getDoctor() { return doctor; }
public void setDoctor(Doctor doctor) { this.doctor = doctor; }


public Patient getPatient() { return patient; }
public void setPatient(Patient patient) { this.patient = patient; }


public LocalDate getDate() { return date; }
public void setDate(LocalDate date) { this.date = date; }


public LocalTime getTime() { return time; }
public void setTime(LocalTime time) { this.time = time; }


public String getStatus() { return status; }
public void setStatus(String status) { this.status = status; }
}