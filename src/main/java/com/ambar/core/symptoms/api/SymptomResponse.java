package com.ambar.core.symptoms.api;

import com.ambar.core.symptoms.domain.SymptomRecord;
import java.time.Instant;
import java.util.UUID;

public record SymptomResponse(
        UUID id,
        UUID patientId,
        Instant observedAt,
        String name,
        Integer severity,
        String notes,
        Instant createdAt,
        Instant updatedAt) {

    public static SymptomResponse from(SymptomRecord s) {
        return new SymptomResponse(
                s.getId(),
                s.getPatientId(),
                s.getObservedAt(),
                s.getName(),
                s.getSeverity(),
                s.getNotes(),
                s.getCreatedAt(),
                s.getUpdatedAt());
    }
}
