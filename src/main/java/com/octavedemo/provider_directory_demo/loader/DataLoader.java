package com.octavedemo.provider_directory_demo.loader;

import com.octavedemo.provider_directory_demo.entity.Doctor;
import com.octavedemo.provider_directory_demo.repository.DoctorRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import java.io.InputStream;
import java.util.List;

@Component
public class DataLoader implements CommandLineRunner {

    private final DoctorRepository doctorRepository;
    private final XmlParserService xmlParserService;

    public DataLoader(DoctorRepository doctorRepository, XmlParserService xmlParserService) {
        this.doctorRepository = doctorRepository;
        this.xmlParserService = xmlParserService;
    }

    @Override
    public void run(String... args) throws Exception {
        if (doctorRepository.count() > 0) {
            System.out.println("Doctors table already populated - skipping XML load.");
            return;
        }

        try (InputStream xmlStream = new ClassPathResource("doctors.xml").getInputStream()) {
            List<Doctor> doctors = xmlParserService.parseDoctors(xmlStream);
            doctorRepository.saveAll(doctors);
            System.out.println("Loaded " + doctors.size() + " doctors from doctors.xml");
        }
    }
}