package com.ambar.core.symptoms.infrastructure.persistence;

import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SymptomEntityRepository extends JpaRepository<SymptomEntity, UUID> {

    List<SymptomEntity> findByPatientIdOrderByObservedAtDesc(UUID patientId);
}
