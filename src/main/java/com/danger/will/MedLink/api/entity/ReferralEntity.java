package com.danger.will.MedLink.api.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name="referralEntity")
public class ReferralEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @ManyToOne
    @JoinColumn(name = "patientId")
    private PatientEntity patient;

    @ManyToOne
    @JoinColumn(name = "healthcareCenterId")
    private HealthcareCenterEntity healthcareCenter;

    @ManyToOne
    @JoinColumn(name = "referringDoctorId")
    private DoctorEntity referringDoctor;

    @ManyToOne
    @JoinColumn(name = "receivingDoctorId")
    private DoctorEntity receivingDoctor;

    private String diagnosis;
    private String status;
}