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
    public List<PatientResponse> list(@AuthenticationPrincipal Jwt jwt) {
        return listPatients.execute(jwt.getSubject()).stream().map(PatientResponse::from).toList();
    }

    @GetMapping("/{patientId}/consultations")
    public List<ConsultationResponse> listConsultations(
            @PathVariable UUID patientId, @AuthenticationPrincipal Jwt jwt) {
        return listConsultationsByPatient.execute(patientId, jwt.getSubject()).stream()
                .map(ConsultationResponse::from)
                .toList();
    }
}
