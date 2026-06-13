package com.octavedemo.provider_directory_demo.loader;

import jakarta.xml.bind.annotation.*;

import java.util.List;

@XmlRootElement(name = "doctors")
@XmlAccessorType(XmlAccessType.FIELD)
public class DoctorListXml {

    @XmlElement(name = "doctor")
    private List<DoctorXml> doctors;

    public List<DoctorXml> getDoctors() {
        return doctors;
    }

    public void setDoctors(List<DoctorXml> doctors) {
        this.doctors = doctors;
    }
}