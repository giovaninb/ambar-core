package com.ambar.core.records.api;

import com.ambar.core.records.domain.ClinicalRecord;
import com.ambar.core.records.domain.RecordType;
import java.time.Instant;
import java.util.UUID;

public record RecordResponse(
        UUID id,
        UUID patientId,
        Instant recordedAt,
        RecordType type,
        String title,
        String content,
        Instant createdAt,
        Instant updatedAt) {

    public static RecordResponse from(ClinicalRecord r) {
        return new RecordResponse(
                r.getId(),
                r.getPatientId(),
                r.getRecordedAt(),
                r.getType(),
                r.getTitle(),
                r.getContent(),
                r.getCreatedAt(),
                r.getUpdatedAt());
    }
}
