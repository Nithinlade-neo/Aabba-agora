package com.example.AabaaDemo.service;
public interface AgoraAuthService {

    String generateAppToken();
    String generateUserToken(String userId);
}
