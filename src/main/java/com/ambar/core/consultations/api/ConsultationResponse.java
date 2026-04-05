package com.ambar.core.consultations.api;

import com.ambar.core.consultations.domain.Consultation;
import com.ambar.core.consultations.domain.ConsultationStatus;
import com.ambar.core.consultations.domain.VisitType;
import java.time.Instant;
import java.util.UUID;

public record ConsultationResponse(
        UUID id,
        UUID patientId,
        Instant occurredOn,
        ConsultationStatus status,
        VisitType visitType,
        String reason,
        String instructions,
        String requestedExams,
        String nextSteps,
        String professional,
        String specialty,
        Instant createdAt,
        Instant updatedAt) {

    public static ConsultationResponse from(Consultation c) {
        return new ConsultationResponse(
                c.getId(),
                c.getPatientId(),
                c.getOccurredOn(),
                c.getStatus(),
                c.getVisitType(),
                c.getReason(),
                c.getInstructions(),
                c.getRequestedExams(),
                c.getNextSteps(),
                c.getProfessional(),
                c.getSpecialty(),
                c.getCreatedAt(),
                c.getUpdatedAt());
    }
}
