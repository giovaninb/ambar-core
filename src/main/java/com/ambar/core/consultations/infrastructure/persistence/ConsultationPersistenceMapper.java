package com.ambar.core.consultations.infrastructure.persistence;

import com.ambar.core.consultations.domain.Consultation;

class ConsultationPersistenceMapper {

    private ConsultationPersistenceMapper() {}

    static Consultation toDomain(ConsultationEntity e) {
        return new Consultation(
                e.getId(),
                e.getPatientId(),
                e.getOccurredOn(),
                e.getStatus(),
                e.getVisitType(),
                e.getReason(),
                e.getInstructions(),
                e.getRequestedExams(),
                e.getNextSteps(),
                e.getProfessional(),
                e.getSpecialty(),
                e.getCreatedAt(),
                e.getUpdatedAt());
    }

    static ConsultationEntity toNewEntity(Consultation c) {
        return new ConsultationEntity(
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
