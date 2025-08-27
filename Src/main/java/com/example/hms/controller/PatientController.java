package com.example.hms.controller;

import com.example.hms.model.Patient;
import com.example.hms.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/patients")
public class PatientController {

    @Autowired
    private PatientRepository patientRepo;

    // Show register form
    @GetMapping("/register")
    public String showRegisterForm(Model model) {
        model.addAttribute("patient", new Patient());
        return "patients/register"; // maps to templates/patients/register.html
    }

    // Save patient
    @PostMapping("/register")
    public String registerPatient(@ModelAttribute Patient patient) {
        patientRepo.save(patient);
        return "redirect:/";
    }
}
