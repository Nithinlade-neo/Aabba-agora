package com.example.AabaaDemo.serviceimpl;

import com.example.AabaaDemo.config.AgoraProperties;
import com.example.AabaaDemo.service.AgoraAuthService;
import com.example.AabaaDemo.service.AgoraChatService;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@Service
public class AgoraChatServiceImpl
        implements AgoraChatService {

    private final AgoraProperties agoraProperties;
    private final AgoraAuthService agoraAuthService;

    public AgoraChatServiceImpl(
            AgoraProperties agoraProperties,
            AgoraAuthService agoraAuthService) {

        this.agoraProperties = agoraProperties;
        this.agoraAuthService = agoraAuthService;
    }

    @Override
    public void createAgoraUser(String userId) {

        String url =
                "https://a61.chat.agora.io/"
                        + agoraProperties.getOrgName()
                        + "/"
                        + agoraProperties.getAppName()
                        + "/users";

        HttpHeaders headers = new HttpHeaders();

        headers.setContentType(
                MediaType.APPLICATION_JSON);

        String token =
                agoraAuthService.generateAppToken();

        System.out.println(
                "Generated Token = "
                        + token);

        headers.setBearerAuth(token);

        Map<String, String> body =
                new HashMap<>();

        body.put("username", userId);
        body.put("password", "123456");
        body.put("nickname", userId);

        HttpEntity<Map<String, String>> entity =
                new HttpEntity<>(body, headers);

        RestTemplate restTemplate =
                new RestTemplate();

        ResponseEntity<String> response =
                restTemplate.exchange(
                        url,
                        HttpMethod.POST,
                        entity,
                        String.class);

        System.out.println(
                "Agora User Created : "
                        + response.getBody());
    }
}