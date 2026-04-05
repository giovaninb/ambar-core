package com.ambar.core.patients.infrastructure.persistence;

import com.ambar.core.patients.domain.Patient;

class PatientPersistenceMapper {

    private PatientPersistenceMapper() {}

    static Patient toDomain(PatientEntity e) {
        return new Patient(
                e.getId(), e.getDisplayName(), e.getOwnerAccountId(), e.getCreatedAt(), e.getUpdatedAt());
    }

    static PatientEntity toNewEntity(Patient p) {
        return new PatientEntity(
                p.getId(),
                p.getDisplayName(),
                p.getOwnerAccountId(),
                p.getCreatedAt(),
                p.getUpdatedAt());
    }
}
