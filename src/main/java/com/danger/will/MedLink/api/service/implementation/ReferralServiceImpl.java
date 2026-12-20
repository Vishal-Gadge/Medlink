package com.danger.will.MedLink.api.service.implementation;

import java.util.ArrayList;
import java.util.List;

import com.danger.will.MedLink.api.entity.HealthcareCenterEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.danger.will.MedLink.api.entity.PatientEntity;
import com.danger.will.MedLink.api.entity.ReferralEntity;
import com.danger.will.MedLink.api.model.ReferralModel;
import com.danger.will.MedLink.api.repository.DoctorRepository;
import com.danger.will.MedLink.api.repository.HealthcareCenterRepository;
import com.danger.will.MedLink.api.repository.PatientRepository;
import com.danger.will.MedLink.api.repository.ReferralRepository;
import com.danger.will.MedLink.api.service.services.ReferralService;

@Service
@RequiredArgsConstructor
public class ReferralServiceImpl implements ReferralService{

    private final ReferralRepository referralRepository;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;
    private final HealthcareCenterRepository healthcareCenterRepository;

    @Override
    public long addReferral(ReferralModel referralModel) {
        //if both are same doctors
        if(referralModel.getReceivingDoctorId() == referralModel.getReferringDoctorId()){
            throw new RuntimeException("Referring Doctor and Receiving doctor both are same");
        }

        ReferralEntity referralEntity = new ReferralEntity();

        referralEntity.setPatient(patientRepository.findById(referralModel.getPatientId())
                .orElseThrow(()->new RuntimeException("Patient not found for given patient id")));

        referralEntity.setHealthcareCenter(healthcareCenterRepository.findById(referralModel.getHealthcareCenterId())
                .orElseThrow(()->new RuntimeException("HealthcareCenter not found for given healthcareCenter id")));

        referralEntity.setReferringDoctor(doctorRepository.findById(referralModel.getReferringDoctorId())
                .orElseThrow(()->new RuntimeException("Referring doctor not found for given referring doctor id")));
        
        referralEntity.setReceivingDoctor(doctorRepository.findById(referralModel.getReceivingDoctorId())
                .orElseThrow(()->new RuntimeException("Receiving doctor not found for given receiving doctor id")));

        //did receiving doctor works in that facility
        long facilityId = referralEntity.getReceivingDoctor().getHealthcareCenter().getId();
        if(facilityId != referralModel.getHealthcareCenterId()){
            throw new RuntimeException("The Doctor didn't work in that Healthcare center");
        }

        referralEntity.setStatus("Pending"); //default
        referralEntity.setDiagnosis(referralModel.getDiagnosis());
        ReferralEntity save = referralRepository.save(referralEntity);

        return save.getId();
    }

    @Override
    public ReferralModel getReferralById(long id) {
        ReferralModel tempReferralModel = new ReferralModel();
        //finding referral
        ReferralEntity referralEntity = referralRepository.findById(id)
                                            .orElseThrow(()->new RuntimeException(
                                                "Referral not found for given referral id"));

        BeanUtils.copyProperties(referralEntity, tempReferralModel);

        //manually adding patient id to referral model
        //long but simple way
        PatientEntity patientEntity = referralEntity.getPatient();
        long patientId = patientEntity.getId();
        tempReferralModel.setPatientId(patientId);

        //manually adding healthcareCenter id to referral model's field HealthcareCenterId
        tempReferralModel.setHealthcareCenterId(referralEntity.getHealthcareCenter().getId());

        //adding referring doctor
        tempReferralModel.setReferringDoctorId(referralEntity.getReferringDoctor().getId());

        //adding receiving doctor
        tempReferralModel.setReceivingDoctorId(referralEntity.getReceivingDoctor().getId());

        return tempReferralModel;
    }

    @Override
    public List<ReferralModel> getAllReferrals() {
        //getting all referrals
        List<ReferralEntity> referralEntities = referralRepository.findAll();

        //storage
        List<ReferralModel> referralModels = new ArrayList<>();

        for(ReferralEntity referralEntity : referralEntities){
            ReferralModel tempReferralModel2 = new ReferralModel();          //temp storage
            BeanUtils.copyProperties(referralEntity, tempReferralModel2);    //copying mainly id,diagnosis,status

            //copying other fields mainly foreign keys
            tempReferralModel2.setPatientId(referralEntity.getPatient().getId());
            tempReferralModel2.setHealthcareCenterId(referralEntity.getHealthcareCenter().getId());
            tempReferralModel2.setReferringDoctorId(referralEntity.getReferringDoctor().getId());
            tempReferralModel2.setReceivingDoctorId(referralEntity.getReceivingDoctor().getId());

            //adding into list
            referralModels.add(tempReferralModel2);
        }
        
        return referralModels;
    }

    @Override
    public String updateReferralStatus(long id, String status) {
        //getting the particular entity of input id
        ReferralEntity referralEntity =  referralRepository.findById(id).orElseThrow(()->new RuntimeException(
                                                "Referral for given id not found"));

        //if already completed
        if(referralEntity.getStatus().equals("Completed")){
            throw new RuntimeException("Referral has been completed and patient has been diagnosed");
        }

        //updating status only
        referralEntity.setStatus(status);

        referralRepository.save(referralEntity);
        return "Status of Referral id: "+id+" has been changed to: "+referralEntity.getStatus();
    }

    @Override
    public Boolean deleteReferral(long id) {
        if(referralRepository.existsById(id)){
            referralRepository.deleteById(id);
            return true;
        }else{
            return false;
        }
    }
}