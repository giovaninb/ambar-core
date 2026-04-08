package com.ambar.core.fhir.api;

import com.ambar.core.consultations.application.ListConsultationsByPatientUseCase;
import com.ambar.core.consultations.domain.Consultation;
import com.ambar.core.consultations.domain.ConsultationStatus;
import com.ambar.core.patients.application.GetPatientUseCase;
import com.ambar.core.patients.domain.Patient;
import com.ambar.core.records.application.ListRecordsByPatientUseCase;
import com.ambar.core.records.domain.ClinicalRecord;
import com.ambar.core.symptoms.application.ListSymptomsByPatientUseCase;
import com.ambar.core.symptoms.domain.SymptomRecord;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.springframework.http.MediaType;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/fhir", produces = MediaType.APPLICATION_JSON_VALUE)
public class FhirController {

    private final GetPatientUseCase getPatient;
    private final ListConsultationsByPatientUseCase listConsultations;
    private final ListSymptomsByPatientUseCase listSymptoms;
    private final ListRecordsByPatientUseCase listRecords;

    public FhirController(
            GetPatientUseCase getPatient,
            ListConsultationsByPatientUseCase listConsultations,
            ListSymptomsByPatientUseCase listSymptoms,
            ListRecordsByPatientUseCase listRecords) {
        this.getPatient = getPatient;
        this.listConsultations = listConsultations;
        this.listSymptoms = listSymptoms;
        this.listRecords = listRecords;
    }

    @GetMapping("/metadata")
    public Map<String, Object> metadata() {
        Map<String, Object> resource = new LinkedHashMap<>();
        resource.put("resourceType", "CapabilityStatement");
        resource.put("status", "active");
        resource.put("kind", "instance");
        resource.put("fhirVersion", "4.0.1");
        resource.put("format", List.of("json"));
        resource.put(
                "rest",
                List.of(Map.of(
                        "mode", "server",
                        "resource", List.of(
                                Map.of("type", "Patient", "interaction", List.of(Map.of("code", "read"))),
                                Map.of("type", "Bundle", "interaction", List.of(Map.of("code", "search-type")))))));
        return resource;
    }

    @GetMapping("/Patient/{patientId}")
    public Map<String, Object> getPatientAsFhir(@PathVariable UUID patientId, @AuthenticationPrincipal Jwt jwt) {
        Patient patient = getPatient.execute(patientId, jwt.getSubject());
        return toFhirPatient(patient);
    }

    @GetMapping("/Patient/{patientId}/$everything")
    public Map<String, Object> getEverything(@PathVariable UUID patientId, @AuthenticationPrincipal Jwt jwt) {
        String owner = jwt.getSubject();
        Patient patient = getPatient.execute(patientId, owner);
        List<Consultation> consultations = listConsultations.execute(patientId, owner);
        List<SymptomRecord> symptoms = listSymptoms.execute(owner, patientId);
        List<ClinicalRecord> records = listRecords.execute(owner, patientId);

        List<Map<String, Object>> entries = new ArrayList<>();
        entries.add(Map.of("resource", toFhirPatient(patient)));
        consultations.forEach(c -> entries.add(Map.of("resource", toFhirEncounter(c))));
        symptoms.forEach(s -> entries.add(Map.of("resource", toFhirObservation(s))));
        records.forEach(r -> entries.add(Map.of("resource", toFhirDocumentReference(r))));

        Map<String, Object> bundle = new LinkedHashMap<>();
        bundle.put("resourceType", "Bundle");
        bundle.put("type", "searchset");
        bundle.put("total", entries.size());
        bundle.put("entry", entries);
        return bundle;
    }

    private static Map<String, Object> toFhirPatient(Patient patient) {
        Map<String, Object> name = new LinkedHashMap<>();
        name.put("text", patient.getDisplayName());

        Map<String, Object> resource = new LinkedHashMap<>();
        resource.put("resourceType", "Patient");
        resource.put("id", patient.getId().toString());
        resource.put("name", List.of(name));
        return resource;
    }

    private static Map<String, Object> toFhirEncounter(Consultation consultation) {
        Map<String, Object> period = new LinkedHashMap<>();
        period.put("start", consultation.getOccurredOn().toString());

        Map<String, Object> resource = new LinkedHashMap<>();
        resource.put("resourceType", "Encounter");
        resource.put("id", consultation.getId().toString());
        resource.put("status", consultation.getStatus() == ConsultationStatus.FINAL ? "finished" : "planned");
        resource.put("period", period);
        resource.put("subject", Map.of("reference", "Patient/" + consultation.getPatientId()));
        if (!consultation.getReason().isBlank()) {
            resource.put("reasonCode", List.of(Map.of("text", consultation.getReason())));
        }
        return resource;
    }

    private static Map<String, Object> toFhirObservation(SymptomRecord symptom) {
        Map<String, Object> resource = new LinkedHashMap<>();
        resource.put("resourceType", "Observation");
        resource.put("id", symptom.getId().toString());
        resource.put("status", "final");
        resource.put("effectiveDateTime", symptom.getObservedAt().toString());
        resource.put("subject", Map.of("reference", "Patient/" + symptom.getPatientId()));
        resource.put("code", Map.of("text", symptom.getName()));
        if (symptom.getSeverity() != null) {
            resource.put("valueInteger", symptom.getSeverity());
        }
        if (!symptom.getNotes().isBlank()) {
            resource.put("note", List.of(Map.of("text", symptom.getNotes())));
        }
        return resource;
    }

    private static Map<String, Object> toFhirDocumentReference(ClinicalRecord record) {
        Map<String, Object> resource = new LinkedHashMap<>();
        resource.put("resourceType", "DocumentReference");
        resource.put("id", record.getId().toString());
        resource.put("status", "current");
        resource.put("date", record.getRecordedAt().toString());
        resource.put("subject", Map.of("reference", "Patient/" + record.getPatientId()));
        resource.put("type", Map.of("text", record.getType().name()));
        resource.put("description", record.getTitle());
        if (!record.getContent().isBlank()) {
            resource.put("content", List.of(Map.of("attachment", Map.of("title", record.getContent()))));
        }
        return resource;
    }
}
