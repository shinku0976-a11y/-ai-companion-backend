package com.aicompanion.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "jwt")
public class JwtProperties {

    private String secret = "aicompanion-jwt-secret-key-for-signing-tokens-2024";

    private long expiration = 86400000; // 24 hours in milliseconds
}
