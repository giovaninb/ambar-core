package com.ambar.core.shared.api;

import java.util.Map;
import org.springframework.context.annotation.Profile;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Profile("dev-mock-jwt")
@RequestMapping(value = "/api/dev", produces = MediaType.APPLICATION_JSON_VALUE)
public class DevTokenController {

    @GetMapping("/token")
    public Map<String, String> token(@RequestParam(name = "sub", defaultValue = "dev-user") String sub) {
        String safeSub = sub.replaceAll("[^a-zA-Z0-9._-]", "");
        if (safeSub.isBlank()) {
            safeSub = "dev-user";
        }
        String token = "dev-" + safeSub;
        return Map.of(
                "token", token,
                "authorizationHeader", "Bearer " + token,
                "subject", safeSub);
    }
}
