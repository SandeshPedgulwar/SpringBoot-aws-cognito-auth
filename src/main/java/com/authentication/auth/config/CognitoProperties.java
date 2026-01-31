package com.authentication.auth.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import lombok.Data;


@Data
@Configuration
@ConfigurationProperties(prefix = "cognito")
public class CognitoProperties {
    private String userPoolId;
    private String appClientId;
    private String appClientSecret;
}


