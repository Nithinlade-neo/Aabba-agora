package com.example.AabaaDemo.controller;


import com.example.AabaaDemo.model.RegisterUserResponse;
import com.example.AabaaDemo.model.RegisterUserRequest;
import com.example.AabaaDemo.model.VerifyContactRequest;
import com.example.AabaaDemo.model.VerifyContactResponse;
import com.example.AabaaDemo.service.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public RegisterUserResponse registerUser(
            @RequestBody RegisterUserRequest request) {

        return userService.registerUser(request);
    }


    @PostMapping("/verify")
    public VerifyContactResponse verifyContact(
            @RequestBody VerifyContactRequest request) {

        return userService.verifyContact(request);
    }
}