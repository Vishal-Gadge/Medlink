package com.danger.will.MedLink.api.service.services;

import java.util.List;

import com.danger.will.MedLink.api.model.ReferralModel;

public interface ReferralService {
    
    long addReferral(ReferralModel referralModel);
    ReferralModel getReferralById(long id);
    List<ReferralModel> getAllReferrals();
    String updateReferralStatus(long id , String status);
    Boolean deleteReferral(long id);
}
