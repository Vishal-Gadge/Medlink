package com.danger.will.MedLink.api.entity;

import java.time.LocalDate;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name="patientEntity")
public class PatientEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    
    @Column(nullable=false)
    private String username;

    private LocalDate dateOfBirth;

    private String gender;
    private String contactNumber;

    @ManyToOne
    @JoinColumn(name = "healthcare_center_id")
    private HealthcareCenterEntity healthcareCenter;
}
