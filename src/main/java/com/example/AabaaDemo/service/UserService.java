package com.example.AabaaDemo.service;

import com.example.AabaaDemo.model.RegisterUserRequest;
import com.example.AabaaDemo.model.RegisterUserResponse;
import com.example.AabaaDemo.model.VerifyContactRequest;
import com.example.AabaaDemo.model.VerifyContactResponse;


public interface UserService {

    RegisterUserResponse registerUser(RegisterUserRequest request);

    VerifyContactResponse verifyContact(
            VerifyContactRequest request);
}
