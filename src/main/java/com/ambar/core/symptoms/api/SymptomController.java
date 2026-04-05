package com.ambar.core.symptoms.api;

import com.ambar.core.symptoms.application.CreateSymptomUseCase;
import com.ambar.core.symptoms.application.ListSymptomsByPatientUseCase;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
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
@RequestMapping(value = "/api/patients/{patientId}/symptoms", produces = MediaType.APPLICATION_JSON_VALUE)
public class SymptomController {

    private final CreateSymptomUseCase createSymptom;
    private final ListSymptomsByPatientUseCase listSymptoms;

    public SymptomController(CreateSymptomUseCase createSymptom, ListSymptomsByPatientUseCase listSymptoms) {
        this.createSymptom = createSymptom;
        this.listSymptoms = listSymptoms;
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<SymptomResponse> create(
            @PathVariable UUID patientId, @Valid @RequestBody CreateSymptomRequest body, @AuthenticationPrincipal Jwt jwt) {
        var symptom =
                createSymptom.execute(
                        jwt.getSubject(),
                        patientId,
                        body.getObservedAt(),
                        body.getName(),
                        body.getSeverity(),
                        body.getNotes());
        SymptomResponse response = SymptomResponse.from(symptom);
        return ResponseEntity.created(URI.create("/api/patients/" + patientId + "/symptoms/" + response.id()))
                .body(response);
    }

    @GetMapping
    public List<SymptomResponse> list(@PathVariable UUID patientId, @AuthenticationPrincipal Jwt jwt) {
        return listSymptoms.execute(jwt.getSubject(), patientId).stream().map(SymptomResponse::from).toList();
    }
}
