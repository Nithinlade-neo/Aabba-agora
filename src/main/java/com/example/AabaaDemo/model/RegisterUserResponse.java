package com.example.AabaaDemo.model;



import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class RegisterUserResponse {

    private String userId;

    private String mobileNumber;

    private String message;
}