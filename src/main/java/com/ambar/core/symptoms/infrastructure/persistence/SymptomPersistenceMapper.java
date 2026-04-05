package com.ambar.core.symptoms.infrastructure.persistence;

import com.ambar.core.symptoms.domain.SymptomRecord;

class SymptomPersistenceMapper {

    private SymptomPersistenceMapper() {}

    static SymptomRecord toDomain(SymptomEntity e) {
        return new SymptomRecord(
                e.getId(),
                e.getPatientId(),
                e.getObservedAt(),
                e.getName(),
                e.getSeverity(),
                e.getNotes(),
                e.getCreatedAt(),
                e.getUpdatedAt());
    }

    static SymptomEntity toEntity(SymptomRecord s) {
        return new SymptomEntity(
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
