package com.example.AabaaDemo.controller;



import com.example.AabaaDemo.model.UserTokenResponse;
import com.example.AabaaDemo.service.AgoraAuthService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
//
//@RestController
//public class AgoraController {
//
//    private final AgoraAuthService agoraAuthService;
//
//    public AgoraController(
//            AgoraAuthService agoraAuthService) {
//
//        this.agoraAuthService = agoraAuthService;
//    }
//
//    @GetMapping("/test-token")
//    public String testToken() {
//
//        System.out.println("TEST TOKEN API HIT");
//
//        return agoraAuthService.generateAppToken();
//    }
//
//    @GetMapping("/user-token/{userId}")
//    public UserTokenResponse getUserToken(
//            @PathVariable String userId) {
//
//        String token =
//                agoraAuthService.generateUserToken(
//                        userId);
//
//        return UserTokenResponse.builder()
//                .userId(userId)
//                .token(token)
//                .build();
//    }
//}
@RestController
@RequestMapping("/api/agora")
public class AgoraController {

    private final AgoraAuthService agoraAuthService;

    public AgoraController(
            AgoraAuthService agoraAuthService) {

        this.agoraAuthService = agoraAuthService;
    }

    @GetMapping("/user-token/{userId}")
    public UserTokenResponse getUserToken(
            @PathVariable String userId) {

        String token =
                agoraAuthService.generateUserToken(
                        userId);

        return UserTokenResponse.builder()
                .userId(userId)
                .token(token)
                .build();
    }
}