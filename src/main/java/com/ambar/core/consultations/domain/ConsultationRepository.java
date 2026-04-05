package com.ambar.core.consultations.domain;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ConsultationRepository {

    Consultation save(Consultation consultation);

    Optional<Consultation> findByIdAndOwnerAccountId(UUID id, String ownerAccountId);

    List<Consultation> findByPatientIdOrderByOccurredOnDesc(UUID patientId);
}
