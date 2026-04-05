package com.ambar.core.patients.api;

import com.ambar.core.patients.application.GetPatientDashboardSummaryUseCase;
import org.springframework.http.MediaType;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/api/dashboard", produces = MediaType.APPLICATION_JSON_VALUE)
public class DashboardController {

    private final GetPatientDashboardSummaryUseCase getSummary;

    public DashboardController(GetPatientDashboardSummaryUseCase getSummary) {
        this.getSummary = getSummary;
    }

    @GetMapping("/summary")
    public DashboardSummaryResponse summary(@AuthenticationPrincipal Jwt jwt) {
        return DashboardSummaryResponse.from(getSummary.execute(jwt.getSubject()));
    }
}
