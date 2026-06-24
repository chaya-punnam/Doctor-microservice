package com.abc.demo.DoctorApp.CONTROLLER;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.abc.demo.DoctorApp.DTO.DoctorDTO;
import com.abc.demo.DoctorApp.ENTITY.DoctorEntity;
import com.abc.demo.DoctorApp.SERVICE.DoctorService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/doctor")
public class DoctorController {

    @Autowired
    private DoctorService doctorService;

    // Create Doctor
    @PostMapping("/create")
    public String createDoctor(
            @Valid @RequestBody DoctorEntity doctorDetails) {

        doctorService.createDoctor(doctorDetails);

        return "Data Successfully Inserted!";
    }

    // Get All Doctors
    @GetMapping("/all")
    public List<DoctorEntity> getAllDoctors() {

        return doctorService.readAllDoctors();
    }

    // Get Particular Doctor using DTO
    @GetMapping("/{doctorId}")
    public DoctorDTO getParticularDoctor(
            @PathVariable Integer doctorId) {

        return doctorService.readParticularDoctor(doctorId);
    }

    // Delete Doctor
    @DeleteMapping("/{doctorId}")
    public String deleteDoctor(
            @PathVariable Integer doctorId) {

        return doctorService.deleteParticularDoctor(doctorId);
    }
}