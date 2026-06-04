package com.example.AabaaDemo.serviceimpl;
import com.example.AabaaDemo.config.AgoraProperties;
import com.example.AabaaDemo.service.AgoraAuthService;
import io.agora.chat.ChatTokenBuilder2;
import org.springframework.stereotype.Service;

@Service
public class AgoraAuthServiceImpl
        implements AgoraAuthService {

    private final AgoraProperties agoraProperties;

    public AgoraAuthServiceImpl(
            AgoraProperties agoraProperties) {

        this.agoraProperties = agoraProperties;
    }

    @Override
    public String generateAppToken() {

        ChatTokenBuilder2 builder =
                new ChatTokenBuilder2();

        return builder.buildAppToken(
                agoraProperties.getAppId(),
                agoraProperties.getAppCertificate(),
                3600);
    }

    @Override
    public String generateUserToken(
            String userId) {

        ChatTokenBuilder2 builder =
                new ChatTokenBuilder2();

        return builder.buildUserToken(
                agoraProperties.getAppId(),
                agoraProperties.getAppCertificate(),
                userId,
                3600);
    }

}
