package com.danger.will.MedLink.api.model;

import lombok.Data;

@Data
public class DoctorModel {
    private long id;
    private String name;
    private String username;
    private String password;
    private String role;
    private Long healthcareCenterId;
}