package com.ambar.core.consultations.api;

import com.ambar.core.consultations.application.CreateConsultationUseCase;
import com.ambar.core.consultations.application.GetConsultationUseCase;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.UUID;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/api/consultations", produces = MediaType.APPLICATION_JSON_VALUE)
public class ConsultationController {

    private final CreateConsultationUseCase createConsultation;
    private final GetConsultationUseCase getConsultation;

    public ConsultationController(CreateConsultationUseCase createConsultation, GetConsultationUseCase getConsultation) {
        this.createConsultation = createConsultation;
        this.getConsultation = getConsultation;
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ConsultationResponse> create(
            @Valid @RequestBody CreateConsultationRequest body, @AuthenticationPrincipal Jwt jwt) {
        var c =
                createConsultation.execute(
                        jwt.getSubject(),
                        body.getPatientId(),
                        body.getOccurredOn(),
                        body.getStatus(),
                        body.getVisitType(),
                        body.getReason(),
                        body.getInstructions(),
                        body.getRequestedExams(),
                        body.getNextSteps(),
                        body.getProfessional(),
                        body.getSpecialty());
        ConsultationResponse res = ConsultationResponse.from(c);
        return ResponseEntity.created(URI.create("/api/consultations/" + res.id())).body(res);
    }

    @GetMapping("/{id}")
    public ConsultationResponse get(@PathVariable UUID id, @AuthenticationPrincipal Jwt jwt) {
        return ConsultationResponse.from(getConsultation.execute(id, jwt.getSubject()));
    }
}
