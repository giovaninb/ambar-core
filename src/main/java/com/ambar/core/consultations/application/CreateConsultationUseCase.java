package com.ambar.core.consultations.application;

import com.ambar.core.consultations.domain.Consultation;
import com.ambar.core.consultations.domain.ConsultationRepository;
import com.ambar.core.consultations.domain.ConsultationStatus;
import com.ambar.core.consultations.domain.VisitType;
import com.ambar.core.patients.domain.PatientNotFoundException;
import com.ambar.core.patients.domain.PatientRepository;
import java.time.Clock;
import java.time.Instant;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CreateConsultationUseCase {

    private final ConsultationRepository consultations;
    private final PatientRepository patients;
    private final Clock clock;

    public CreateConsultationUseCase(
            ConsultationRepository consultations, PatientRepository patients, Clock clock) {
        this.consultations = consultations;
        this.patients = patients;
        this.clock = clock;
    }

    @Transactional
    public Consultation execute(
            String ownerAccountId,
            UUID patientId,
            Instant occurredOn,
            ConsultationStatus status,
            VisitType visitType,
            String reason,
            String instructions,
            String requestedExams,
            String nextSteps,
            String professional,
            String specialty) {
        if (patients.findByIdAndOwnerAccountId(patientId, ownerAccountId).isEmpty()) {
            throw new PatientNotFoundException(patientId);
        }
        Consultation created =
                Consultation.createNew(
                        patientId,
                        occurredOn,
                        status != null ? status : ConsultationStatus.DRAFT,
                        visitType,
                        reason,
                        instructions,
                        requestedExams,
                        nextSteps,
                        professional,
                        specialty,
                        clock.instant());
        return consultations.save(created);
    }
}
