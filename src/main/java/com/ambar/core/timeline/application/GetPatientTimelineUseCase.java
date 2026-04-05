package com.ambar.core.timeline.application;

import com.ambar.core.consultations.domain.ConsultationRepository;
import com.ambar.core.patients.domain.PatientNotFoundException;
import com.ambar.core.patients.domain.PatientRepository;
import com.ambar.core.records.domain.RecordRepository;
import com.ambar.core.symptoms.domain.SymptomRepository;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class GetPatientTimelineUseCase {

    private final PatientRepository patients;
    private final ConsultationRepository consultations;
    private final SymptomRepository symptoms;
    private final RecordRepository records;

    public GetPatientTimelineUseCase(
            PatientRepository patients,
            ConsultationRepository consultations,
            SymptomRepository symptoms,
            RecordRepository records) {
        this.patients = patients;
        this.consultations = consultations;
        this.symptoms = symptoms;
        this.records = records;
    }

    @Transactional(readOnly = true)
    public List<TimelineEvent> execute(String ownerAccountId, UUID patientId) {
        if (patients.findByIdAndOwnerAccountId(patientId, ownerAccountId).isEmpty()) {
            throw new PatientNotFoundException(patientId);
        }

        List<TimelineEvent> events = new ArrayList<>();
        consultations.findByPatientIdOrderByOccurredOnDesc(patientId).forEach(c -> events.add(
                new TimelineEvent(
                        c.getId(),
                        TimelineEventType.CONSULTATION,
                        c.getOccurredOn(),
                        c.getReason().isBlank() ? "Consultation" : c.getReason(),
                        c.getProfessional().isBlank() ? c.getStatus().name() : c.getProfessional())));

        symptoms.findByPatientIdOrderByObservedAtDesc(patientId).forEach(s -> events.add(
                new TimelineEvent(
                        s.getId(),
                        TimelineEventType.SYMPTOM,
                        s.getObservedAt(),
                        s.getName(),
                        s.getSeverity() != null ? "severity " + s.getSeverity() : "symptom")));

        records.findByPatientIdOrderByRecordedAtDesc(patientId).forEach(r -> events.add(
                new TimelineEvent(
                        r.getId(),
                        TimelineEventType.RECORD,
                        r.getRecordedAt(),
                        r.getTitle(),
                        r.getType().name())));

        return events.stream().sorted(Comparator.comparing(TimelineEvent::occurredAt).reversed()).toList();
    }
}
