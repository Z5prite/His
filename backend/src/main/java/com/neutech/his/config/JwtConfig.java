package com.neutech.his.config;

import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.security.Key;

@Component
public class JwtConfig {

    private static final Logger logger = LoggerFactory.getLogger(JwtConfig.class);
    
    private static final String DEFAULT_SECRET_STRING = "neutech-hospital-outpatient-management-system-secret-key-2024";
    private static final String SECRET_STRING = System.getenv().getOrDefault("JWT_SECRET", DEFAULT_SECRET_STRING);
    private static final Key SECRET_KEY = Keys.hmacShaKeyFor(SECRET_STRING.getBytes());

    static {
        if (!SECRET_STRING.equals(DEFAULT_SECRET_STRING)) {
            logger.info("JWT密钥已从环境变量加载");
        } else {
            logger.warn("JWT密钥使用默认值，建议在生产环境中设置环境变量JWT_SECRET以提高安全性");
        }
    }

    public static Key getSecretKey() {
        return SECRET_KEY;
    }

    public static SignatureAlgorithm getSignatureAlgorithm() {
        return SignatureAlgorithm.HS256;
    }
}