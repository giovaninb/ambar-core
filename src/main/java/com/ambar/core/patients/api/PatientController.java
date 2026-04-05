package com.ambar.core.patients.api;

import com.ambar.core.consultations.application.ListConsultationsByPatientUseCase;
import com.ambar.core.consultations.api.ConsultationResponse;
import com.ambar.core.patients.application.CreatePatientUseCase;
import com.ambar.core.patients.application.GetPatientUseCase;
import com.ambar.core.patients.application.ListPatientsUseCase;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import java.util.UUID;
import org.springframework.web.bind.annotation.RequestParam;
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
@RequestMapping(value = "/api/patients", produces = MediaType.APPLICATION_JSON_VALUE)
public class PatientController {

    private final CreatePatientUseCase createPatient;
    private final GetPatientUseCase getPatient;
    private final ListPatientsUseCase listPatients;
    private final ListConsultationsByPatientUseCase listConsultationsByPatient;

    public PatientController(
            CreatePatientUseCase createPatient,
            GetPatientUseCase getPatient,
            ListPatientsUseCase listPatients,
            ListConsultationsByPatientUseCase listConsultationsByPatient) {
        this.createPatient = createPatient;
        this.getPatient = getPatient;
        this.listPatients = listPatients;
        this.listConsultationsByPatient = listConsultationsByPatient;
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<PatientResponse> create(
            @Valid @RequestBody CreatePatientRequest body, @AuthenticationPrincipal Jwt jwt) {
        var patient = createPatient.execute(body.getDisplayName(), jwt.getSubject());
        PatientResponse res = PatientResponse.from(patient);
        return ResponseEntity.created(URI.create("/api/patients/" + res.id())).body(res);
    }

    @GetMapping("/{id}")
    public PatientResponse get(@PathVariable UUID id, @AuthenticationPrincipal Jwt jwt) {
        return PatientResponse.from(getPatient.execute(id, jwt.getSubject()));
    }

    @GetMapping
    public PatientPageResponse list(
            @AuthenticationPrincipal Jwt jwt,
            @RequestParam(name = "q", required = false) String query,
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "20") int size,
            @RequestParam(name = "sort", defaultValue = "updatedAt,desc") String sort) {
        if (page < 0) {
            throw new IllegalArgumentException("page must be >= 0");
        }
        if (size < 1 || size > 100) {
            throw new IllegalArgumentException("size must be between 1 and 100");
        }
        String[] sortParts = sort.split(",");
        String sortBy = sortParts[0];
        boolean asc = sortParts.length > 1 && "asc".equalsIgnoreCase(sortParts[1]);
        var result = listPatients.executePaged(jwt.getSubject(), query, page, size, sortBy, asc);
        return new PatientPageResponse(
                result.items().stream().map(PatientResponse::from).toList(),
                result.total(),
                result.page(),
                result.size());
    }

    @GetMapping("/{patientId}/consultations")
    public List<ConsultationResponse> listConsultations(
            @PathVariable UUID patientId, @AuthenticationPrincipal Jwt jwt) {
        return listConsultationsByPatient.execute(patientId, jwt.getSubject()).stream()
                .map(ConsultationResponse::from)
                .toList();
    }
}
