package com.ambar.core.shared.api;

import java.util.Map;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Ponto de verificação simples além do Actuator. Contratos REST de produto virão nos módulos de feature.
 */
@RestController
@RequestMapping(value = "/api", produces = MediaType.APPLICATION_JSON_VALUE)
public class RootController {

    @GetMapping(path = "/", produces = MediaType.TEXT_PLAIN_VALUE)
    public ResponseEntity<Void> rootRedirect() {
        return ResponseEntity.status(302).header(HttpHeaders.LOCATION, "/api").build();
    }

    @GetMapping
    public Map<String, String> root() {
        return Map.of(
                "service", "ambar-core",
                "status", "ok");
    }
}
