package com.example.AabaaDemo.model;


import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class VerifyContactResponse {

    private boolean registered;

    private String userId;

    private String mobileNumber;
}