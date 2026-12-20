package com.danger.will.MedLink.api.service.services;

import java.util.List;

import com.danger.will.MedLink.api.model.PatientModel;

public interface PatientService {

    long addPatient(PatientModel patientModel);
    PatientModel getPatientById(long id);
    List<PatientModel> getAllPatient();
    void updatePatient(long id, PatientModel patientModel);
    Boolean deletePatient(long id);
    
}
