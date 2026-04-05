package com.ambar.core.shared.config;

import java.time.Instant;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.jwt.JwtDecoder;

@Configuration
@Profile("dev-mock-jwt")
public class DevMockJwtConfig {

    /**
     * Local-only decoder that accepts any bearer token.
     * Subject mapping:
     * - token "dev-ana" => sub "ana"
     * - any other token => sub "dev-user"
     */
    @Bean
    JwtDecoder mockJwtDecoder() {
        return token -> {
            String subject = token != null && token.startsWith("dev-") && token.length() > 4
                    ? token.substring(4)
                    : "dev-user";
            Instant now = Instant.now();
            return Jwt.withTokenValue(token)
                    .header("alg", "none")
                    .subject(subject)
                    .issuedAt(now)
                    .expiresAt(now.plusSeconds(24 * 60 * 60))
                    .claim("scope", "local")
                    .build();
        };
    }
}
