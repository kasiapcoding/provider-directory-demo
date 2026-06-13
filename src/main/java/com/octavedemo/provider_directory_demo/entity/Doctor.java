package com.octavedemo.provider_directory_demo.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.List;

@Entity
@Table(name = "doctor")
@Data
public class Doctor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    private Long id;

    @NotBlank(message = "First name is required")
    private String firstName;

    @NotBlank(message = "Last name is required")
    private String lastName;

    @Min(value = 0, message = "Age must be positive")
    @Max(value = 120, message = "Age must be realistic")
    private int age;

    @NotBlank(message = "Specialization is required")
    private String specialization;

    @ElementCollection
    @CollectionTable(
            name = "doctor_locations",
            joinColumns = @JoinColumn(name = "doctor_id")
    )

    @Column(name = "location")
    private List<String> locations;

}
