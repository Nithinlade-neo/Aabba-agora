package com.example.AabaaDemo.config;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AgoraProperties {

    @Value("${agora.customer-id}")
    private String customerId;

    @Value("${agora.customer-secret}")
    private String customerSecret;

    @Value("${agora.org-name}")
    private String orgName;

    @Value("${agora.app-name}")
    private String appName;
    @Value("${agora.app-id}")
    private String appId;

    @Value("${agora.app-certificate}")
    private String appCertificate;

    public String getAppId() {
        return appId;
    }

    public String getAppCertificate() {
        return appCertificate;
    }
    public String getCustomerId() {
        return customerId;
    }

    public String getCustomerSecret() {
        return customerSecret;
    }

    public String getOrgName() {
        return orgName;
    }

    public String getAppName() {
        return appName;
    }
}