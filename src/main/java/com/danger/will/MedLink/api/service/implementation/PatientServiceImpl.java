package com.danger.will.MedLink.api.service.implementation;

import java.util.ArrayList;
import java.util.List;

import com.danger.will.MedLink.api.repository.HealthcareCenterRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.danger.will.MedLink.api.entity.PatientEntity;
import com.danger.will.MedLink.api.model.PatientModel;
import com.danger.will.MedLink.api.repository.PatientRepository;
import com.danger.will.MedLink.api.service.services.PatientService;

@Service
@RequiredArgsConstructor
public class PatientServiceImpl implements PatientService{

    private final PatientRepository patientRepository;
    private final HealthcareCenterRepository healthcareCenterRepository;

    @Override
    public long addPatient(PatientModel patientModel) {
        PatientEntity patientEntity = new PatientEntity();
        BeanUtils.copyProperties(patientModel, patientEntity);

        patientEntity.setHealthcareCenter(healthcareCenterRepository.findById(patientModel.getHealthcare_center_id())
                                .orElseThrow(()->new RuntimeException("HealthCare Center was not found")));

        PatientEntity save = patientRepository.save(patientEntity);
        return save.getId();
    }

    @Override
    public PatientModel getPatientById(long id) {
        PatientEntity patientEntity = patientRepository.findById(id)
                             .orElseThrow(()->new RuntimeException("Patient not found"));
            
        PatientModel patientModel = new PatientModel();
        BeanUtils.copyProperties(patientEntity, patientModel);

        patientModel.setHealthcare_center_id(patientEntity.getHealthcareCenter().getId());

        return patientModel;
    }

    @Override
    public List<PatientModel> getAllPatient() {
        List<PatientEntity> patientEntities = patientRepository.findAll();
        if(patientEntities.isEmpty()) {
            return new ArrayList<>();
        }
        List<PatientModel> patientModels = new ArrayList<>();

        for(PatientEntity patientEntity : patientEntities){
            PatientModel patientModel = new PatientModel();
            BeanUtils.copyProperties(patientEntity, patientModel);
            patientModel.setHealthcare_center_id(patientEntity.getHealthcareCenter().getId());
            patientModels.add(patientModel);
        }

        return patientModels;
    }

    @Override
    public void updatePatient(long id, PatientModel patientModel) {
        PatientEntity patientEntity = patientRepository.findById(id).orElseThrow(()->new RuntimeException("Patient not found"));

        BeanUtils.copyProperties(patientModel, patientEntity);
        patientEntity.setHealthcareCenter(healthcareCenterRepository.findById(patientModel.getHealthcare_center_id())
                .orElseThrow(()-> new RuntimeException("HealthCare Center not found")));

        patientRepository.save(patientEntity);
    }

    @Override
    public Boolean deletePatient(long id) {
        if(patientRepository.existsById(id)){
            patientRepository.deleteById(id);
            return true;
        }else{
            return false;
        }
    }
}