package com.ambar.core.shared.config;

import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.http.MediaType;
import org.springframework.security.oauth2.jwt.BadJwtException;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.csrf(csrf -> csrf.disable())
                .sessionManagement(sm -> sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .formLogin(form -> form.disable())
                .httpBasic(basic -> basic.disable())
                .authorizeHttpRequests(
                        auth ->
                                auth.requestMatchers(
                                                "/",
                                                "/actuator/**",
                                                "/api",
                                                "/swagger-ui/**",
                                                "/v3/api-docs/**",
                                                "/api/dev/token",
                                                "/api/share/**",
                                                "/fhir/metadata")
                                        .permitAll()
                                        .anyRequest()
                                        .authenticated())
                .exceptionHandling(
                        ex ->
                                ex.authenticationEntryPoint(
                                                (request, response, authException) -> {
                                                    response.setStatus(401);
                                                    response.setContentType(MediaType.APPLICATION_PROBLEM_JSON_VALUE);
                                                    response.getWriter()
                                                            .write(
                                                                    "{\"title\":\"Unauthorized\",\"status\":401,\"detail\":\"Authentication required\"}");
                                                })
                                        .accessDeniedHandler(
                                                (request, response, accessDeniedException) -> {
                                                    response.setStatus(403);
                                                    response.setContentType(MediaType.APPLICATION_PROBLEM_JSON_VALUE);
                                                    response.getWriter()
                                                            .write(
                                                                    "{\"title\":\"Forbidden\",\"status\":403,\"detail\":\"Access denied\"}");
                                                }))
                .oauth2ResourceServer(oauth2 -> oauth2.jwt(Customizer.withDefaults()));
        return http.build();
    }

    /**
     * Keeps local/dev startup deterministic even when issuer/JWKS is not configured yet.
     * Real token validation starts as soon as a proper JwtDecoder bean is configured by properties.
     */
    @Bean
    @ConditionalOnMissingBean(JwtDecoder.class)
    JwtDecoder missingDecoderFallback() {
        return token -> {
            throw new BadJwtException(
                    "JWT decoder is not configured. Set spring.security.oauth2.resourceserver.jwt.issuer-uri or jwk-set-uri.");
        };
    }
}
