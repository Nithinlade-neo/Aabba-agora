package com.example.AabaaDemo.model;




import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class RegisterUserRequest {

    @NotBlank(message = "Mobile number is required")

    private String mobileNumber;
}