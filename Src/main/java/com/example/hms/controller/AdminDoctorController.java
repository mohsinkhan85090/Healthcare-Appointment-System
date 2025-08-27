package com.example.hms.controller;

import com.example.hms.model.Doctor;
import com.example.hms.repository.DoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/doctors")
public class AdminDoctorController {

    @Autowired
    private DoctorRepository doctorRepo;

    // Show all doctors
    @GetMapping
    public String listDoctors(Model model) {
        model.addAttribute("doctors", doctorRepo.findAll());
        return "admin/doctors"; // maps to templates/admin/doctors.html
    }

    // Show add doctor form
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("doctor", new Doctor());
        return "admin/addDoctor"; // maps to templates/admin/addDoctor.html
    }

    // Save doctor
    @PostMapping("/add")
    public String addDoctor(@ModelAttribute Doctor doctor) {
        doctorRepo.save(doctor);
        return "redirect:/admin/doctors";
    }

    // Delete doctor
    @GetMapping("/delete/{id}")
    public String deleteDoctor(@PathVariable Long id) {
        doctorRepo.deleteById(id);
        return "redirect:/admin/doctors";
    }
}
