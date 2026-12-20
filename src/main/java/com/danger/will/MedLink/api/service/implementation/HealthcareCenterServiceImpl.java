package com.danger.will.MedLink.api.service.implementation;

import java.util.ArrayList;
import java.util.List;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.danger.will.MedLink.api.entity.HealthcareCenterEntity;
import com.danger.will.MedLink.api.model.HealthcareCenterModel;
import com.danger.will.MedLink.api.repository.HealthcareCenterRepository;
import com.danger.will.MedLink.api.service.services.HealthcareCenterService;

@Service
@RequiredArgsConstructor
public class HealthcareCenterServiceImpl implements HealthcareCenterService{

    private final HealthcareCenterRepository healthcareCenterRepository;


    @Override
    public long addHealthcareCenter(HealthcareCenterModel healthcareCenterModel) {
        HealthcareCenterEntity healthcareCenterEntity = new HealthcareCenterEntity();
        BeanUtils.copyProperties(healthcareCenterModel, healthcareCenterEntity);
        HealthcareCenterEntity save = healthcareCenterRepository.save(healthcareCenterEntity);
        return save.getId();
    }

    @Override
    public HealthcareCenterModel getHealthcareCenterById(long id) {
        HealthcareCenterModel healthcareCenterModel = new HealthcareCenterModel();
        HealthcareCenterEntity healthcareCenterEntity = healthcareCenterRepository.findById(id)
                                           .orElseThrow(()->new RuntimeException("Record not found"));
        
        BeanUtils.copyProperties(healthcareCenterEntity, healthcareCenterModel);
        return healthcareCenterModel;
    }

    @Override
    public List<HealthcareCenterModel> getAllFacilities() {
        List<HealthcareCenterEntity> healthcareCenterEntities = healthcareCenterRepository.findAll();
        List<HealthcareCenterModel> healthcareCenterModels = new ArrayList<>();

        for(HealthcareCenterEntity healthcareCenterEntity : healthcareCenterEntities){
            HealthcareCenterModel tempHealthcareCenterModel = new HealthcareCenterModel();
            BeanUtils.copyProperties(healthcareCenterEntity, tempHealthcareCenterModel);
            healthcareCenterModels.add(tempHealthcareCenterModel);
        }

        return healthcareCenterModels;
    }

    @Override
    public void updateHealthcareCenter(long id, HealthcareCenterModel healthcareCenterModel) {
        HealthcareCenterEntity healthcareCenterEntity = healthcareCenterRepository.findById(id)
                                           .orElseThrow(()->new RuntimeException("Record not found"));

        BeanUtils.copyProperties(healthcareCenterModel, healthcareCenterEntity);
        healthcareCenterRepository.save(healthcareCenterEntity);
    }

    @Override
    public Boolean deleteHealthcareCenter(long id) {
        if(healthcareCenterRepository.existsById(id)){
            healthcareCenterRepository.deleteById(id);
            return true;
        }else{
            return false;
        }
    }
}