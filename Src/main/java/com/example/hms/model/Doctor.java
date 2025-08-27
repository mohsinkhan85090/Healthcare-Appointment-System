package com.example.hms.model;


import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;


@Entity
@Table(name = "doctor")
public class Doctor {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;


@NotBlank
private String name;


@NotBlank
private String specialization;


@Email
private String email;


private boolean active = true;


public Long getId() { return id; }
public void setId(Long id) { this.id = id; }


public String getName() { return name; }
public void setName(String name) { this.name = name; }


public String getSpecialization() { return specialization; }
public void setSpecialization(String specialization) { this.specialization = specialization; }


public String getEmail() { return email; }
public void setEmail(String email) { this.email = email; }


public boolean isActive() { return active; }
public void setActive(boolean active) { this.active = active; }
}