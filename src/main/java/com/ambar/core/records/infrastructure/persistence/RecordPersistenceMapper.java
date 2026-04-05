package com.ambar.core.records.infrastructure.persistence;

import com.ambar.core.records.domain.ClinicalRecord;

class RecordPersistenceMapper {

    private RecordPersistenceMapper() {}

    static ClinicalRecord toDomain(RecordEntity e) {
        return new ClinicalRecord(
                e.getId(),
                e.getPatientId(),
                e.getRecordedAt(),
                e.getType(),
                e.getTitle(),
                e.getContent(),
                e.getCreatedAt(),
                e.getUpdatedAt());
    }

    static RecordEntity toEntity(ClinicalRecord r) {
        return new RecordEntity(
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
