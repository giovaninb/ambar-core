package com.ambar.core.patients.api;

import com.ambar.core.patients.domain.Patient;
import java.time.Instant;
import java.util.UUID;

public record PatientResponse(
        UUID id, String displayName, String ownerAccountId, Instant createdAt, Instant updatedAt) {

    public static PatientResponse from(Patient p) {
        return new PatientResponse(
                p.getId(), p.getDisplayName(), p.getOwnerAccountId(), p.getCreatedAt(), p.getUpdatedAt());
    }
}
