package com.octavedemo.provider_directory_demo.controller;

import com.octavedemo.provider_directory_demo.entity.Doctor;
import com.octavedemo.provider_directory_demo.loader.XmlParserService;
import com.octavedemo.provider_directory_demo.repository.DoctorRepository;
import com.octavedemo.provider_directory_demo.service.DoctorService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/doctors")
@CrossOrigin(origins = "*")
public class DoctorController {

    private final DoctorService doctorService;
    private final DoctorRepository doctorRepository;
    private final XmlParserService xmlParserService;

    public DoctorController(DoctorService doctorService,
                            DoctorRepository doctorRepository,
                            XmlParserService xmlParserService) {
        this.doctorService = doctorService;
        this.doctorRepository = doctorRepository;
        this.xmlParserService = xmlParserService;
    }

    @GetMapping
    public List<Doctor> getAllDoctors() {
        return doctorService.getAllDoctors();
    }

    @GetMapping("/specialization/{specialization}")
    public List<Doctor> getDoctorsBySpecialization(@PathVariable String specialization) {
        return doctorService.getDoctorsBySpecialization(specialization);
    }

    @PostMapping("/upload")
    public List<Doctor> uploadDoctors(@RequestParam("file") MultipartFile file) throws Exception {
        List<Doctor> doctors = xmlParserService.parseDoctors(file.getInputStream());
        return doctorRepository.saveAll(doctors);
    }
}