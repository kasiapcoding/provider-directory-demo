package com.octavedemo.provider_directory_demo.loader;

import com.octavedemo.provider_directory_demo.entity.Doctor;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.Unmarshaller;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Reusable XML parsing logic - converts an XML InputStream (matching the
 * <doctors><doctor>...</doctor></doctors> structure) into a List<Doctor>
 * ready to be saved via DoctorRepository.
 *
 * Used by both DataLoader (startup seeding from a bundled resource)
 * and the upload endpoint (runtime parsing of a user-uploaded file).
 */
@Service
public class XmlParserService {

    public List<Doctor> parseDoctors(InputStream xmlStream) throws Exception {
        JAXBContext context = JAXBContext.newInstance(DoctorListXml.class);
        Unmarshaller unmarshaller = context.createUnmarshaller();

        DoctorListXml doctorListXml = (DoctorListXml) unmarshaller.unmarshal(xmlStream);

        return doctorListXml.getDoctors().stream()
                .map(this::toEntity)
                .collect(Collectors.toList());
    }

    private Doctor toEntity(DoctorXml xml) {
        Doctor doctor = new Doctor();
        doctor.setFirstName(xml.getFirstName());
        doctor.setLastName(xml.getLastName());
        doctor.setAge(xml.getAge());
        doctor.setSpecialization(xml.getSpecialization());
        doctor.setLocations(xml.getLocations());
        return doctor;
    }
}