//package com.example.AabaaDemo.serviceimpl;
//
//
//
//import com.example.AabaaDemo.enitity.AppUser;
//import com.example.AabaaDemo.exception.UserAlreadyExistsException;
//import com.example.AabaaDemo.model.RegisterUserRequest;
//import com.example.AabaaDemo.model.RegisterUserResponse;
//import com.example.AabaaDemo.model.VerifyContactRequest;
//import com.example.AabaaDemo.model.VerifyContactResponse;
//import com.example.AabaaDemo.repository.UserRepository;
//import com.example.AabaaDemo.service.UserService;
//import org.springframework.stereotype.Service;
//
//import java.time.LocalDateTime;
//import java.util.Optional;
//import java.util.UUID;
//
//@Service
//public class UserServiceImpl implements UserService {
//
//    private final UserRepository userRepository;
//
//    public UserServiceImpl(UserRepository userRepository) {
//        this.userRepository = userRepository;
//    }
//
//    @Override
//    public RegisterUserResponse registerUser(RegisterUserRequest request) {
//
//        Optional<AppUser> existingUser =
//                userRepository.findByMobileNumber(
//                        request.getMobileNumber());
//
//        if (existingUser.isPresent()) {
//            throw new UserAlreadyExistsException(
//                    "Mobile number already registered");
//        }
//
//        AppUser appUser = AppUser.builder()
//                .userId("USR-" + UUID.randomUUID().toString().substring(0, 8))
//                .mobileNumber(request.getMobileNumber())
//                .createdAt(LocalDateTime.now())
//                .build();
//
//        AppUser savedUser = userRepository.save(appUser);
//
//        return RegisterUserResponse.builder()
//                .userId(savedUser.getUserId())
//                .mobileNumber(savedUser.getMobileNumber())
//                .message("User registered successfully")
//                .build();
//    }
//
//    @Override
//    public VerifyContactResponse verifyContact(
//
//            VerifyContactRequest request) {
//
//        Optional<AppUser> appUser =
//                userRepository.findByMobileNumber(
//                        request.getMobileNumber());
//
//        if (appUser.isPresent()) {
//
//            return VerifyContactResponse.builder()
//                    .registered(true)
//                    .userId(appUser.get().getUserId())
//                    .mobileNumber(appUser.get().getMobileNumber())
//                    .build();
//        }
//
//        return VerifyContactResponse.builder()
//                .registered(false)
//                .build();
//    }
//}


package com.example.AabaaDemo.serviceimpl;

import com.example.AabaaDemo.enitity.AppUser;
import com.example.AabaaDemo.exception.UserAlreadyExistsException;
import com.example.AabaaDemo.model.RegisterUserRequest;
import com.example.AabaaDemo.model.RegisterUserResponse;
import com.example.AabaaDemo.model.VerifyContactRequest;
import com.example.AabaaDemo.model.VerifyContactResponse;
import com.example.AabaaDemo.repository.UserRepository;
import com.example.AabaaDemo.service.AgoraChatService;
import com.example.AabaaDemo.service.UserService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final AgoraChatService agoraChatService;

    public UserServiceImpl(
            UserRepository userRepository,
            AgoraChatService agoraChatService) {

        this.userRepository = userRepository;
        this.agoraChatService = agoraChatService;

    }

    @Override
    public RegisterUserResponse registerUser(
            RegisterUserRequest request) {

        Optional<AppUser> existingUser =
                userRepository.findByMobileNumber(
                        request.getMobileNumber());

        if (existingUser.isPresent()) {
            throw new UserAlreadyExistsException(
                    "Mobile number already registered");
        }

        AppUser appUser = AppUser.builder()
                .userId(
                        "USR-"
                                + UUID.randomUUID()
                                .toString()
                                .substring(0, 8))
                .mobileNumber(
                        request.getMobileNumber())
                .createdAt(
                        LocalDateTime.now())
                .build();

//        AppUser savedUser =
//                userRepository.save(appUser);
//
//        // Create user in Agora
//        agoraChatService.createAgoraUser(
//                savedUser.getUserId());
//
//        return RegisterUserResponse.builder()
//                .userId(savedUser.getUserId())
//                .mobileNumber(savedUser.getMobileNumber())
//                .message("User registered successfully")
//                .build();

        AppUser savedUser = userRepository.save(appUser);

        try {

            agoraChatService.createAgoraUser(
                    savedUser.getUserId());

        } catch (Exception ex) {

            System.out.println(
                    "Agora User Creation Failed : "
                            + ex.getMessage());
        }

        return RegisterUserResponse.builder()
                .userId(savedUser.getUserId())
                .mobileNumber(savedUser.getMobileNumber())
                .message("User registered successfully")
                .build();
    }

    @Override
    public VerifyContactResponse verifyContact(
            VerifyContactRequest request) {

        Optional<AppUser> appUser =
                userRepository.findByMobileNumber(
                        request.getMobileNumber());

        if (appUser.isPresent()) {

            return VerifyContactResponse.builder()
                    .registered(true)
                    .userId(appUser.get().getUserId())
                    .mobileNumber(appUser.get().getMobileNumber())
                    .build();
        }

        return VerifyContactResponse.builder()
                .registered(false)
                .build();
    }
}